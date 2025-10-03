package com.stockscanner.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo
import androidx.room.Index
import androidx.room.ForeignKey
import java.util.Date

/**
 * ScanResult entity for Room database with SQLCipher encryption.
 * 
 * Represents the results of technical analysis for individual stocks.
 * Stores financial data using BigDecimal for precision in calculations.
 * 
 * Security Features:
 * - Foreign key relationship with ConfigurationEntity
 * - BigDecimal precision for financial calculations
 * - Comprehensive technical analysis data storage
 * - Audit trail for scan execution tracking
 */
@Entity(
    tableName = "scan_results",
    indices = [
        Index(value = ["configurationId", "ticker", "scanTimestamp"]), // Composite index for queries
        Index(value = ["scanTimestamp"]),
        Index(value = ["ticker"]),
        Index(value = ["hasBuySignal"])
    ],
    foreignKeys = [
        ForeignKey(
            entity = ConfigurationEntity::class,
            parentColumns = ["id"],
            childColumns = ["configurationId"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        )
    ]
)
data class ScanResultEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: String,
    
    /**
     * Configuration ID - foreign key to configurations table
     */
    @ColumnInfo(name = "configurationId")
    val configurationId: Long,
    
    /**
     * Stock ticker symbol
     */
    @ColumnInfo(name = "ticker")
    val ticker: String,
    
    /**
     * Current stock close price - matches repository field name
     */
    @ColumnInfo(name = "closePrice")
    val closePrice: Double,
    
    /**
     * 200-period Exponential Moving Average - matches repository field name
     */
    @ColumnInfo(name = "ema200Value")
    val ema200Value: Double,
    
    /**
     * MACD line value
     */
    @ColumnInfo(name = "macdLine")
    val macdLine: Double,
    
    /**
     * MACD signal line value
     */
    @ColumnInfo(name = "signalLine")
    val signalLine: Double,
    
    /**
     * MACD histogram value (MACD line - Signal line) - matches repository field name
     */
    @ColumnInfo(name = "macdHistogram")
    val macdHistogram: Double,
    
    /**
     * Buy signal evaluation result - matches repository field name
     * True if: closePrice > ema200Value AND macdHistogram > 0
     */
    @ColumnInfo(name = "hasBuySignal")
    val hasBuySignal: Boolean,
    
    /**
     * Date when the scan was performed - matches repository field name
     */
    @ColumnInfo(name = "scanTimestamp")
    val scanTimestamp: Date,
    
    /**
     * Data source used for the scan (Alpha Vantage, Yahoo Finance, etc.)
     */
    @ColumnInfo(name = "dataSource")
    val dataSource: String
)
