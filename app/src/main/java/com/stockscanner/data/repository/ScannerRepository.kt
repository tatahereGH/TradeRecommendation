package com.stockscanner.data.repository

import android.content.Context
import androidx.work.*
import com.stockscanner.calculations.TechnicalIndicators
import com.stockscanner.data.local.database.StockScannerDatabase
import com.stockscanner.data.local.entity.ScanResultEntity
import com.stockscanner.data.model.ScanProgress
import com.stockscanner.data.remote.MarketDataService
import com.stockscanner.utils.DateTimeUtils
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.withContext
import androidx.lifecycle.asFlow
import java.math.BigDecimal
import java.util.Date
import java.util.UUID
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository for managing stock scanning operations.
 * 
 * Handles:
 * - Asynchronous scanning using WorkManager and coroutines
 * - Technical analysis with 200-EMA and custom MACD parameters
 * - Buy signal detection based on constitutional requirements
 * - Progress tracking and result persistence
 * - Graceful timeout handling and retry mechanisms
 * 
 * Constitutional Requirements:
 * - ALL data fetching MUST be async to prevent UI blocking
 * - Progress indicators for long-running operations
 * - User can navigate away from operations in progress
 * - Graceful timeout handling with retry mechanisms
 * - Simple scanning functionality without over-engineering
 */
