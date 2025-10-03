package com.stockscanner.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo
import androidx.room.Index
import androidx.room.ForeignKey
import java.util.*

/**
 * WatchlistItem entity for Room database with SQLCipher encryption.
 * 
 * Represents individual stock tickers in a user's watchlist.
 * Maintains ordering and provides metadata for each ticker.
 * 
 * Security Features:
 * - Foreign key relationship with ConfigurationEntity
 * - Ticker symbol validation and normalization
 * - Position-based ordering for consistent display
 * - Audit trail for watchlist modifications
 */
@Entity(
    tableName = "watchlist_items",
    indices = [
        Index(value = ["configurationId", "ticker"], unique = true), // No duplicate tickers per config
        Index(value = ["configurationId", "position"], unique = true), // No duplicate positions per config
        Index(value = ["ticker"]),
        Index(value = ["addedAt"]),
        Index(value = ["isActive"])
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
data class WatchlistItemEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long? = null,
    
    /**
     * Configuration ID - foreign key to configurations table
     */
    @ColumnInfo(name = "configurationId")
    val configurationId: Long,
    
    /**
     * Stock ticker symbol - normalized to uppercase
     * Examples: AAPL, GOOGL, MSFT, TSLA
     */
    @ColumnInfo(name = "ticker")
    val ticker: String,
    
    /**
     * Position in the watchlist (0-based ordering)
     * Used for maintaining consistent display order
     */
    @ColumnInfo(name = "position")
    val position: Int,
    
    /**
     * Optional display name for the ticker
     * If null, ticker symbol is used for display
     */
    @ColumnInfo(name = "displayName")
    val displayName: String? = null,
    
    /**
     * Optional notes about this stock
     */
    @ColumnInfo(name = "notes")
    val notes: String? = null,
    
    /**
     * When this item was added to the watchlist
     */
    @ColumnInfo(name = "createdAt")
    val createdAt: Date = Date(),
    
    /**
     * Last time this item was scanned
     */
    @ColumnInfo(name = "lastScannedAt")
    val lastScannedAt: Date? = null,
    
    /**
     * Reason why this item was added
     */
    @ColumnInfo(name = "addedReason")
    val addedReason: String? = null,
    
    /**
     * Whether this watchlist item is active
     * Inactive items are excluded from scans but preserved for history
     */
    @ColumnInfo(name = "isActive")
    val isActive: Boolean = true,
    
    /**
     * Whether to include this ticker in scans
     * Can be disabled temporarily without removing from watchlist
     */
    @ColumnInfo(name = "includeInScan")
    val includeInScan: Boolean = true,
    
    /**
     * Timestamp when ticker was added to watchlist
     */
    @ColumnInfo(name = "addedAt")
    val addedAt: Date = Date(),
    
    /**
     * Last modification timestamp
     */
    @ColumnInfo(name = "lastModified")
    val lastModified: Date = Date(),
    
    /**
     * Optional timestamp when ticker was deactivated
     */
    @ColumnInfo(name = "deactivatedAt")
    val deactivatedAt: Date? = null
) {
    /**
     * Gets the effective display name (displayName or ticker)
     */
    fun getEffectiveDisplayName(): String {
        return displayName?.takeIf { it.isNotBlank() } ?: ticker
    }
    
    /**
     * Validates the ticker symbol format
     */
    fun validateTicker(): TickerValidation {
        val errors = mutableListOf<String>()
        
        // Check ticker length (typically 1-5 characters)
        if (ticker.length !in 1..5) {
            errors.add("Ticker symbol must be 1-5 characters")
        }
        
        // Check ticker format (letters and dots only)
        if (!ticker.matches(Regex("^[A-Z]+(\\.[A-Z]+)*$"))) {
            errors.add("Ticker symbol must contain only uppercase letters and dots")
        }
        
        // Check for common invalid patterns
        if (ticker.startsWith(".") || ticker.endsWith(".")) {
            errors.add("Ticker symbol cannot start or end with a dot")
        }
        
        if (ticker.contains("..")) {
            errors.add("Ticker symbol cannot contain consecutive dots")
        }
        
        return TickerValidation(
            isValid = errors.isEmpty(),
            normalizedTicker = ticker.uppercase().trim(),
            errors = errors
        )
    }
    
    /**
     * Checks if the item should be included in the next scan
     */
    fun shouldIncludeInScan(): Boolean {
        return isActive && includeInScan
    }
    
    /**
     * Gets the age of this watchlist item in days
     */
    fun getAgeInDays(): Long {
        val ageMs = System.currentTimeMillis() - addedAt.time
        return ageMs / (24 * 60 * 60 * 1000L)
    }
    
    companion object {
        /**
         * Creates a new watchlist item with validation
         */
        fun create(
            configurationId: Long,
            ticker: String,
            position: Int,
            displayName: String? = null,
            notes: String? = null
        ): WatchlistItemEntity {
            val normalizedTicker = ticker.uppercase().trim()
            
            return WatchlistItemEntity(
                configurationId = configurationId,
                ticker = normalizedTicker,
                position = position,
                displayName = displayName?.takeIf { it.isNotBlank() },
                notes = notes?.takeIf { it.isNotBlank() },
                addedAt = Date(),
                lastModified = Date()
            )
        }
        
        /**
         * Creates multiple watchlist items from a list of tickers
         */
        fun createFromTickers(
            configurationId: Long,
            tickers: List<String>
        ): List<WatchlistItemEntity> {
            return tickers.mapIndexed { index, ticker ->
                create(configurationId, ticker, index)
            }
        }
        
        /**
         * Maximum number of characters in ticker symbol
         */
        const val MAX_TICKER_LENGTH = 5
        const val MIN_TICKER_LENGTH = 1
        
        /**
         * Maximum length for display name and notes
         */
        const val MAX_DISPLAY_NAME_LENGTH = 100
        const val MAX_NOTES_LENGTH = 500
    }
}

/**
 * Data class for ticker validation results
 */
data class TickerValidation(
    val isValid: Boolean,
    val normalizedTicker: String,
    val errors: List<String>
)

/**
 * Extension functions for working with watchlist collections
 */

/**
 * Sorts watchlist items by position
 */
fun List<WatchlistItemEntity>.sortedByPosition(): List<WatchlistItemEntity> {
    return sortedBy { it.position }
}

/**
 * Gets only active watchlist items
 */
fun List<WatchlistItemEntity>.activeOnly(): List<WatchlistItemEntity> {
    return filter { it.isActive }
}

/**
 * Gets only items that should be included in scans
 */
fun List<WatchlistItemEntity>.forScanning(): List<WatchlistItemEntity> {
    return filter { it.shouldIncludeInScan() }
}

/**
 * Gets just the ticker symbols as a list
 */
fun List<WatchlistItemEntity>.toTickerList(): List<String> {
    return map { it.ticker }
}

/**
 * Reorders watchlist items with new positions
 */
fun List<WatchlistItemEntity>.reorder(newOrder: List<String>): List<WatchlistItemEntity> {
    val tickerToItem = associateBy { it.ticker }
    return newOrder.mapIndexedNotNull { index, ticker ->
        tickerToItem[ticker]?.copy(
            position = index,
            lastModified = Date()
        )
    }
}