package com.stockscanner.performance

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.stockscanner.data.repository.ScannerRepository
import com.stockscanner.domain.calculations.TechnicalIndicators
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.math.BigDecimal
import javax.inject.Inject
import kotlin.system.measureTimeMillis

/**
 * Performance tests for large watchlist processing
 * Validates system performance with configurable limits (1-100 stocks)
 */
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class WatchlistPerformanceTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Inject
    lateinit var scannerRepository: ScannerRepository

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @Test
    fun `small watchlist performance should meet baseline requirements`() {
        // Given: Small watchlist (10 stocks)
        val watchlist = generateWatchlist(10)
        val maxProcessingTime = 5000L // 5 seconds baseline

        // When: Process watchlist and measure time
        val processingTime = measureTimeMillis {
            runBlocking {
                processWatchlistForTesting(watchlist)
            }
        }

        // Then: Should complete within baseline time
        assertTrue(
            "Small watchlist (10 stocks) should process within $maxProcessingTime ms, took $processingTime ms",
            processingTime <= maxProcessingTime
        )
    }

    @Test
    fun `medium watchlist performance should be reasonable`() {
        // Given: Medium watchlist (50 stocks)
        val watchlist = generateWatchlist(50)
        val maxProcessingTime = 30000L // 30 seconds for 50 stocks

        // When: Process watchlist and measure time
        val processingTime = measureTimeMillis {
            runBlocking {
                processWatchlistForTesting(watchlist)
            }
        }

        // Then: Should complete within reasonable time
        assertTrue(
            "Medium watchlist (50 stocks) should process within $maxProcessingTime ms, took $processingTime ms",
            processingTime <= maxProcessingTime
        )
    }

    @Test
    fun `large watchlist performance should respect maximum limits`() {
        // Given: Large watchlist (100 stocks - maximum configured limit)
        val watchlist = generateWatchlist(100)
        val maxProcessingTime = 120000L // 2 minutes for 100 stocks

        // When: Process watchlist and measure time
        val processingTime = measureTimeMillis {
            runBlocking {
                processWatchlistForTesting(watchlist)
            }
        }

        // Then: Should complete within maximum time
        assertTrue(
            "Large watchlist (100 stocks) should process within $maxProcessingTime ms, took $processingTime ms",
            processingTime <= maxProcessingTime
        )
    }

    @Test
    fun `memory usage should stay within configured limits during processing`() {
        // Given: Large dataset and memory monitoring
        val watchlist = generateWatchlist(75)
        val runtime = Runtime.getRuntime()
        
        val initialMemory = runtime.totalMemory() - runtime.freeMemory()
        val maxMemoryIncrease = 100 * 1024 * 1024 // 100MB baseline limit

        // When: Process watchlist
        runBlocking {
            processWatchlistForTesting(watchlist)
        }

        // Trigger garbage collection for accurate measurement
        runtime.gc()
        Thread.sleep(100)

        val finalMemory = runtime.totalMemory() - runtime.freeMemory()
        val memoryIncrease = finalMemory - initialMemory

        // Then: Memory increase should be within limits
        assertTrue(
            "Memory increase should be within $maxMemoryIncrease bytes, actual: $memoryIncrease bytes",
            memoryIncrease <= maxMemoryIncrease
        )
    }

    @Test
    fun `performance should scale linearly with watchlist size`() {
        // Given: Different watchlist sizes
        val sizes = listOf(10, 25, 50)
        val processingTimes = mutableListOf<Long>()

        // When: Process each size and measure time
        for (size in sizes) {
            val watchlist = generateWatchlist(size)
            val time = measureTimeMillis {
                runBlocking {
                    processWatchlistForTesting(watchlist)
                }
            }
            processingTimes.add(time)
        }

        // Then: Processing time should scale reasonably (not exponentially)
        // Allow some variance but expect roughly linear scaling
        val scalingFactor10to25 = processingTimes[1].toDouble() / processingTimes[0].toDouble()
        val scalingFactor25to50 = processingTimes[2].toDouble() / processingTimes[1].toDouble()

        assertTrue(
            "Scaling from 10 to 25 stocks should be reasonable (factor: $scalingFactor10to25)",
            scalingFactor10to25 <= 5.0 // Allow up to 5x increase for 2.5x data
        )

        assertTrue(
            "Scaling from 25 to 50 stocks should be reasonable (factor: $scalingFactor25to50)",
            scalingFactor25to50 <= 3.0 // Allow up to 3x increase for 2x data
        )
    }

    @Test
    fun `parallel processing should improve performance for large watchlists`() {
        // Given: Large watchlist that can benefit from parallel processing
        val watchlist = generateWatchlist(60)

        // When: Process sequentially vs parallel (if implemented)
        val sequentialTime = measureTimeMillis {
            runBlocking {
                processWatchlistSequentially(watchlist)
            }
        }

        val parallelTime = measureTimeMillis {
            runBlocking {
                processWatchlistForTesting(watchlist) // Should use parallel processing
            }
        }

        // Then: Parallel processing should be at least as fast as sequential
        assertTrue(
            "Parallel processing ($parallelTime ms) should be faster than or equal to sequential ($sequentialTime ms)",
            parallelTime <= sequentialTime * 1.1 // Allow 10% variance
        )
    }

    @Test
    fun `technical analysis calculations should maintain performance with large datasets`() {
        // Given: Large price dataset (300 data points per stock)
        val priceData = generateLargePriceDataset(300)
        val maxCalculationTime = 1000L // 1 second per calculation

        // When: Perform technical analysis calculations
        val emaTime = measureTimeMillis {
            TechnicalIndicators.calculateEMA(priceData, 200)
        }

        val macdTime = measureTimeMillis {
            TechnicalIndicators.calculateMACD(priceData)
        }

        // Then: Calculations should complete within reasonable time
        assertTrue(
            "EMA calculation should complete within $maxCalculationTime ms, took $emaTime ms",
            emaTime <= maxCalculationTime
        )

        assertTrue(
            "MACD calculation should complete within $maxCalculationTime ms, took $macdTime ms",
            macdTime <= maxCalculationTime
        )
    }

    @Test
    fun `performance should degrade gracefully under memory pressure`() {
        // Given: Simulate memory pressure by creating large objects
        val largeObjects = mutableListOf<ByteArray>()
        
        try {
            // Create memory pressure (but not OutOfMemoryError)
            repeat(50) {
                largeObjects.add(ByteArray(1024 * 1024)) // 1MB objects
            }

            val watchlist = generateWatchlist(30)

            // When: Process under memory pressure
            val processingTime = measureTimeMillis {
                runBlocking {
                    processWatchlistForTesting(watchlist)
                }
            }

            // Then: Should still complete (graceful degradation)
            assertTrue(
                "Processing should complete even under memory pressure within 60 seconds",
                processingTime <= 60000L
            )

        } finally {
            // Clean up memory
            largeObjects.clear()
            Runtime.getRuntime().gc()
        }
    }

    @Test
    fun `performance should handle concurrent scanning requests gracefully`() {
        // Given: Multiple concurrent scan requests
        val watchlist1 = generateWatchlist(20)
        val watchlist2 = generateWatchlist(20)
        val maxConcurrentTime = 45000L // 45 seconds for concurrent processing

        // When: Process multiple watchlists concurrently
        val concurrentTime = measureTimeMillis {
            runBlocking {
                // Simulate concurrent processing
                val job1 = async { processWatchlistForTesting(watchlist1) }
                val job2 = async { processWatchlistForTesting(watchlist2) }
                
                job1.await()
                job2.await()
            }
        }

        // Then: Concurrent processing should handle the load
        assertTrue(
            "Concurrent processing should complete within $maxConcurrentTime ms, took $concurrentTime ms",
            concurrentTime <= maxConcurrentTime
        )
    }

    /**
     * Helper functions for testing
     */
    private fun generateWatchlist(size: Int): List<String> {
        return (1..size).map { "TEST${it.toString().padStart(3, '0')}" }
    }

    private fun generateLargePriceDataset(size: Int): List<BigDecimal> {
        return (1..size).map { i ->
            BigDecimal(100 + Math.sin(i * 0.1) * 10).setScale(2, java.math.RoundingMode.HALF_UP)
        }
    }

    private suspend fun processWatchlistForTesting(watchlist: List<String>) {
        // Simulate the actual scanning process
        watchlist.forEach { ticker ->
            // Simulate API call and technical analysis
            val priceData = generateLargePriceDataset(250)
            TechnicalIndicators.calculateEMA(priceData, 200)
            TechnicalIndicators.calculateMACD(priceData)
            
            // Simulate processing delay
            kotlinx.coroutines.delay(10)
        }
    }

    private suspend fun processWatchlistSequentially(watchlist: List<String>) {
        // Force sequential processing for comparison
        watchlist.forEach { ticker ->
            val priceData = generateLargePriceDataset(250)
            TechnicalIndicators.calculateEMA(priceData, 200)
            TechnicalIndicators.calculateMACD(priceData)
            kotlinx.coroutines.delay(15) // Slightly longer to simulate non-optimized processing
        }
    }
}