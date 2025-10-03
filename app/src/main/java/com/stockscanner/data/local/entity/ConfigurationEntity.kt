package com.stockscanner.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo
import androidx.room.Index
import androidx.room.ForeignKey
import java.util.*

/**
 * Configuration entity for Room database with SQLCipher encryption.
 * 
 * Represents user configuration settings for stock scanning.
 * Includes email settings, scan frequency, and user preferences.
 * 
 * Security Features:
 * - Foreign key relationship with UserEntity
 * - Encrypted email credentials (handled by SQLCipher)
 * - Input validation constraints
 * - Audit trail with creation and modification timestamps
 */
@Entity(
    tableName = "configurations",
    indices = [
        Index(value = ["userId"], unique = true), // One config per user
        Index(value = ["createdAt"]),
        Index(value = ["lastModified"])
    ],
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["userId"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        )
    ]
)
data class ConfigurationEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long? = null,
    
    /**
     * User identifier - foreign key to users table
     */
    @ColumnInfo(name = "userId")
    val userId: String,
    
    /**
     * Email address for report delivery - encrypted by SQLCipher
     * Should match UserEntity.email but stored separately for configuration
     */
    @ColumnInfo(name = "email")
    val email: String,
    
    /**
     * Whether email delivery is enabled for scan reports
     */
    @ColumnInfo(name = "emailEnabled")
    val emailEnabled: Boolean = true,
    
    /**
     * Scan frequency in hours (1-168 hours = 1 hour to 1 week)
     */
    @ColumnInfo(name = "scanFrequencyHours")
    val scanFrequencyHours: Int = 24,
    
    /**
     * Whether to include stocks with no buy signals in reports
     */
    @ColumnInfo(name = "includeNoSignals")
    val includeNoSignals: Boolean = true,
    
    /**
     * Maximum number of stocks to include in watchlist (1-100)
     */
    @ColumnInfo(name = "maxWatchlistSize")
    val maxWatchlistSize: Int = 50,
    
    /**
     * Whether to use custom MACD parameters
     */
    @ColumnInfo(name = "useCustomMACDParams")
    val useCustomMACDParams: Boolean = false,
    
    /**
     * Custom MACD fast period (default: 100)
     */
    @ColumnInfo(name = "macdFastPeriod")
    val macdFastPeriod: Int = 100,
    
    /**
     * Custom MACD slow period (default: 200)
     */
    @ColumnInfo(name = "macdSlowPeriod")
    val macdSlowPeriod: Int = 200,
    
    /**
     * Custom MACD signal period (default: 50)
     */
    @ColumnInfo(name = "macdSignalPeriod")
    val macdSignalPeriod: Int = 50,
    
    /**
     * Whether to use custom MACD settings
     */
    @ColumnInfo(name = "useCustomMACD")
    val useCustomMACD: Boolean = false,
    
    /**
     * Whether this is the default configuration for the user
     */
    @ColumnInfo(name = "isDefault")
    val isDefault: Boolean = false,
    
    /**
     * Last time this configuration was used
     */
    @ColumnInfo(name = "lastUsedAt")
    val lastUsedAt: Date? = null,
    
    /**
     * Recipient email address for reports
     */
    @ColumnInfo(name = "recipientEmail")
    val recipientEmail: String? = null,
    
    /**
     * Scan interval in hours
     */
    @ColumnInfo(name = "scanIntervalHours")
    val scanIntervalHours: Int = 24,
    
    /**
     * Whether push notifications are enabled
     */
    @ColumnInfo(name = "pushNotificationsEnabled")
    val pushNotificationsEnabled: Boolean = true,
    
    /**
     * Configuration creation timestamp
     */
    @ColumnInfo(name = "createdAt")
    val createdAt: Date = Date(),
    
    /**
     * Last configuration modification timestamp
     */
    @ColumnInfo(name = "lastModified")
    val lastModified: Date = Date(),
    
    /**
     * Whether configuration is active
     */
    @ColumnInfo(name = "isActive")
    val isActive: Boolean = true
) {
    /**
     * Validates the configuration settings
     */
    fun validate(): ConfigurationValidation {
        val errors = mutableListOf<String>()
        
        // Validate email format
        if (!isValidEmail(email)) {
            errors.add("Invalid email format")
        }
        
        // Validate scan frequency
        if (scanFrequencyHours !in 1..168) {
            errors.add("Scan frequency must be between 1 and 168 hours")
        }
        
        // Validate watchlist size
        if (maxWatchlistSize !in 1..100) {
            errors.add("Max watchlist size must be between 1 and 100")
        }
        
        // Validate MACD parameters if custom
        if (useCustomMACDParams) {
            if (macdFastPeriod <= 0 || macdFastPeriod > 200) {
                errors.add("MACD fast period must be between 1 and 200")
            }
            if (macdSlowPeriod <= 0 || macdSlowPeriod > 300) {
                errors.add("MACD slow period must be between 1 and 300")
            }
            if (macdSignalPeriod <= 0 || macdSignalPeriod > 100) {
                errors.add("MACD signal period must be between 1 and 100")
            }
            if (macdFastPeriod >= macdSlowPeriod) {
                errors.add("MACD fast period must be less than slow period")
            }
        }
        
        return ConfigurationValidation(
            isValid = errors.isEmpty(),
            errors = errors
        )
    }
    
    /**
     * Gets the effective MACD parameters (default or custom)
     */
    fun getEffectiveMACDParams(): MACDParameters {
        return if (useCustomMACDParams) {
            MACDParameters(macdFastPeriod, macdSlowPeriod, macdSignalPeriod)
        } else {
            MACDParameters.DEFAULT
        }
    }
    
    /**
     * Checks if configuration needs to be refreshed based on modification time
     */
    fun needsRefresh(maxAgeMs: Long = 24 * 60 * 60 * 1000L): Boolean {
        return System.currentTimeMillis() - lastModified.time > maxAgeMs
    }
    
    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
    
    companion object {
        /**
         * Creates a default configuration for a user
         */
        fun createDefault(userId: String, email: String): ConfigurationEntity {
            return ConfigurationEntity(
                userId = userId,
                email = email,
                createdAt = Date(),
                lastModified = Date()
            )
        }
        
        /**
         * Configuration constraints
         */
        const val MIN_SCAN_FREQUENCY_HOURS = 1
        const val MAX_SCAN_FREQUENCY_HOURS = 168 // 1 week
        const val MIN_WATCHLIST_SIZE = 1
        const val MAX_WATCHLIST_SIZE = 100
        const val DEFAULT_SCAN_FREQUENCY_HOURS = 24
        const val DEFAULT_MAX_WATCHLIST_SIZE = 50
    }
}

/**
 * Data class for configuration validation results
 */
data class ConfigurationValidation(
    val isValid: Boolean,
    val errors: List<String>
)

/**
 * Data class for MACD parameters
 */
data class MACDParameters(
    val fastPeriod: Int,
    val slowPeriod: Int,
    val signalPeriod: Int
) {
    companion object {
        /**
         * Default MACD parameters as specified in requirements
         */
        val DEFAULT = MACDParameters(
            fastPeriod = 100,
            slowPeriod = 200,
            signalPeriod = 50
        )
    }
}