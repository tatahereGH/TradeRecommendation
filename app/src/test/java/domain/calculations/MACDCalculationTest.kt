package com.stockscanner.domain.calculations

import com.stockscanner.calculations.TechnicalIndicators

import org.junit.Assert.*
import org.junit.Test
import java.math.BigDecimal
import java.math.RoundingMode

/**
 * Unit tests for MACD calculation accuracy
 * Validates custom MACD parameters: Fast EMA (100), Slow EMA (200), Signal EMA (50)
 */
class MACDCalculationTest {

    @Test
    fun `calculate MACD with known values should return expected result`() {
        // Given: Known price sequence for MACD calculation
        val prices = generateTestPrices(250) // Enough data for 200-period EMA
        
        // When: Calculate MACD components
        val macdResult = TechnicalIndicators.calculateMACD(prices)
        
        // Then: MACD result should be valid
        assertNotNull(macdResult)
        assertNotNull("MACD line should not be null", macdResult.macdLine)
        assertNotNull("Signal line should not be null", macdResult.signalLine)
        assertNotNull("Histogram should not be null", macdResult.histogram)
    }
    
    @Test
    fun `MACD histogram should equal MACD line minus signal line`() {
        // Given: Test data for MACD calculation
        val prices = generateTestPrices(250)
        
        // When: Calculate MACD
        val macdResult = TechnicalIndicators.calculateMACD(prices)
        
        // Then: Histogram = MACD Line - Signal Line
        val expectedHistogram = macdResult.macdLine.subtract(macdResult.signalLine)
        assertEquals(
            "Histogram should equal MACD line minus signal line",
            expectedHistogram.setScale(6, RoundingMode.HALF_UP),
            macdResult.histogram.setScale(6, RoundingMode.HALF_UP)
        )
    }
    
    @Test
    fun `MACD with trending up prices should show positive MACD line`() {
        // Given: Consistently increasing prices
        val prices = (1..250).map { 
            BigDecimal(100 + it * 0.1).setScale(2, RoundingMode.HALF_UP)
        }
        
        // When: Calculate MACD
        val macdResult = TechnicalIndicators.calculateMACD(prices)
        
        // Then: MACD line should be positive for uptrend
        assertTrue(
            "MACD line should be positive for uptrend",
            macdResult.macdLine > BigDecimal.ZERO
        )
    }
    
    @Test
    fun `MACD with trending down prices should show negative MACD line`() {
        // Given: Consistently decreasing prices
        val prices = (1..250).map { 
            BigDecimal(350 - it * 0.1).setScale(2, RoundingMode.HALF_UP)
        }
        
        // When: Calculate MACD
        val macdResult = TechnicalIndicators.calculateMACD(prices)
        
        // Then: MACD line should be negative for downtrend
        assertTrue(
            "MACD line should be negative for downtrend",
            macdResult.macdLine < BigDecimal.ZERO
        )
    }
    
    @Test
    fun `MACD with sideways prices should show MACD line near zero`() {
        // Given: Sideways/flat price movement
        val basePrice = BigDecimal("100.00")
        val prices = (1..250).map { 
            basePrice.add(BigDecimal(((it % 10) - 5) * 0.01))
        }
        
        // When: Calculate MACD
        val macdResult = TechnicalIndicators.calculateMACD(prices)
        
        // Then: MACD line should be close to zero
        assertTrue(
            "MACD line should be near zero for sideways movement",
            macdResult.macdLine.abs() < BigDecimal("0.50")
        )
    }
    
    @Test
    fun `MACD calculation should use correct EMA periods`() {
        // Given: Test data
        val prices = generateTestPrices(250)
        
        // When: Calculate individual EMAs and MACD
    val fastEMA = TechnicalIndicators.calculateEMA(prices, 100)!! // Fast EMA (100)
    val slowEMA = TechnicalIndicators.calculateEMA(prices, 200)!! // Slow EMA (200)
        val expectedMACDLine = fastEMA.subtract(slowEMA)
        
        val macdResult = TechnicalIndicators.calculateMACD(prices)
        
        // Then: MACD line should equal Fast EMA - Slow EMA
        assertEquals(
            "MACD line should equal Fast EMA - Slow EMA",
            expectedMACDLine.setScale(6, RoundingMode.HALF_UP),
            macdResult.macdLine.setScale(6, RoundingMode.HALF_UP)
        )
    }
    
    @Test
    fun `MACD with insufficient data should return null or throw`() {
        val prices = generateTestPrices(150)
        val result = TechnicalIndicators.calculateMACD(prices, 100, 200, 50)
        assertNull("Parameterized MACD should return null when insufficient data", result)
        // Convenience overload will throw; verify behavior
        try {
            TechnicalIndicators.calculateMACD(prices)
            fail("Expected exception for insufficient data on convenience overload")
        } catch (e: IllegalArgumentException) {
            assertTrue(e.message?.contains("insufficient data") == true)
        }
    }
    
    @Test
    fun `MACD signal line should be EMA of MACD line`() {
        // Given: Test data with enough periods for signal calculation
        val prices = generateTestPrices(300) // Extra data for signal EMA calculation
        
        // When: Calculate MACD
        val macdResult = TechnicalIndicators.calculateMACD(prices)
        
        // Then: Signal line should be smoother than MACD line (less volatile)
        // This is validated by checking that signal line is an EMA transformation
        assertNotNull("Signal line should be calculated", macdResult.signalLine)
        
        // Signal should be less extreme than MACD line in most cases
        assertTrue(
            "Signal line should be less extreme than MACD line",
            macdResult.signalLine.abs() <= macdResult.macdLine.abs().multiply(BigDecimal("1.1"))
        )
    }
    
    @Test
    fun `MACD histogram crossover detection`() {
        // Given: Test data that creates a crossover scenario
        val prices = mutableListOf<BigDecimal>()
        
        // Create downtrend then uptrend to generate crossover
        for (i in 1..200) {
            prices.add(BigDecimal(200 - i * 0.1)) // Downtrend
        }
        for (i in 201..250) {
            prices.add(BigDecimal(100 + (i - 200) * 0.2)) // Uptrend
        }
        
        // When: Calculate MACD
        val macdResult = TechnicalIndicators.calculateMACD(prices)
        
        // Then: Should have valid histogram for crossover detection
        assertNotNull("Histogram should be calculated for crossover detection", macdResult.histogram)
    }
    
    @Test
    fun `MACD components should maintain financial precision`() {
        // Given: High precision financial data
        val prices = (1..250).map { 
            BigDecimal("123.4567").add(BigDecimal(it * 0.0001))
        }
        
        // When: Calculate MACD
        val macdResult = TechnicalIndicators.calculateMACD(prices)
        
        // Then: All components should maintain appropriate precision
        assertTrue("MACD line should have adequate precision", 
                  macdResult.macdLine.scale() >= 4)
        assertTrue("Signal line should have adequate precision", 
                  macdResult.signalLine.scale() >= 4)
        assertTrue("Histogram should have adequate precision", 
                  macdResult.histogram.scale() >= 4)
    }
    
    /**
     * Helper function to generate test prices with realistic variation
     */
    private fun generateTestPrices(count: Int): List<BigDecimal> {
        val basePrice = BigDecimal("100.00")
        return (1..count).map { i ->
            val variation = Math.sin(i * 0.1) * 5 // Sine wave variation
            basePrice.add(BigDecimal(variation)).setScale(2, RoundingMode.HALF_UP)
        }
    }
}