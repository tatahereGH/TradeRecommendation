package com.stockscanner.data.model

import java.time.LocalDateTime

/**
 * Domain model representing a stock scan result.
 * 
 * Contains the result of technical analysis performed on a single stock
 * including price data, technical indicators, and buy signal determination.
 * 
 * Constitutional Requirements:
 * - Simple data class without business logic
 * - Clear field naming for easy understanding
 * - Immutable design for thread safety
 */
data class ScanResult(
    val id: String,
    val ticker: String,
    val configurationId: String,
    val closePrice: Double,
    val ema200Value: Double,
    val macdLine: Double,
    val signalLine: Double,
    val macdHistogram: Double,
    val hasBuySignal: Boolean,
    val scanTimestamp: LocalDateTime,
    val dataSource: String
) {
    /**
     * Checks if the scan result indicates a strong buy signal
     */
    val isStrongBuySignal: Boolean
        get() = hasBuySignal && 
                (closePrice / ema200Value) > 1.05 && 
                macdHistogram > 0.5
    
    /**
     * Gets the percentage above EMA200
     */
    val percentAboveEma: Double
        get() = if (ema200Value > 0) {
            ((closePrice - ema200Value) / ema200Value) * 100
        } else {
            0.0
        }
    
    /**
     * Gets a human-readable summary of the analysis
     */
    val analysisSummary: String
        get() = buildString {
            append("$ticker: ")
            if (hasBuySignal) {
                append("✅ BUY SIGNAL")
            } else {
                append("❌ No Signal")
            }
            append(" | Price: $${"%.2f".format(closePrice)}")
            append(" | EMA200: $${"%.2f".format(ema200Value)}")
            append(" | MACD: ${"%.4f".format(macdHistogram)}")
        }
    
    /**
     * Gets detailed analysis for email reports
     */
    val detailedAnalysis: String
        get() = buildString {
            appendLine("Stock: $ticker")
            appendLine("Close Price: $${"%.2f".format(closePrice)}")
            appendLine("200-EMA: $${"%.2f".format(ema200Value)}")
            
            if (closePrice > ema200Value) {
                appendLine("✅ Price is ${"%.2f".format(percentAboveEma)}% above 200-EMA")
            } else {
                appendLine("❌ Price is ${"%.2f".format(-percentAboveEma)}% below 200-EMA")
            }
            
            appendLine("MACD Line: ${"%.4f".format(macdLine)}")
            appendLine("Signal Line: ${"%.4f".format(signalLine)}")
            appendLine("MACD Histogram: ${"%.4f".format(macdHistogram)}")
            
            if (macdHistogram > 0) {
                appendLine("✅ MACD Histogram is positive")
            } else {
                appendLine("❌ MACD Histogram is negative")
            }
            
            appendLine()
            if (hasBuySignal) {
                appendLine("🟢 BUY SIGNAL: Both conditions are met")
                if (isStrongBuySignal) {
                    appendLine("⭐ Strong signal detected")
                }
            } else {
                appendLine("🔴 NO BUY SIGNAL: One or more conditions not met")
            }
            
            appendLine("Data Source: $dataSource")
        }
}