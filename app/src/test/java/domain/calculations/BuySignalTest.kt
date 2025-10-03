package com.stockscanner.domain.calculations

import com.stockscanner.calculations.TechnicalIndicators

import org.junit.Assert.*
import org.junit.Test
import java.math.BigDecimal
import java.math.RoundingMode

/**
 * Unit tests for buy signal logic
 * Validates buy signal detection: Weekly Close > 200 EMA AND MACD Histogram > 0
 */
class BuySignalTest {

    @Test
    fun `buy signal should trigger when price above EMA and MACD histogram positive`() {
        // Given: Conditions for buy signal
        val currentPrice = BigDecimal("105.00")
        val ema200 = BigDecimal("100.00")
        val macdHistogram = BigDecimal("0.50")
        
        // When: Evaluate buy signal
        val buySignal = TechnicalIndicators.evaluateBuySignal(
            currentPrice, ema200, macdHistogram
        )
        
        // Then: Should trigger buy signal
        assertTrue("Buy signal should trigger when both conditions met", buySignal)
    }
    
    @Test
    fun `buy signal should not trigger when price below EMA`() {
        // Given: Price below EMA, positive MACD histogram
        val currentPrice = BigDecimal("95.00")
        val ema200 = BigDecimal("100.00")
        val macdHistogram = BigDecimal("0.50")
        
        // When: Evaluate buy signal
        val buySignal = TechnicalIndicators.evaluateBuySignal(
            currentPrice, ema200, macdHistogram
        )
        
        // Then: Should not trigger buy signal
        assertFalse("Buy signal should not trigger when price below EMA", buySignal)
    }
    
    @Test
    fun `buy signal should not trigger when MACD histogram negative`() {
        // Given: Price above EMA, negative MACD histogram
        val currentPrice = BigDecimal("105.00")
        val ema200 = BigDecimal("100.00")
        val macdHistogram = BigDecimal("-0.25")
        
        // When: Evaluate buy signal
        val buySignal = TechnicalIndicators.evaluateBuySignal(
            currentPrice, ema200, macdHistogram
        )
        
        // Then: Should not trigger buy signal
        assertFalse("Buy signal should not trigger when MACD histogram negative", buySignal)
    }
    
    @Test
    fun `buy signal should not trigger when both conditions fail`() {
        // Given: Price below EMA AND negative MACD histogram
        val currentPrice = BigDecimal("95.00")
        val ema200 = BigDecimal("100.00")
        val macdHistogram = BigDecimal("-0.25")
        
        // When: Evaluate buy signal
        val buySignal = TechnicalIndicators.evaluateBuySignal(
            currentPrice, ema200, macdHistogram
        )
        
        // Then: Should not trigger buy signal
        assertFalse("Buy signal should not trigger when both conditions fail", buySignal)
    }
    
    @Test
    fun `buy signal should handle edge case of price equal to EMA`() {
        // Given: Price exactly equal to EMA, positive MACD
        val currentPrice = BigDecimal("100.00")
        val ema200 = BigDecimal("100.00")
        val macdHistogram = BigDecimal("0.01")
        
        // When: Evaluate buy signal
        val buySignal = TechnicalIndicators.evaluateBuySignal(
            currentPrice, ema200, macdHistogram
        )
        
        // Then: Should not trigger (price must be ABOVE, not equal to EMA)
        assertFalse("Buy signal should not trigger when price equals EMA", buySignal)
    }
    
    @Test
    fun `buy signal should handle edge case of zero MACD histogram`() {
        // Given: Price above EMA, MACD histogram exactly zero
        val currentPrice = BigDecimal("105.00")
        val ema200 = BigDecimal("100.00")
        val macdHistogram = BigDecimal.ZERO
        
        // When: Evaluate buy signal
        val buySignal = TechnicalIndicators.evaluateBuySignal(
            currentPrice, ema200, macdHistogram
        )
        
        // Then: Should not trigger (histogram must be POSITIVE, not zero)
        assertFalse("Buy signal should not trigger when MACD histogram is zero", buySignal)
    }
    
