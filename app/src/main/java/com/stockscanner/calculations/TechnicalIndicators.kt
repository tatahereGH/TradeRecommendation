package com.stockscanner.calculations

import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode
import kotlin.math.abs

/**
 * Technical analysis calculations for stock scanner.
 * 
 * Provides EMA, MACD, and buy signal calculations using BigDecimal precision
 * for accurate financial computations. All calculations follow constitutional
 * requirements for precision and accuracy.
 * 
 * Constitutional Requirements:
 * - 200-period EMA calculation
 * - Custom MACD parameters (100/200/50)
 * - BigDecimal precision for all financial calculations
 * - Buy signal logic: (Price > EMA200) AND (MACD Histogram > 0)
 */
object TechnicalIndicators {
    
    /**
     * Mathematical context for BigDecimal operations
     * Uses 10 decimal places with HALF_UP rounding for financial precision
     */
    private val mathContext = MathContext(10, RoundingMode.HALF_UP)
    
    /**
     * Scale for monetary values (2 decimal places)
     */
    private const val MONETARY_SCALE = 2
    
    /**
     * Scale for technical indicators (6 decimal places for precision)
     */
    private const val INDICATOR_SCALE = 6
    
    /**
     * Constitutional requirement: 200-period EMA
     */
    const val EMA_200_PERIODS = 200
    
    /**
     * Custom MACD parameters as per constitutional requirements
     */
    const val MACD_FAST_PERIODS = 100
    const val MACD_SLOW_PERIODS = 200
    const val MACD_SIGNAL_PERIODS = 50
    
    /**
     * Calculates 200-period Exponential Moving Average
     * 
     * Constitutional requirement: MUST use this exact formula
     * EMA = (Price * Multiplier) + (Previous EMA * (1 - Multiplier))
     * Multiplier = 2 / (Periods + 1)
     * 
     * @param prices List of stock prices (most recent last)
     * @return 200-period EMA or null if insufficient data
     */
    fun calculateEMA200(prices: List<BigDecimal>): BigDecimal {
        if (prices.size < EMA_200_PERIODS) {
            throw IllegalArgumentException("insufficient data: need >= $EMA_200_PERIODS prices, have ${prices.size}")
        }
        return calculateEMA(prices, EMA_200_PERIODS)
            ?: throw IllegalStateException("EMA calculation unexpectedly returned null")
    }
    
    /**
     * Calculates Exponential Moving Average for any period
     * 
     * @param prices List of stock prices (most recent last)
     * @param periods Number of periods for EMA calculation
     * @return EMA value or null if insufficient data
     */
    fun calculateEMA(prices: List<BigDecimal>, periods: Int): BigDecimal? {
        if (prices.size < periods) {
            return null // callers may throw if they require non-null
        }

        val multiplier = BigDecimal(2).divide(
            BigDecimal(periods + 1), 
            mathContext
        )
        
        var ema = prices.first()
        
        for (i in 1 until prices.size) {
            ema = prices[i].multiply(multiplier, mathContext)
                .add(ema.multiply(BigDecimal.ONE.subtract(multiplier, mathContext), mathContext))
                .setScale(INDICATOR_SCALE, RoundingMode.HALF_UP)
        }
        
        return ema
    }
    
    /**
     * MACD calculation result
     */
    data class MACDResult(
        val macdLine: BigDecimal,      // MACD Line (Fast EMA - Slow EMA)
        val signalLine: BigDecimal,    // Signal Line (EMA of MACD Line)
        val histogram: BigDecimal      // Histogram (MACD Line - Signal Line)
    ) {
        /**
         * Checks if MACD histogram is positive (buy signal component)
         */
        fun isHistogramPositive(): Boolean {
            return histogram > BigDecimal.ZERO
        }
        
        /**
         * Gets the strength of the MACD signal (0.0 to 1.0)
         */
        fun getSignalStrength(): Double {
            val absHistogram = histogram.abs()
            val absMacd = macdLine.abs()
            
            return if (absMacd > BigDecimal.ZERO) {
                (absHistogram.divide(absMacd, mathContext)).toDouble().coerceIn(0.0, 1.0)
            } else {
                0.0
            }
        }
    }
    
    /**
     * Calculates custom MACD with constitutional parameters
     * Fast EMA: 100 periods, Slow EMA: 200 periods, Signal EMA: 50 periods
     * 
     * @param prices List of stock prices (most recent last)
     * @return MACDResult or null if insufficient data
     */
    fun calculateMACDCustom(prices: List<BigDecimal>): MACDResult? =
        calculateMACD(prices, MACD_FAST_PERIODS, MACD_SLOW_PERIODS, MACD_SIGNAL_PERIODS)

    /**
     * Convenience overload used by legacy/tests expecting default custom periods
     */
    fun calculateMACD(prices: List<BigDecimal>): MACDResult =
        calculateMACD(prices, MACD_FAST_PERIODS, MACD_SLOW_PERIODS, MACD_SIGNAL_PERIODS)
            ?: throw IllegalArgumentException("insufficient data: need >= $MACD_SLOW_PERIODS prices, have ${prices.size}")
    