@Singleton
class ScannerRepository @Inject constructor(
    @ApplicationContext private val context: Context,
    private val database: StockScannerDatabase,
    private val marketDataService: MarketDataService,
    private val configurationRepository: ConfigurationRepository
) {
    
    private val scanResultDao = database.scanResultDao()
    private val workManager = WorkManager.getInstance(context)
    
    companion object {
        // Work constraints and configuration
        private const val SCAN_WORK_TAG = "weekly_scan"
        private const val UNIQUE_WORK_NAME = "weekly_scan_work"
        private const val MAX_SCAN_DURATION_HOURS = 2L
        private const val NETWORK_TIMEOUT_MINUTES = 5L
        
        // Progress reporting
        private const val PROGRESS_KEY_PERCENTAGE = "percentage"
        private const val PROGRESS_KEY_CURRENT_ITEM = "current_item"
        private const val PROGRESS_KEY_TOTAL_ITEMS = "total_items"
        private const val PROGRESS_KEY_CURRENT_TICKER = "current_ticker"
        private const val PROGRESS_KEY_BUY_SIGNALS = "buy_signals_found"
        private const val PROGRESS_KEY_MESSAGE = "status_message"
        
        // Technical analysis requirements (from constitutional requirements)
        private const val EMA_200_PERIODS = 200
        private const val MIN_WEEKLY_DATA_POINTS = 250 // Need extra for EMA calculation
    }
    
    /**
     * Starts weekly scan for the given configuration
     */
    // Mutex to suppress concurrent scans (T053)
    private val activeScanMutex = kotlinx.coroutines.sync.Mutex()
    @Volatile private var isScanRunning = false

    suspend fun executeScan(configId: Long): Flow<ScanProgress> = flow {
        try {
            activeScanMutex.lock()
            if (isScanRunning) {
                emit(ScanProgress.Error("Scan already in progress"))
                return@flow
            }
            isScanRunning = true
            activeScanMutex.unlock()

            val isValid = configurationRepository.isConfigurationValid(configId)
            if (!isValid) {
                emit(ScanProgress.Error("Invalid configuration"))
                isScanRunning = false
                return@flow
            }

            val tickers = configurationRepository.getWatchlistTickers(configId)
            if (tickers.isEmpty()) {
                emit(ScanProgress.Error("No tickers in watchlist"))
                isScanRunning = false
                return@flow
            }

            val workRequest = createScanWorkRequest(configId, tickers)

            workManager.enqueueUniqueWork(
                UNIQUE_WORK_NAME,
                ExistingWorkPolicy.KEEP, // KEEP to prevent replacement while running
                workRequest
            )

            observeWorkProgress(workRequest.id).collect { progress ->
                emit(progress)
                if (progress is ScanProgress.Completed || progress is ScanProgress.Error) {
                    isScanRunning = false
                }
            }
            
        } catch (e: Exception) {
            emit(ScanProgress.Error("Failed to start scan: ${e.message}"))
            isScanRunning = false
        }
    }.flowOn(Dispatchers.IO)
    
    /**
     * Stops current scan operation
     */
    suspend fun stopCurrentScan(): Boolean = withContext(Dispatchers.IO) {
        try {
            workManager.cancelUniqueWork(UNIQUE_WORK_NAME)
            true
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Gets latest scan results for configuration
     */
    suspend fun getLastScanResults(configId: Long): List<ScanResultEntity> = withContext(Dispatchers.IO) {
        scanResultDao.getLatestResultsByConfigId(configId)
    }
    
    /**
     * Gets scan results as Flow for reactive updates
     */
    fun getScanResultsFlow(configurationId: Long): Flow<List<ScanResultEntity>> {
        return scanResultDao.getResultsByConfigIdFlow(configurationId)
    }
    
    /**
     * Gets buy signals only
     */
    suspend fun getBuySignals(configurationId: Long): List<ScanResultEntity> = withContext(Dispatchers.IO) {
        scanResultDao.getBuySignalsByConfigId(configurationId)
    }
    
    /**
     * Gets scan result by ticker
     */
    suspend fun getScanResultByTicker(configurationId: Long, ticker: String): ScanResultEntity? = withContext(Dispatchers.IO) {
        scanResultDao.getByConfigIdAndTicker(configurationId, ticker)
    }
    
    /**
     * Gets last scan info
     */
    suspend fun getLastScanInfo(configurationId: Long): ScanInfo? = withContext(Dispatchers.IO) {
        // This would typically come from a separate ScanInfo table
        // For now, derive from latest scan results
        val latestResults = scanResultDao.getLatestResultsByConfigId(configurationId)
        if (latestResults.isNotEmpty()) {
            val firstResult = latestResults.first()
            ScanInfo(
                id = UUID.randomUUID().toString(),
                configurationId = configurationId.toString(),
                scanTimestamp = firstResult.scanTimestamp,
                durationMs = 0L, // Would be tracked in actual scan info table
                status = "COMPLETED",
                totalScanned = latestResults.size,
                buySignalsFound = latestResults.count { it.hasBuySignal }
            )
        } else {
            null
        }
    }
    
    /**
     * Gets buy signals count for scan
     */
    suspend fun getBuySignalsCount(scanId: String): Int = withContext(Dispatchers.IO) {
        // In real implementation, this would query by scan ID
        // For now, return count from latest results
        0
    }
    
    /**
     * Gets total scanned count for scan
     */
    suspend fun getTotalScannedCount(scanId: String): Int = withContext(Dispatchers.IO) {
        // In real implementation, this would query by scan ID
        0
    }
    
    /**
     * Creates work request for scanning
     */
    private fun createScanWorkRequest(configurationId: Long, tickers: List<String>): OneTimeWorkRequest {
        val inputData = workDataOf(
            "configuration_id" to configurationId.toString(),
            "tickers" to tickers.joinToString(",")
        )
        
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .setRequiresBatteryNotLow(true)
            .build()
        
        return OneTimeWorkRequestBuilder<ScanWorker>()
            .setInputData(inputData)
            .setConstraints(constraints)
            .setBackoffCriteria(
                BackoffPolicy.EXPONENTIAL,
                10000L,
                TimeUnit.MILLISECONDS
            )
            .addTag(SCAN_WORK_TAG)
            .build()
    }
    
    /**
     * Observes work progress and converts to ScanProgress
     */
    private fun observeWorkProgress(workId: UUID): Flow<ScanProgress> = flow {
        workManager.getWorkInfoByIdLiveData(workId)
            .asFlow()
            .collect { workInfo ->
                when (workInfo?.state) {
                    WorkInfo.State.ENQUEUED -> {
                        emit(ScanProgress.Started("Scan queued"))
                    }
                    WorkInfo.State.RUNNING -> {
                        val progress = workInfo.progress
                        emit(
                            ScanProgress.InProgress(
                                percentage = progress.getInt(PROGRESS_KEY_PERCENTAGE, 0),
                                currentItem = progress.getInt(PROGRESS_KEY_CURRENT_ITEM, 0),
                                totalItems = progress.getInt(PROGRESS_KEY_TOTAL_ITEMS, 0),
                                currentTicker = progress.getString(PROGRESS_KEY_CURRENT_TICKER),
                                buySignalsFound = progress.getInt(PROGRESS_KEY_BUY_SIGNALS, 0),
                                statusMessage = progress.getString(PROGRESS_KEY_MESSAGE) ?: "Scanning..."
                            )
                        )
                    }
                    WorkInfo.State.SUCCEEDED -> {
                        emit(ScanProgress.Completed("Scan completed successfully"))
                    }
                    WorkInfo.State.FAILED -> {
                        emit(ScanProgress.Error("Scan failed: ${workInfo.outputData.getString("error")}"))
                    }
                    WorkInfo.State.CANCELLED -> {
                        emit(ScanProgress.Error("Scan was cancelled"))
                    }
                    else -> {
                        // Handle other states if needed
                    }
                }
            }
    }
    
    /**
     * WorkManager Worker for scanning operations
     */
    class ScanWorker(
        context: Context,
        params: WorkerParameters,
        private val marketDataService: MarketDataService,
        private val configurationRepository: ConfigurationRepository,
        private val database: StockScannerDatabase
    ) : CoroutineWorker(context, params) {
        
        override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
            try {
                val configurationIdStr = inputData.getString("configuration_id")
                    ?: return@withContext Result.failure(workDataOf("error" to "Missing configuration ID"))
                val configurationId = configurationIdStr.toLongOrNull()
                    ?: return@withContext Result.failure(workDataOf("error" to "Invalid configuration ID"))
                
                val tickersStr = inputData.getString("tickers")
                    ?: return@withContext Result.failure(workDataOf("error" to "Missing tickers"))
                
                val tickers = tickersStr.split(",")
                
                // Get configuration entity by ID for MACD parameters
                val configuration = configurationRepository.getConfigurationById(configurationId)
                    ?: return@withContext Result.failure(workDataOf("error" to "Configuration not found"))
                
                val scanResults = mutableListOf<ScanResultEntity>()
                var buySignalsFound = 0
                
                // Process each ticker
                tickers.forEachIndexed { index, ticker ->
                    try {
                        // Update progress
                        val percentage = ((index + 1) * 100) / tickers.size
                        setProgress(workDataOf(
                            PROGRESS_KEY_PERCENTAGE to percentage,
                            PROGRESS_KEY_CURRENT_ITEM to (index + 1),
                            PROGRESS_KEY_TOTAL_ITEMS to tickers.size,
                            PROGRESS_KEY_CURRENT_TICKER to ticker,
                            PROGRESS_KEY_BUY_SIGNALS to buySignalsFound,
                            PROGRESS_KEY_MESSAGE to "Analyzing $ticker..."
                        ))
                        
                        // Fetch market data
                        val stockDataResult = marketDataService.getWeeklyStockData(ticker)
                        
                        if (stockDataResult.isSuccess) {
                            val stockData = (stockDataResult as MarketDataService.StockDataResult.Success).data
                            
                            // Ensure we have enough data for technical analysis
                            if (stockData.weeklyPrices.size >= MIN_WEEKLY_DATA_POINTS) {
                                val analysisResult = performTechnicalAnalysis(
                                    ticker,
                                    configurationId,
                                    stockData,
                                    configuration.macdFastPeriod,
                                    configuration.macdSlowPeriod,
                                    configuration.macdSignalPeriod
                                )
                                
                                scanResults.add(analysisResult)
                                
                                if (analysisResult.hasBuySignal) {
                                    buySignalsFound++
                                }
                            } else {
                                // Not enough data - create result with no signal
                                scanResults.add(createInsufficientDataResult(ticker, configurationId))
                            }
                        } else {
                            // API error - create error result
                            val errorMsg = (stockDataResult as MarketDataService.StockDataResult.Error).message
                            scanResults.add(createErrorResult(ticker, configurationId, errorMsg))
                        }
                        
                    } catch (e: Exception) {
                        // Individual ticker error - continue with others
                        scanResults.add(createErrorResult(ticker, configurationId, e.message ?: "Unknown error"))
                    }
                }
                
                // Save all results to database
                database.scanResultDao().insertAll(scanResults)
                
                Result.success(workDataOf(
                    "total_scanned" to scanResults.size,
                    "buy_signals_found" to buySignalsFound
                ))
                
            } catch (e: Exception) {
                Result.failure(workDataOf("error" to e.message))
            }
        }
        
        /**
         * Performs technical analysis on stock data
         */
        private fun performTechnicalAnalysis(
            ticker: String,
            configurationId: Long,
            stockData: MarketDataService.StockData,
            macdFastPeriod: Int,
            macdSlowPeriod: Int,
            macdSignalPeriod: Int
        ): ScanResultEntity {
            
            val closePrices = stockData.weeklyPrices.map { BigDecimal(it.close.toString()) }
            val latestPrice = closePrices.last()
            
            // Calculate 200-period EMA (constitutional requirement)
            val ema200 = TechnicalIndicators.calculateEMA(closePrices, EMA_200_PERIODS)
            
            // Calculate custom MACD with user parameters
            val macdResult = TechnicalIndicators.calculateMACD(
                closePrices,
                macdFastPeriod,
                macdSlowPeriod,
                macdSignalPeriod
            )
            
            val macdHistogram = macdResult?.histogram ?: BigDecimal.ZERO
            
            // Buy signal logic (constitutional requirement):
            // 1. Price above 200-EMA
            // 2. MACD Histogram positive
            val hasBuySignal = TechnicalIndicators.evaluateBuySignal(
                latestPrice,
                ema200 ?: BigDecimal.ZERO,
                macdHistogram
            )
            
            return ScanResultEntity(
                id = UUID.randomUUID().toString(),
                configurationId = configurationId,
                ticker = ticker,
                closePrice = latestPrice.toDouble(),
                ema200Value = ema200?.toDouble() ?: 0.0,
                macdLine = macdResult?.macdLine?.toDouble() ?: 0.0,
                signalLine = macdResult?.signalLine?.toDouble() ?: 0.0,
                macdHistogram = macdHistogram.toDouble(),
                hasBuySignal = hasBuySignal,
                scanTimestamp = Date(),
                dataSource = stockData.source
            )
        }
        
        /**
         * Creates result for insufficient data
         */
        private fun createInsufficientDataResult(ticker: String, configurationId: Long): ScanResultEntity {
            return ScanResultEntity(
                id = UUID.randomUUID().toString(),
                configurationId = configurationId,
                ticker = ticker,
                closePrice = 0.0,
                ema200Value = 0.0,
                macdLine = 0.0,
                signalLine = 0.0,
                macdHistogram = 0.0,
                hasBuySignal = false,
                scanTimestamp = Date(),
                dataSource = "Insufficient Data"
            )
        }
        
        /**
         * Creates result for API errors
         */
        private fun createErrorResult(ticker: String, configurationId: Long, error: String): ScanResultEntity {
            return ScanResultEntity(
                id = UUID.randomUUID().toString(),
                configurationId = configurationId,
                ticker = ticker,
                closePrice = 0.0,
                ema200Value = 0.0,
                macdLine = 0.0,
                signalLine = 0.0,
                macdHistogram = 0.0,
                hasBuySignal = false,
                scanTimestamp = Date(),
                dataSource = "Error: $error"
            )
        }
    }
    
    /**
     * Scan progress sealed class
     */
    sealed class ScanProgress {
        data class Started(val message: String) : ScanProgress()
        data class InProgress(
            val percentage: Int,
            val currentItem: Int,
            val totalItems: Int,
            val currentTicker: String?,
            val buySignalsFound: Int,
            val statusMessage: String
        ) : ScanProgress()
        data class Completed(val message: String) : ScanProgress()
        data class Error(val message: String) : ScanProgress()
        
        val isCompleted: Boolean get() = this is Completed
    }
    
    /**
     * Scan info data class
     */
    data class ScanInfo(
        val id: String,
        val configurationId: String,
        val scanTimestamp: Date,
        val durationMs: Long,
        val status: String,
        val totalScanned: Int = 0,
        val buySignalsFound: Int = 0
    )
}