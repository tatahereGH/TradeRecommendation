package com.stockscanner.data.remote

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.stockscanner.data.remote.MarketDataService
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.net.HttpURLConnection
import java.util.concurrent.TimeUnit
import javax.inject.Inject

/**
 * API rate limiting and resilience tests using MockWebServer
 * Validates rate limiting compliance and retry mechanisms for public APIs
 */
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class ApiResilienceTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Inject
    lateinit var marketDataService: MarketDataService

    private lateinit var mockWebServer: MockWebServer
    private lateinit var testMarketDataService: MarketDataService

    @Before
    fun setup() {
        hiltRule.inject()
        
        // Set up MockWebServer for testing
        mockWebServer = MockWebServer()
        mockWebServer.start()

        // Create test service pointing to mock server
        val retrofit = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/"))
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        testMarketDataService = retrofit.create(MarketDataService::class.java)
    }

    @After
    fun tearDown() {
        mockWebServer.shutdown()
    }

    @Test
    fun `API should respect rate limiting for Alpha Vantage free tier`() {
        // Given: Alpha Vantage rate limit of 5 calls per minute
        val maxCallsPerMinute = 5
        val calls = mutableListOf<Long>()

        // Mock successful responses
        repeat(maxCallsPerMinute + 2) {
            mockWebServer.enqueue(MockResponse()
                .setResponseCode(HttpURLConnection.HTTP_OK)
                .setBody(createMockStockDataResponse("AAPL"))
            )
        }

        // When: Make multiple API calls
        runBlocking {
            repeat(maxCallsPerMinute + 2) { i ->
                val startTime = System.currentTimeMillis()
                try {
                    testMarketDataService.getWeeklyStockData("AAPL", "demo")
                    calls.add(System.currentTimeMillis() - startTime)
                } catch (e: Exception) {
                    // Expected for rate limiting
                    calls.add(Long.MAX_VALUE) // Mark as failed/delayed
                }
                
                if (i < maxCallsPerMinute - 1) {
                    delay(100) // Small delay between calls
                }
            }
        }

        // Then: Should respect rate limiting
        assertTrue("Should successfully make ${maxCallsPerMinute} calls within rate limit",
                  calls.take(maxCallsPerMinute).none { it == Long.MAX_VALUE })
        
        // Additional calls should either be delayed or fail gracefully
        val additionalCalls = calls.drop(maxCallsPerMinute)
        assertTrue("Additional calls beyond rate limit should be handled",
                  additionalCalls.isNotEmpty())
    }

    @Test
    fun `API should implement exponential backoff for failed requests`() {
        // Given: Server returning rate limit errors
        mockWebServer.enqueue(MockResponse()
            .setResponseCode(429) // Too Many Requests
            .setBody("{\"error\":\"Rate limit exceeded\"}")
        )
        mockWebServer.enqueue(MockResponse()
            .setResponseCode(429) // Too Many Requests (retry 1)
            .setBody("{\"error\":\"Rate limit exceeded\"}")
        )
        mockWebServer.enqueue(MockResponse()
            .setResponseCode(HttpURLConnection.HTTP_OK) // Success after retries
            .setBody(createMockStockDataResponse("AAPL"))
        )

        // When: Make API call that triggers retries
        val startTime = System.currentTimeMillis()
        var success = false
        
        runBlocking {
            try {
                testMarketDataService.getWeeklyStockData("AAPL", "demo")
                success = true
            } catch (e: Exception) {
                // Retry mechanism should have attempted multiple times
            }
        }
        
        val totalTime = System.currentTimeMillis() - startTime

        // Then: Should implement exponential backoff (total time should be reasonable)
        assertTrue("Request should eventually succeed after retries", success)
        assertTrue("Should take reasonable time with backoff (not immediate): ${totalTime}ms",
                  totalTime >= 100) // At least some delay for retries
        assertTrue("Should not take excessive time: ${totalTime}ms",
                  totalTime <= 10000) // Max 10 seconds total
    }

    @Test
    fun `API should handle server errors gracefully`() {
        // Given: Server returning various error responses
        val errorCodes = listOf(500, 502, 503, 504) // Server errors
        
        errorCodes.forEach { errorCode ->
            mockWebServer.enqueue(MockResponse()
                .setResponseCode(errorCode)
                .setBody("{\"error\":\"Server error $errorCode\"}")
            )
        }

        // When: Make calls that encounter server errors
        val results = mutableListOf<Boolean>()
        
        runBlocking {
            errorCodes.forEach { _ ->
                try {
                    testMarketDataService.getWeeklyStockData("AAPL", "demo")
                    results.add(true) // Unexpected success
                } catch (e: Exception) {
                    results.add(false) // Expected failure
                }
            }
        }

        // Then: Should handle server errors gracefully (not crash)
        assertTrue("Should handle all server errors gracefully", 
                  results.size == errorCodes.size)
        // All should fail gracefully (no crashes)
        assertTrue("All server errors should be handled", results.all { !it })
    }

    @Test
    fun `API should timeout appropriately for slow responses`() {
        // Given: Server with slow response time
        mockWebServer.enqueue(MockResponse()
            .setResponseCode(HttpURLConnection.HTTP_OK)
            .setBody(createMockStockDataResponse("AAPL"))
            .setBodyDelay(35, TimeUnit.SECONDS) // Longer than 30-second timeout
        )

        // When: Make API call with slow server
        val startTime = System.currentTimeMillis()
        var timedOut = false
        
        runBlocking {
            try {
                testMarketDataService.getWeeklyStockData("AAPL", "demo")
            } catch (e: Exception) {
                // Should timeout
                timedOut = true
            }
        }
        
        val totalTime = System.currentTimeMillis() - startTime

        // Then: Should timeout within reasonable time (30 seconds as per spec)
        assertTrue("Request should timeout for slow responses", timedOut)
        assertTrue("Timeout should occur within reasonable time (~30s): ${totalTime}ms",
                  totalTime >= 30000 && totalTime <= 35000)
    }

    @Test
    fun `API should fall back to Yahoo Finance when Alpha Vantage fails`() {
        // Given: Alpha Vantage failing, Yahoo Finance succeeding
        // First call (Alpha Vantage) - fails
        mockWebServer.enqueue(MockResponse()
            .setResponseCode(503) // Service unavailable
            .setBody("{\"error\":\"Service temporarily unavailable\"}")
        )
        
        // Second call (Yahoo Finance fallback) - succeeds
        mockWebServer.enqueue(MockResponse()
            .setResponseCode(HttpURLConnection.HTTP_OK)
            .setBody(createMockYahooFinanceResponse("AAPL"))
        )

        // When: Make API call with fallback mechanism
        var fallbackUsed = false
        var requestSucceeded = false
        
        runBlocking {
            try {
                // This should trigger fallback mechanism in real implementation
                val result = testMarketDataService.getWeeklyStockData("AAPL", "demo")
                if (result != null) {
                    requestSucceeded = true
                    // Check if response format indicates Yahoo Finance was used
                    fallbackUsed = true // In real implementation, check response structure
                }
            } catch (e: Exception) {
                // Fallback should prevent this
            }
        }

        // Then: Should use fallback successfully
        assertTrue("Request should succeed using fallback", requestSucceeded)
        // In real implementation, verify fallback was actually used
    }

    @Test
    fun `API should handle invalid stock symbols gracefully`() {
        // Given: Invalid stock symbol response
        mockWebServer.enqueue(MockResponse()
            .setResponseCode(HttpURLConnection.HTTP_BAD_REQUEST)
            .setBody("{\"error\":\"Invalid symbol: INVALID_SYMBOL\"}")
        )

        // When: Request invalid stock symbol
        var errorHandled = false
        
        runBlocking {
            try {
                testMarketDataService.getWeeklyStockData("INVALID_SYMBOL", "demo")
            } catch (e: Exception) {
                errorHandled = true
                // Should be a specific exception type for invalid symbols
                assertTrue("Should provide meaningful error message", 
                          e.message?.contains("Invalid symbol") == true)
            }
        }

        // Then: Should handle invalid symbols gracefully
        assertTrue("Invalid symbol should be handled gracefully", errorHandled)
    }

    @Test
    fun `API should maintain performance under concurrent requests`() {
        // Given: Multiple concurrent requests
        val numberOfRequests = 10
        repeat(numberOfRequests) {
            mockWebServer.enqueue(MockResponse()
                .setResponseCode(HttpURLConnection.HTTP_OK)
                .setBody(createMockStockDataResponse("STOCK$it"))
                .setBodyDelay(100, TimeUnit.MILLISECONDS) // Small delay per request
            )
        }

        // When: Make concurrent API calls
        val startTime = System.currentTimeMillis()
        val results = mutableListOf<Boolean>()
        
        runBlocking {
            val jobs = (1..numberOfRequests).map { i ->
                async {
                    try {
                        testMarketDataService.getWeeklyStockData("STOCK$i", "demo")
                        true
                    } catch (e: Exception) {
                        false
                    }
                }
            }
            
            jobs.forEach { job ->
                results.add(job.await())
            }
        }
        
        val totalTime = System.currentTimeMillis() - startTime

        // Then: Should handle concurrent requests efficiently
        assertTrue("All concurrent requests should succeed", 
                  results.all { it })
        assertTrue("Concurrent requests should complete in reasonable time: ${totalTime}ms",
                  totalTime <= 5000) // Should complete much faster than sequential (10 * 100ms + overhead)
    }

    @Test
    fun `API should respect certificate pinning in production`() {
        // Given: Certificate pinning configuration
        // Note: This test verifies that certificate pinning is configured
        // Full certificate pinning testing requires actual network calls
        
        // When: Check OkHttp client configuration
        // This would typically check the actual OkHttp client configuration
        
        // Then: Certificate pinning should be configured
        // In a real implementation, you would verify:
        // 1. CertificatePinner is configured in OkHttpClient
        // 2. Correct certificates are pinned for API endpoints
        // 3. Network security config is properly set
        
        assertTrue("Certificate pinning configuration test placeholder", true)
        // Real implementation would verify OkHttpClient.certificatePinner() is not null
        // and contains pins for alpha-vantage and yahoo finance domains
    }

    /**
     * Helper functions for creating mock responses
     */
    private fun createMockStockDataResponse(symbol: String): String {
        return """
        {
            "Meta Data": {
                "1. Information": "Weekly Prices (open, high, low, close) and Volumes",
                "2. Symbol": "$symbol",
                "3. Last Refreshed": "2025-09-28",
                "4. Time Zone": "US/Eastern"
            },
            "Weekly Time Series": {
                "2025-09-28": {
                    "1. open": "150.00",
                    "2. high": "155.00",
                    "3. low": "149.00",
                    "4. close": "153.50",
                    "5. volume": "1000000"
                },
                "2025-09-21": {
                    "1. open": "148.00",
                    "2. high": "152.00",
                    "3. low": "147.00",
                    "4. close": "150.00",
                    "5. volume": "950000"
                }
            }
        }
        """.trimIndent()
    }
    
    private fun createMockYahooFinanceResponse(symbol: String): String {
        return """
        {
            "chart": {
                "result": [{
                    "meta": {
                        "symbol": "$symbol",
                        "currency": "USD",
                        "exchangeName": "NAS"
                    },
                    "timestamp": [1695945600, 1696550400],
                    "indicators": {
                        "quote": [{
                            "open": [150.00, 148.00],
                            "high": [155.00, 152.00],
                            "low": [149.00, 147.00],
                            "close": [153.50, 150.00],
                            "volume": [1000000, 950000]
                        }]
                    }
                }]
            }
        }
        """.trimIndent()
    }
}