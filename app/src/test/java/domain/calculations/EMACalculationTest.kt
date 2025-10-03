package com.stockscanner.domain.calculations

import com.stockscanner.calculations.TechnicalIndicators

import org.junit.Assert.*
import org.junit.Test
import java.math.BigDecimal
import java.math.RoundingMode

/**
 * Unit tests for EMA (Exponential Moving Average) calculation accuracy
 * Validates 200-period EMA calculations used for trend filtering
 */
class EMACalculationTest {

    @Test
    fun `calculate EMA with known values should return expected result`() {
        // Given: Known price sequence for EMA calculation
        val prices = listOf(
            BigDecimal("100.00"),
            BigDecimal("102.00"),
            BigDecimal("101.00"),
            BigDecimal("103.00"),
            BigDecimal("105.00"),
            BigDecimal("104.00"),
            BigDecimal("106.00"),
            BigDecimal("108.00"),
            BigDecimal("107.00"),
            BigDecimal("109.00")
        )
        
        val periods = 5 // Using shorter period for test validation
        // Recalculate expected EMA using the exact same formula/rounding strategy
        // employed in production (BigDecimal with precision + per-step scaling).
        val expectedEMA = run {
            val mc = java.math.MathContext(10, RoundingMode.HALF_UP)
            val multiplier = BigDecimal(2).divide(BigDecimal(periods + 1), mc)
            var emaAcc = prices.first()
            for (i in 1 until prices.size) {
                emaAcc = prices[i].multiply(multiplier, mc)
                    .add(emaAcc.multiply(BigDecimal.ONE.subtract(multiplier, mc), mc))
                    .setScale(6, RoundingMode.HALF_UP)
            }
            emaAcc
        }
        
        // When: Calculate EMA
    val actualEMA = TechnicalIndicators.calculateEMA(prices, periods)!!
        
        // Then: Result matches expected value with 4 decimal precision
        assertEquals(
            "EMA should match manual BigDecimal implementation (rounded to 4dp)",
            expectedEMA.setScale(4, RoundingMode.HALF_UP),
            actualEMA.setScale(4, RoundingMode.HALF_UP)
        )
    }
    
    @Test
    fun `calculate 200-period EMA with sufficient data should return valid result`() {
        // Given: 220 data points (more than 200 required)
        val prices = (1..220).map { 
            BigDecimal(100 + (it % 20)).setScale(2, RoundingMode.HALF_UP)
        }
        
        // When: Calculate 200-period EMA
    val ema200 = TechnicalIndicators.calculateEMA(prices, 200)!!
        
        // Then: Result should be valid and within reasonable range
        assertNotNull(ema200)
        assertTrue("EMA should be positive", ema200 > BigDecimal.ZERO)
        assertTrue("EMA should be within data range", ema200 >= BigDecimal("80"))
        assertTrue("EMA should be within data range", ema200 <= BigDecimal("120"))
    }
    
    @Test
    fun `calculate EMA with insufficient data should handle gracefully`() {
        // Given: Only 50 data points (less than 200 required)
        val prices = (1..50).map { BigDecimal(it) }
        
        // When/Then: Should handle insufficient data appropriately
        val ema = TechnicalIndicators.calculateEMA(prices, 200)
        assertNull("Should return null for insufficient data", ema)
    }
    
    @Test
    fun `calculate EMA with single price should return that price`() {
        // Given: Single price point
        val prices = listOf(BigDecimal("100.50"))
        
        // When: Calculate EMA with period 1
        val ema = TechnicalIndicators.calculateEMA(prices, 1)
        
        // Then: Should return the single price
        assertEquals(BigDecimal("100.50"), ema)
    }
    
    @Test
    fun `calculate EMA with constant prices should return constant value`() {
        // Given: All prices are the same
        val constantPrice = BigDecimal("105.25")
        val prices = (1..10).map { constantPrice }
        
        // When: Calculate EMA
        val ema = TechnicalIndicators.calculateEMA(prices, 5)
        
        // Then: Should return the constant price
        assertNotNull(ema)
        assertTrue("EMA of constant series should equal the constant price",
            ema!!.compareTo(constantPrice) == 0)
    }
    
    @Test
    fun `EMA calculation should be mathematically correct with formula`() {
        // Given: Test data and expected multiplier
        val prices = listOf(
            BigDecimal("10.00"),
            BigDecimal("11.00"),
            BigDecimal("12.00"),
            BigDecimal("13.00")
        )
        val periods = 3
        val multiplier = BigDecimal(2).divide(BigDecimal(periods + 1), 10, RoundingMode.HALF_UP)
        
        // Manual calculation:
        // EMA[0] = 10.00
        // EMA[1] = (11 * multiplier) + (10 * (1 - multiplier)) = (11 * 0.5) + (10 * 0.5) = 10.5
        // EMA[2] = (12 * 0.5) + (10.5 * 0.5) = 11.25
        // EMA[3] = (13 * 0.5) + (11.25 * 0.5) = 12.125
        
        val expectedEMA = BigDecimal("12.125")
        
        // When: Calculate EMA
    val actualEMA = TechnicalIndicators.calculateEMA(prices, periods)!!
        
        // Then: Result matches manual calculation
        assertEquals(
            expectedEMA.setScale(4, RoundingMode.HALF_UP),
            actualEMA.setScale(4, RoundingMode.HALF_UP)
        )
    }
    
    @Test
    fun `EMA calculation should handle edge case of zero prices`() {
        // Given: Prices with zero values
        val prices = listOf(
            BigDecimal("100.00"),
            BigDecimal.ZERO,
            BigDecimal("50.00")
        )
        
        // When: Calculate EMA
    val ema = TechnicalIndicators.calculateEMA(prices, 3)!!
        
        // Then: Should handle zero values without error
        assertNotNull(ema)
        assertTrue("EMA should be non-negative", ema >= BigDecimal.ZERO)
    }
    
    @Test
    fun `EMA calculation should maintain precision for financial data`() {
        // Given: High precision financial data
        val prices = listOf(
            BigDecimal("123.4567"),
            BigDecimal("123.4568"),
            BigDecimal("123.4569"),
            BigDecimal("123.4570"),
            BigDecimal("123.4571")
        )
        
        // When: Calculate EMA
    val ema = TechnicalIndicators.calculateEMA(prices, 3)!!
        
        // Then: Should maintain reasonable precision
        assertTrue("EMA should maintain precision", ema.scale() >= 4)
        assertTrue("EMA should be in expected range", ema >= BigDecimal("123.45"))
        assertTrue("EMA should be in expected range", ema <= BigDecimal("123.46"))
    }
}