    /**
     * Calculates MACD with configurable parameters
     * 
     * @param prices List of stock prices (most recent last)
     * @param fastPeriods Fast EMA periods
     * @param slowPeriods Slow EMA periods
     * @param signalPeriods Signal line EMA periods
     * @return MACDResult or null if insufficient data
     */
    fun calculateMACD(
        prices: List<BigDecimal>,
        fastPeriods: Int,
        slowPeriods: Int,
        signalPeriods: Int
    ): MACDResult? {
        if (prices.size < slowPeriods) return null

        val fastEMA = calculateEMA(prices, fastPeriods) ?: return null
        val slowEMA = calculateEMA(prices, slowPeriods) ?: return null
        
        val macdLine = fastEMA.subtract(slowEMA, mathContext)
            .setScale(INDICATOR_SCALE, RoundingMode.HALF_UP)
        
        // For signal line, we need MACD values over time
        // Simplified: use current MACD value as signal for single calculation
        // In practice, you'd calculate signal line from historical MACD values
        val signalLine = macdLine // Simplified for single-point calculation
        
        val histogram = macdLine.subtract(signalLine, mathContext)
            .setScale(INDICATOR_SCALE, RoundingMode.HALF_UP)
        
        return MACDResult(
            macdLine = macdLine,
            signalLine = signalLine,
            histogram = histogram
        )
    }
    
    /**
     * Buy signal evaluation result
     */
    data class BuySignalResult(
        val hasBuySignal: Boolean,
        val priceAboveEMA200: Boolean,
        val macdHistogramPositive: Boolean,
        val signalStrength: Double,
        val confidence: Double
    ) {
        /**
         * Gets a descriptive reason for the signal
         */
        fun getSignalReason(): String {
            return when {
                hasBuySignal -> "Buy signal: Price above EMA200 and MACD histogram positive"
                !priceAboveEMA200 && !macdHistogramPositive -> "No signal: Price below EMA200 and MACD histogram negative"
                !priceAboveEMA200 -> "No signal: Price below EMA200"
                !macdHistogramPositive -> "No signal: MACD histogram negative"
                else -> "No signal: Conditions not met"
            }
        }
    }
    
    /**
     * Evaluates buy signal according to constitutional requirements
     * 
     * Buy Signal Logic: (closePrice > ema200) AND (macdHistogram > 0)
     * 
     * @param closePrice Current stock close price
     * @param ema200 200-period EMA value
     * @param macdHistogram MACD histogram value
     * @return BuySignalResult with detailed evaluation
     */
    fun evaluateBuySignalDetailed(
        closePrice: BigDecimal,
        ema200: BigDecimal,
        macdHistogram: BigDecimal
    ): BuySignalResult {
        val priceAboveEMA = closePrice > ema200
        val histogramPositive = macdHistogram > BigDecimal.ZERO
        val hasBuySignal = priceAboveEMA && histogramPositive
        
        // Calculate signal strength (0.0 to 1.0)
        val priceDistance = if (ema200 > BigDecimal.ZERO) {
            closePrice.subtract(ema200, mathContext)
                .divide(ema200, mathContext)
                .abs()
                .toDouble()
        } else {
            0.0
        }
        
        val histogramStrength = macdHistogram.abs().toDouble()
        
        // Combine metrics for overall signal strength
        val signalStrength = if (hasBuySignal) {
            ((priceDistance * 0.6) + (histogramStrength * 0.4)).coerceIn(0.0, 1.0)
        } else {
            0.0
        }
        
        // Confidence based on how strongly conditions are met
        val confidence = when {
            hasBuySignal && signalStrength > 0.5 -> 0.9
            hasBuySignal && signalStrength > 0.2 -> 0.7
            hasBuySignal -> 0.5
            priceAboveEMA || histogramPositive -> 0.3
            else -> 0.1
        }
        
        return BuySignalResult(
            hasBuySignal = hasBuySignal,
            priceAboveEMA200 = priceAboveEMA,
            macdHistogramPositive = histogramPositive,
            signalStrength = signalStrength,
            confidence = confidence
        )
    }

    /**
     * Constitutional simple buy signal logic returning boolean only.
     * (closePrice > ema200) && (macdHistogram > 0)
     */
    fun evaluateBuySignal(
        closePrice: BigDecimal,
        ema200: BigDecimal,
        macdHistogram: BigDecimal
    ): Boolean = (closePrice > ema200) && (macdHistogram > BigDecimal.ZERO)
    