    @Test
    fun `buy signal should work with very small positive MACD histogram`() {
        // Given: Price above EMA, very small positive MACD
        val currentPrice = BigDecimal("100.01")
        val ema200 = BigDecimal("100.00")
        val macdHistogram = BigDecimal("0.0001")
        
        // When: Evaluate buy signal
        val buySignal = TechnicalIndicators.evaluateBuySignal(
            currentPrice, ema200, macdHistogram
        )
        
        // Then: Should trigger (both conditions barely met)
        assertTrue("Buy signal should trigger with minimal positive values", buySignal)
    }
    
    @Test
    fun `buy signal should work with large differences`() {
        // Given: Price significantly above EMA, large positive MACD
        val currentPrice = BigDecimal("150.00")
        val ema200 = BigDecimal("100.00")
        val macdHistogram = BigDecimal("5.75")
        
        // When: Evaluate buy signal
        val buySignal = TechnicalIndicators.evaluateBuySignal(
            currentPrice, ema200, macdHistogram
        )
        
        // Then: Should trigger (strong buy signal)
        assertTrue("Buy signal should trigger with strong conditions", buySignal)
    }
    
    @Test
    fun `buy signal should handle high precision financial values`() {
        // Given: High precision financial data
        val currentPrice = BigDecimal("123.4567")
        val ema200 = BigDecimal("123.4566")
        val macdHistogram = BigDecimal("0.0012")
        
        // When: Evaluate buy signal
        val buySignal = TechnicalIndicators.evaluateBuySignal(
            currentPrice, ema200, macdHistogram
        )
        
        // Then: Should handle precision correctly
        assertTrue("Buy signal should handle high precision values", buySignal)
    }
    
    @Test
    fun `buy signal evaluation should be consistent with multiple calls`() {
        // Given: Same input parameters
        val currentPrice = BigDecimal("105.00")
        val ema200 = BigDecimal("100.00")
        val macdHistogram = BigDecimal("0.50")
        
        // When: Evaluate buy signal multiple times
        val result1 = TechnicalIndicators.evaluateBuySignal(currentPrice, ema200, macdHistogram)
        val result2 = TechnicalIndicators.evaluateBuySignal(currentPrice, ema200, macdHistogram)
        val result3 = TechnicalIndicators.evaluateBuySignal(currentPrice, ema200, macdHistogram)
        
        // Then: Results should be consistent
        assertEquals("Multiple evaluations should return same result", result1, result2)
        assertEquals("Multiple evaluations should return same result", result2, result3)
        assertTrue("All evaluations should return true for valid signal", result1)
    }
    
    @Test
    fun `buy signal should validate input parameters`() {
        // Given: Valid parameters
        val currentPrice = BigDecimal("105.00")
        val ema200 = BigDecimal("100.00")
        val macdHistogram = BigDecimal("0.50")
        
        // When/Then: Should handle valid parameters without exception
        assertNotNull("Should handle valid inputs", 
                     TechnicalIndicators.evaluateBuySignal(currentPrice, ema200, macdHistogram))
    }
    
    @Test
    fun `buy signal integration test with full calculation chain`() {
        // Given: Full historical data for complete signal calculation
        val prices = generateRealisticPriceData(250)
        val currentPrice = prices.last()
        
        // When: Calculate all components and evaluate signal
        val ema200 = TechnicalIndicators.calculateEMA(prices, 200)!!
        val macdResult = TechnicalIndicators.calculateMACD(prices)
        val buySignal = TechnicalIndicators.evaluateBuySignal(
            currentPrice, ema200, macdResult.histogram
        )

        val expectedSignal = (currentPrice > ema200) && (macdResult.histogram > BigDecimal.ZERO)
        assertEquals("Manual calculation should match function result", expectedSignal, buySignal)
    }
    
    /**
     * Helper function to generate realistic price data for testing
     */
    private fun generateRealisticPriceData(count: Int): List<BigDecimal> {
        val basePrice = BigDecimal("100.00")
        return (1..count).map { i ->
            // Create realistic price movement with trend and volatility
            val trend = i * 0.02 // Slight upward trend
            val volatility = Math.sin(i * 0.3) * 2 // Random-like volatility
            val noise = (Math.random() - 0.5) * 0.5 // Small random noise
            
            basePrice.add(BigDecimal(trend + volatility + noise))
                     .setScale(2, RoundingMode.HALF_UP)
        }
    }
}