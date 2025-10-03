package com.stockscanner.data.remote

import com.stockscanner.data.local.SecureStorageManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import okhttp3.CertificatePinner
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.HttpException
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query
import java.io.IOException
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Market data service for fetching stock price data from external APIs.
 * 
 * Supports multiple data providers:
 * - Alpha Vantage (Primary) - TIME_SERIES_WEEKLY endpoint
 * - Yahoo Finance (Fallback) - Unofficial API with conservative rate limiting
 * 
 * Constitutional Requirements:
 * - HTTPS only for all external API calls with certificate validation
 * - Rate limiting with 5 calls/minute, 500 calls/day (Alpha Vantage free tier)
 * - Exponential backoff retry with graceful timeout handling
 * - No hardcoded API keys - use secure environment storage only
 */
@Singleton
class MarketDataService @Inject constructor(
    private val secureStorageManager: SecureStorageManager
) {
    
    companion object {
        // API Configuration
        private const val ALPHA_VANTAGE_BASE_URL = "https://www.alphavantage.co/"
        private const val YAHOO_FINANCE_BASE_URL = "https://query1.finance.yahoo.com/"
        
        // Rate Limiting (Alpha Vantage free tier)
        private const val MAX_CALLS_PER_MINUTE = 5
        private const val MAX_CALLS_PER_DAY = 500
        private const val RATE_LIMIT_WINDOW_MS = 60 * 1000L // 1 minute
        
        // Yahoo Finance rate limiting (conservative)
        private const val YAHOO_MAX_CALLS_PER_MINUTE = 10
        private const val YAHOO_RATE_LIMIT_WINDOW_MS = 60 * 1000L
        
        // Retry configuration
        private const val MAX_RETRY_ATTEMPTS = 3
        private const val INITIAL_RETRY_DELAY_MS = 1000L
        private const val MAX_RETRY_DELAY_MS = 10000L
        
        // Storage keys
        private const val KEY_ALPHA_VANTAGE_API_KEY = "alpha_vantage_api_key"
        
        // Certificate pinning (SHA-256)
        private val ALPHA_VANTAGE_PINS = arrayOf(
            "sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=", // Replace with actual Alpha Vantage pin
            "sha256/BBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBB=" // Backup pin
        )
    }
    
    private var alphaVantageApi: AlphaVantageApi? = null
    private var yahooFinanceApi: YahooFinanceApi? = null
    
    // Rate limiting state
    private var lastCallTime = 0L
    private var callsInCurrentWindow = 0
    private var dailyCalls = 0
    private var lastDayReset = LocalDate.now()
    
    // Yahoo Finance rate limiting
    private var yahooLastCallTime = 0L
    private var yahooCalls = 0
    
    init {
        initializeApis()
    }
    
    /**
     * Initializes API clients with proper security configuration
     */
    private fun initializeApis() {
        // Certificate pinning for security
        val certificatePinner = CertificatePinner.Builder()
            .add("www.alphavantage.co", *ALPHA_VANTAGE_PINS)
            .build()
        
        // HTTP client with security and logging
        val httpClient = OkHttpClient.Builder()
            .certificatePinner(certificatePinner)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BASIC
            })
            .build()
        
        // Alpha Vantage API
        val alphaVantageRetrofit = Retrofit.Builder()
            .baseUrl(ALPHA_VANTAGE_BASE_URL)
            .client(httpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        
        alphaVantageApi = alphaVantageRetrofit.create(AlphaVantageApi::class.java)
        
        // Yahoo Finance API (no certificate pinning for unofficial API)
        val yahooHttpClient = OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BASIC
            })
            .build()
        
        val yahooRetrofit = Retrofit.Builder()
            .baseUrl(YAHOO_FINANCE_BASE_URL)
            .client(yahooHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        
        yahooFinanceApi = yahooRetrofit.create(YahooFinanceApi::class.java)
    }
    
    /**
     * Fetches weekly stock data for a ticker
     */
    suspend fun getWeeklyStockData(ticker: String): StockDataResult = withContext(Dispatchers.IO) {
        try {
            // Try Alpha Vantage first (primary data source)
            val alphaVantageResult = fetchFromAlphaVantage(ticker)
            if (alphaVantageResult.isSuccess) {
                return@withContext alphaVantageResult
            }

            // Record fallback reason (rate limit / no data / error)
            val fallbackReason = when(alphaVantageResult) {
                is StockDataResult.Error -> alphaVantageResult.message
                else -> "Unknown fallback condition"
            }

            // Fallback to Yahoo Finance (FR-031 explicit provider switching)
            val yahooResult = fetchFromYahooFinance(ticker)
            // If Yahoo also fails, combine diagnostic context
            if (yahooResult is StockDataResult.Error) {
                return@withContext StockDataResult.Error("Fallback failed for $ticker. Primary: ${fallbackReason}. Secondary: ${yahooResult.message}")
            }
            return@withContext yahooResult
            
        } catch (e: Exception) {
            StockDataResult.Error("Failed to fetch stock data for $ticker: ${e.message}")
        }
    }
    
    /**
     * Fetches data from Alpha Vantage API with rate limiting
     */
    private suspend fun fetchFromAlphaVantage(ticker: String): StockDataResult {
        try {
            // Check rate limits
            if (!checkAlphaVantageRateLimit()) {
                return StockDataResult.Error("Alpha Vantage rate limit exceeded")
            }
            
            val apiKey = getAlphaVantageApiKey()
                ?: return StockDataResult.Error("Alpha Vantage API key not configured")
            
            val response = withRetry { 
                alphaVantageApi!!.getWeeklyTimeSeries(
                    function = "TIME_SERIES_WEEKLY",
                    symbol = ticker,
                    apikey = apiKey
                )
            }
            
            updateRateLimitCounters()
            
            if (response.isSuccessful) {
                val data = response.body()
                return if (data != null && data.weeklyTimeSeries.isNotEmpty()) {
                    val stockData = parseAlphaVantageResponse(ticker, data)
                    StockDataResult.Success(stockData)
                } else {
                    StockDataResult.Error("No data available for ticker $ticker from Alpha Vantage")
                }
            } else {
                return StockDataResult.Error("Alpha Vantage API error: ${response.code()} ${response.message()}")
            }
            
        } catch (e: IOException) {
            return StockDataResult.Error("Network error accessing Alpha Vantage: ${e.message}")
        } catch (e: HttpException) {
            return StockDataResult.Error("HTTP error from Alpha Vantage: ${e.code()} ${e.message()}")
        } catch (e: Exception) {
            return StockDataResult.Error("Unexpected error from Alpha Vantage: ${e.message}")
        }
    }
    
    /**
     * Fetches data from Yahoo Finance API with conservative rate limiting
     */
    private suspend fun fetchFromYahooFinance(ticker: String): StockDataResult {
        try {
            // Check Yahoo rate limits
            if (!checkYahooFinanceRateLimit()) {
                delay(YAHOO_RATE_LIMIT_WINDOW_MS)
            }
            
            // Calculate date range (1 year of weekly data)
            val endDate = System.currentTimeMillis() / 1000
            val startDate = endDate - (365 * 24 * 60 * 60) // 1 year ago
            
            val response = withRetry {
                yahooFinanceApi!!.getHistoricalData(
                    symbol = ticker,
                    period1 = startDate,
                    period2 = endDate,
                    interval = "1wk", // Weekly data
                    events = "history"
                )
            }
            
            updateYahooRateLimitCounters()
            
            if (response.isSuccessful) {
                val data = response.body()
                return if (data?.chart?.result?.isNotEmpty() == true) {
                    val stockData = parseYahooFinanceResponse(ticker, data)
                    StockDataResult.Success(stockData)
                } else {
                    StockDataResult.Error("No data available for ticker $ticker from Yahoo Finance")
                }
            } else {
                return StockDataResult.Error("Yahoo Finance API error: ${response.code()} ${response.message()}")
            }
            
        } catch (e: IOException) {
            return StockDataResult.Error("Network error accessing Yahoo Finance: ${e.message}")
        } catch (e: HttpException) {
            return StockDataResult.Error("HTTP error from Yahoo Finance: ${e.code()} ${e.message()}")
        } catch (e: Exception) {
            return StockDataResult.Error("Unexpected error from Yahoo Finance: ${e.message}")
        }
    }
    
    /**
     * Implements exponential backoff retry
     */
    private suspend fun <T> withRetry(block: suspend () -> T): T {
        var lastException: Exception? = null
        var delayMs = INITIAL_RETRY_DELAY_MS
        
        repeat(MAX_RETRY_ATTEMPTS) { attempt ->
            try {
                return block()
            } catch (e: Exception) {
                lastException = e
                if (attempt < MAX_RETRY_ATTEMPTS - 1) {
                    delay(delayMs)
                    delayMs = (delayMs * 2).coerceAtMost(MAX_RETRY_DELAY_MS)
                }
            }
        }
        
        throw lastException!!
    }
    
    /**
     * Rate limiting for Alpha Vantage API
     */
    private suspend fun checkAlphaVantageRateLimit(): Boolean {
        val currentTime = System.currentTimeMillis()
        val currentDate = LocalDate.now()
        
        // Reset daily counter if new day
        if (currentDate.isAfter(lastDayReset)) {
            dailyCalls = 0
            lastDayReset = currentDate
        }
        
        // Check daily limit
        if (dailyCalls >= MAX_CALLS_PER_DAY) {
            return false
        }
        
        // Reset window counter if window expired
        if (currentTime - lastCallTime >= RATE_LIMIT_WINDOW_MS) {
            callsInCurrentWindow = 0
        }
        
        // Check per-minute limit
        if (callsInCurrentWindow >= MAX_CALLS_PER_MINUTE) {
            val waitTime = RATE_LIMIT_WINDOW_MS - (currentTime - lastCallTime)
            if (waitTime > 0) {
                delay(waitTime)
                callsInCurrentWindow = 0
            }
        }
        
        return true
    }
    
    /**
     * Updates Alpha Vantage rate limit counters
     */
    private fun updateRateLimitCounters() {
        lastCallTime = System.currentTimeMillis()
        callsInCurrentWindow++
        dailyCalls++
    }
    
    /**
     * Rate limiting for Yahoo Finance API
     */
    private fun checkYahooFinanceRateLimit(): Boolean {
        val currentTime = System.currentTimeMillis()
        
        if (currentTime - yahooLastCallTime >= YAHOO_RATE_LIMIT_WINDOW_MS) {
            yahooCalls = 0
        }
        
        return yahooCalls < YAHOO_MAX_CALLS_PER_MINUTE
    }
    
    /**
     * Updates Yahoo Finance rate limit counters
     */
    private fun updateYahooRateLimitCounters() {
        yahooLastCallTime = System.currentTimeMillis()
        yahooCalls++
    }
    
    /**
     * Gets Alpha Vantage API key from secure storage
     */
    private suspend fun getAlphaVantageApiKey(): String? {
        return secureStorageManager.getEncryptedData(KEY_ALPHA_VANTAGE_API_KEY)
    }
    
    /**
     * Sets Alpha Vantage API key in secure storage
     */
    suspend fun setAlphaVantageApiKey(apiKey: String): Boolean {
        return try {
            secureStorageManager.storeEncryptedData(KEY_ALPHA_VANTAGE_API_KEY, apiKey)
            true
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Parses Alpha Vantage API response
     */
    private fun parseAlphaVantageResponse(ticker: String, response: AlphaVantageResponse): StockData {
        val prices = mutableListOf<WeeklyPrice>()
        
        response.weeklyTimeSeries.forEach { (dateStr, priceData) ->
            try {
                val date = LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE)
                prices.add(
                    WeeklyPrice(
                        date = date,
                        open = priceData.open.toDouble(),
                        high = priceData.high.toDouble(),
                        low = priceData.low.toDouble(),
                        close = priceData.close.toDouble(),
                        volume = priceData.volume.toLong()
                    )
                )
            } catch (e: Exception) {
                // Skip invalid data points
            }
        }
        
        return StockData(
            ticker = ticker,
            weeklyPrices = prices.sortedBy { it.date },
            source = "Alpha Vantage",
            lastUpdated = System.currentTimeMillis()
        )
    }
    
    /**
     * Parses Yahoo Finance API response
     */
    private fun parseYahooFinanceResponse(ticker: String, response: YahooFinanceResponse): StockData {
        val prices = mutableListOf<WeeklyPrice>()
        val result = response.chart.result.first()
        
        val timestamps = result.timestamp
        val quotes = result.indicators.quote.first()
        
        timestamps.forEachIndexed { index, timestamp ->
            try {
                val date = LocalDate.ofEpochDay(timestamp / (24 * 60 * 60))
                prices.add(
                    WeeklyPrice(
                        date = date,
                        open = quotes.open[index] ?: 0.0,
                        high = quotes.high[index] ?: 0.0,
                        low = quotes.low[index] ?: 0.0,
                        close = quotes.close[index] ?: 0.0,
                        volume = quotes.volume[index] ?: 0L
                    )
                )
            } catch (e: Exception) {
                // Skip invalid data points
            }
        }
        
        return StockData(
            ticker = ticker,
            weeklyPrices = prices.sortedBy { it.date },
            source = "Yahoo Finance",
            lastUpdated = System.currentTimeMillis()
        )
    }
    
    /**
     * Alpha Vantage API interface
     */
    interface AlphaVantageApi {
        @GET("query")
        suspend fun getWeeklyTimeSeries(
            @Query("function") function: String,
            @Query("symbol") symbol: String,
            @Query("apikey") apikey: String
        ): Response<AlphaVantageResponse>
    }
    
    /**
     * Yahoo Finance API interface
     */
    interface YahooFinanceApi {
        @GET("v8/finance/chart/{symbol}")
        suspend fun getHistoricalData(
            @retrofit2.http.Path("symbol") symbol: String,
            @Query("period1") period1: Long,
            @Query("period2") period2: Long,
            @Query("interval") interval: String,
            @Query("events") events: String
        ): Response<YahooFinanceResponse>
    }
    
    /**
     * Data classes for API responses
     */
    data class AlphaVantageResponse(
        val weeklyTimeSeries: Map<String, AlphaVantagePrice>
    )
    
    data class AlphaVantagePrice(
        val open: String,
        val high: String,
        val low: String,
        val close: String,
        val volume: String
    )
    
    data class YahooFinanceResponse(
        val chart: YahooChart
    )
    
    data class YahooChart(
        val result: List<YahooResult>
    )
    
    data class YahooResult(
        val timestamp: List<Long>,
        val indicators: YahooIndicators
    )
    
    data class YahooIndicators(
        val quote: List<YahooQuote>
    )
    
    data class YahooQuote(
        val open: List<Double?>,
        val high: List<Double?>,
        val low: List<Double?>,
        val close: List<Double?>,
        val volume: List<Long?>
    )
    
    /**
     * Result classes
     */
    sealed class StockDataResult {
        data class Success(val data: StockData) : StockDataResult()
        data class Error(val message: String) : StockDataResult()
        
        val isSuccess: Boolean get() = this is Success
        val isError: Boolean get() = this is Error
    }
    
    data class StockData(
        val ticker: String,
        val weeklyPrices: List<WeeklyPrice>,
        val source: String,
        val lastUpdated: Long
    )
    
    data class WeeklyPrice(
        val date: LocalDate,
        val open: Double,
        val high: Double,
        val low: Double,
        val close: Double,
        val volume: Long
    )
}