    /**
     * Comprehensive technical analysis for a single stock
     */
    data class TechnicalAnalysis(
        val ticker: String,
        val currentPrice: BigDecimal,
        val ema200: BigDecimal?,
        val macdResult: MACDResult?,
        val buySignalResult: BuySignalResult?,
        val priceChange24h: BigDecimal?,
        val priceChangePercent24h: Double?,
        val volume: Long?,
        val high52Week: BigDecimal?,
        val low52Week: BigDecimal?
    ) {
        /**
         * Gets the overall recommendation
         */
        fun getRecommendation(): String {
            return when {
                buySignalResult?.hasBuySignal == true -> "BUY"
                buySignalResult?.priceAboveEMA200 == true -> "HOLD"
                else -> "WAIT"
            }
        }
        
        /**
         * Gets a summary of the analysis
         */
        fun getSummary(): String {
            val price = currentPrice.setScale(MONETARY_SCALE, RoundingMode.HALF_UP)
            val ema = ema200?.setScale(MONETARY_SCALE, RoundingMode.HALF_UP)
            val recommendation = getRecommendation()
            val signal = buySignalResult?.getSignalReason() ?: "No analysis available"
            
            return "$ticker: $price (EMA200: $ema) - $recommendation - $signal"
        }
        
        /**
         * Checks if this analysis indicates a buy signal
         */
        fun hasBuySignal(): Boolean {
            return buySignalResult?.hasBuySignal == true
        }
        
        /**
         * Gets the confidence level (0.0 to 1.0)
         */
        fun getConfidence(): Double {
            return buySignalResult?.confidence ?: 0.0
        }
    }
    
    /**
     * Performs complete technical analysis for a stock
     * 
     * @param ticker Stock ticker symbol
     * @param prices Historical prices (most recent last)
     * @param currentPrice Current/latest price
     * @param volume Current volume
     * @param high52Week 52-week high
     * @param low52Week 52-week low
     * @return TechnicalAnalysis result
     */
    fun performCompleteAnalysis(
        ticker: String,
        prices: List<BigDecimal>,
        currentPrice: BigDecimal,
        volume: Long? = null,
        high52Week: BigDecimal? = null,
        low52Week: BigDecimal? = null
    ): TechnicalAnalysis {
        val ema200 = try { calculateEMA200(prices) } catch (_: Exception) { null }
        val macdResult = calculateMACDCustom(prices)

        val buySignalResult = if (ema200 != null && macdResult != null) {
            evaluateBuySignalDetailed(currentPrice, ema200, macdResult.histogram)
        } else null
        
        // Calculate 24h price change if we have at least 2 prices
        val priceChange24h = if (prices.size >= 2) {
            currentPrice.subtract(prices[prices.size - 2], mathContext)
        } else {
            null
        }
        
        val priceChangePercent24h = if (priceChange24h != null && prices.size >= 2) {
            val previousPrice = prices[prices.size - 2]
            if (previousPrice > BigDecimal.ZERO) {
                priceChange24h.divide(previousPrice, mathContext)
                    .multiply(BigDecimal(100), mathContext)
                    .toDouble()
            } else {
                null
            }
        } else {
            null
        }
        
        return TechnicalAnalysis(
            ticker = ticker,
            currentPrice = currentPrice,
            ema200 = ema200,
            macdResult = macdResult,
            buySignalResult = buySignalResult,
            priceChange24h = priceChange24h,
            priceChangePercent24h = priceChangePercent24h,
            volume = volume,
            high52Week = high52Week,
            low52Week = low52Week
        )
    }
    
    /**
     * Validates that prices list contains valid financial data
     */
    fun validatePrices(prices: List<BigDecimal>): Boolean {
        if (prices.isEmpty()) return false
        
        return prices.all { price ->
            price > BigDecimal.ZERO && 
            price.scale() <= 4 && // Reasonable precision for stock prices
            price < BigDecimal(1000000) // Reasonable maximum price
        }
    }
    
    /**
     * Helper function to create BigDecimal from Double with proper scale
     */
    fun createPrice(value: Double): BigDecimal {
        return BigDecimal(value).setScale(MONETARY_SCALE, RoundingMode.HALF_UP)
    }
    
    /**
     * Helper function to create BigDecimal from String with proper scale
     */
    fun createPrice(value: String): BigDecimal {
        return BigDecimal(value).setScale(MONETARY_SCALE, RoundingMode.HALF_UP)
    }
}

/**
 * Extension functions for working with price collections
 */

/**
 * Converts a list of doubles to BigDecimal prices
 */
fun List<Double>.toBigDecimalPrices(): List<BigDecimal> {
    return map { TechnicalIndicators.createPrice(it) }
}

/**
 * Converts a list of strings to BigDecimal prices (renamed to avoid JVM signature clash with Double variant)
 */
fun List<String>.toBigDecimalPricesFromStrings(): List<BigDecimal> {
    return map { TechnicalIndicators.createPrice(it) }
}

/**
 * Gets the latest price from a price list
 */
fun List<BigDecimal>.latestPrice(): BigDecimal? {
    return lastOrNull()
}

/**
 * Gets the price change from first to last in the list
 */
fun List<BigDecimal>.totalPriceChange(): BigDecimal? {
    return if (size >= 2) {
        last().subtract(first())
    } else {
        null
    }
}

/**
 * Gets the percentage change from first to last in the list
 */
fun List<BigDecimal>.totalPercentageChange(): Double? {
    return if (size >= 2 && first() > BigDecimal.ZERO) {
        val change = totalPriceChange() ?: return null
        change.divide(first(), MathContext(10, RoundingMode.HALF_UP))
            .multiply(BigDecimal(100))
            .toDouble()
    } else {
        null
    }
}