package com.stockscanner.data.repository

import android.content.Context
import com.stockscanner.data.local.SecureStorageManager
import androidx.room.withTransaction
import com.stockscanner.data.local.database.StockScannerDatabase
import com.stockscanner.data.local.entity.ConfigurationEntity
import com.stockscanner.data.local.entity.WatchlistItemEntity
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.util.Date
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository for user configuration and watchlist management.
 * 
 * Provides configuration persistence using Room database with SQLCipher encryption
 * and encrypted SharedPreferences for sensitive data like email addresses.
 * Manages watchlist items, MACD parameters, and email configuration.
 * 
 * Constitutional Requirements:
 * - Encrypt all personal data (email addresses, watchlists)
 * - Simple configuration management without over-engineering
 * - Asynchronous operations with proper error handling
 * - Input sanitization for all user inputs
 */
@Singleton
class ConfigurationRepository @Inject constructor(
    @ApplicationContext private val context: Context,
    private val database: StockScannerDatabase,
    private val secureStorageManager: SecureStorageManager
) {
    
    private val configurationDao = database.configurationDao()
    private val watchlistDao = database.watchlistItemDao()
    
    companion object {
        // Configuration keys for encrypted storage
        private const val KEY_EMAIL_ADDRESS = "email_address"
        private const val KEY_EMAIL_SMTP_SERVER = "email_smtp_server"
        private const val KEY_EMAIL_SMTP_PORT = "email_smtp_port"
        private const val KEY_EMAIL_USERNAME = "email_username"
        private const val KEY_EMAIL_PASSWORD = "email_password"
        
        // Default MACD parameters as per constitutional requirements
        private const val DEFAULT_FAST_EMA_PERIOD = 100
        private const val DEFAULT_SLOW_EMA_PERIOD = 200
        private const val DEFAULT_SIGNAL_EMA_PERIOD = 50
        
        // Validation constants
        private const val MAX_WATCHLIST_SIZE = 100
        private const val MIN_EMA_PERIOD = 5
        private const val MAX_EMA_PERIOD = 500
    }

    /**
     * Retrieves configuration by its primary key ID.
     * Separate from getConfiguration(userId) to allow worker access by ID.
     */
    suspend fun getConfigurationById(configId: Long): ConfigurationEntity? = withContext(Dispatchers.IO) {
        try {
            configurationDao.getById(configId)
        } catch (e: Exception) {
            null
        }
    }
    
    /**
     * Creates a new configuration for the user
     */
    suspend fun createConfiguration(userId: String): Long = withContext(Dispatchers.IO) {
        val configuration = ConfigurationEntity(
            userId = userId,
            email = "", // Must be set later
            macdFastPeriod = DEFAULT_FAST_EMA_PERIOD,
            macdSlowPeriod = DEFAULT_SLOW_EMA_PERIOD,
            macdSignalPeriod = DEFAULT_SIGNAL_EMA_PERIOD,
            createdAt = Date(),
            lastModified = Date()
        )
        
        val configId = configurationDao.insert(configuration)
        configId
    }
    
    /**
     * Gets configuration for user, creates default if none exists
     */
    suspend fun getConfiguration(userId: String): ConfigurationEntity? = withContext(Dispatchers.IO) {
        configurationDao.getByUserId(userId) ?: run {
            // Create default configuration if none exists
            val configId = createConfiguration(userId)
            configurationDao.getById(configId)
        }
    }
    
    /**
     * Updates configuration settings
     */
    suspend fun updateConfiguration(configuration: ConfigurationEntity): Boolean = withContext(Dispatchers.IO) {
        try {
            // Validate MACD parameters
            if (!isValidMacdParameters(configuration.macdFastPeriod, configuration.macdSlowPeriod, configuration.macdSignalPeriod)) {
                return@withContext false
            }
            
            val updatedConfig = configuration.copy(lastModified = Date())
            configurationDao.update(updatedConfig) > 0
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Updates MACD parameters
     */
    suspend fun updateMacdParameters(
        configId: Long,
        macdFastPeriod: Int,
        macdSlowPeriod: Int,
        macdSignalPeriod: Int
    ): Boolean = withContext(Dispatchers.IO) {
        try {
            // Validate parameters
            if (!isValidMacdParameters(macdFastPeriod, macdSlowPeriod, macdSignalPeriod)) {
                return@withContext false
            }
            
            val config = configurationDao.getById(configId) ?: return@withContext false
            val updatedConfig = config.copy(
                macdFastPeriod = macdFastPeriod,
                macdSlowPeriod = macdSlowPeriod,
                macdSignalPeriod = macdSignalPeriod,
                lastModified = Date()
            )
            
            configurationDao.update(updatedConfig) > 0
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Adds ticker to watchlist
     */
    suspend fun addTicker(configId: Long, ticker: String): Boolean = withContext(Dispatchers.IO) {
        try {
            // Sanitize and validate ticker input
            val sanitizedTicker = sanitizeTicker(ticker)
            if (!isValidTicker(sanitizedTicker)) {
                return@withContext false
            }
            
            // Check watchlist size limit
            val currentWatchlistSize = watchlistDao.getWatchlistSize(configId)
            if (currentWatchlistSize >= MAX_WATCHLIST_SIZE) {
                return@withContext false
            }
            
            // Check if ticker already exists
            val existingItem = watchlistDao.getByConfigIdAndTicker(configId, sanitizedTicker)
            if (existingItem != null) {
                return@withContext false
            }
            
            // Get next position in watchlist
            val nextPosition = watchlistDao.getWatchlistSize(configId)
            
            val watchlistItem = WatchlistItemEntity(
                configurationId = configId,
                ticker = sanitizedTicker,
                position = nextPosition,
                addedAt = Date()
            )
            
            watchlistDao.insert(watchlistItem)
            true
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Removes ticker from watchlist
     */
    suspend fun removeTickerFromWatchlist(configId: Long, ticker: String): Boolean = withContext(Dispatchers.IO) {
        try {
            val sanitizedTicker = sanitizeTicker(ticker)
            watchlistDao.deleteByConfigIdAndTicker(configId, sanitizedTicker) > 0
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Gets all tickers in watchlist
     */
    suspend fun getWatchlistTickers(configId: Long): List<String> = withContext(Dispatchers.IO) {
        try {
            watchlistDao.getTickersByConfigId(configId)
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    /**
     * Gets watchlist items as Flow for reactive updates
     */
    fun getWatchlistFlow(configId: Long): Flow<List<WatchlistItemEntity>> {
        return watchlistDao.getByConfigIdFlow(configId)
    }
    
    /**
     * Bulk updates watchlist - replaces all tickers
     */
    suspend fun updateWatchlist(configId: Long, tickers: List<String>): Boolean = withContext(Dispatchers.IO) {
        try {
            // Validate all tickers first
            val sanitizedTickers = tickers.map { sanitizeTicker(it) }
            val validTickers = sanitizedTickers.filter { isValidTicker(it) }
            
            if (validTickers.size > MAX_WATCHLIST_SIZE) {
                return@withContext false
            }
            
            // Use suspend Room transaction so we can safely call suspend DAO methods
            database.withTransaction {
                // Remove existing items for this configuration
                watchlistDao.deleteByConfigId(configId)
                // Insert new validated items preserving order
                validTickers.forEachIndexed { index, ticker ->
                    watchlistDao.insert(
                        WatchlistItemEntity(
                            configurationId = configId,
                            ticker = ticker,
                            position = index,
                            addedAt = Date()
                        )
                    )
                }
            }
            
            true
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Sets email configuration (encrypted storage)
     */
    suspend fun setEmailConfiguration(
        configId: Long,
        emailAddress: String,
        smtpServer: String = "smtp.gmail.com",
        smtpPort: Int = 587,
        username: String? = null,
        password: String? = null
    ): Boolean = withContext(Dispatchers.IO) {
        try {
            // Validate email address
            if (!isValidEmail(emailAddress)) {
                return@withContext false
            }
            
            // Store in encrypted preferences with config-specific keys
            val keyPrefix = "config_${configId}_"
            
            secureStorageManager.storeEncryptedData("${keyPrefix}$KEY_EMAIL_ADDRESS", emailAddress)
            secureStorageManager.storeEncryptedData("${keyPrefix}$KEY_EMAIL_SMTP_SERVER", smtpServer)
            secureStorageManager.storeEncryptedData("${keyPrefix}$KEY_EMAIL_SMTP_PORT", smtpPort.toString())
            
            username?.let { 
                secureStorageManager.storeEncryptedData("${keyPrefix}$KEY_EMAIL_USERNAME", it)
            }
            password?.let {
                secureStorageManager.storeEncryptedData("${keyPrefix}$KEY_EMAIL_PASSWORD", it)
            }
            
            true
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Gets email configuration
     */
    suspend fun getEmailConfiguration(configId: Long): EmailConfiguration? = withContext(Dispatchers.IO) {
        try {
            val keyPrefix = "config_${configId}_"
            
            val emailAddress = secureStorageManager.getEncryptedData("${keyPrefix}$KEY_EMAIL_ADDRESS")
                ?: return@withContext null
            
            EmailConfiguration(
                emailAddress = emailAddress,
                smtpServer = secureStorageManager.getEncryptedData("${keyPrefix}$KEY_EMAIL_SMTP_SERVER") ?: "smtp.gmail.com",
                smtpPort = secureStorageManager.getEncryptedData("${keyPrefix}$KEY_EMAIL_SMTP_PORT")?.toIntOrNull() ?: 587,
                username = secureStorageManager.getEncryptedData("${keyPrefix}$KEY_EMAIL_USERNAME"),
                password = secureStorageManager.getEncryptedData("${keyPrefix}$KEY_EMAIL_PASSWORD")
            )
        } catch (e: Exception) {
            null
        }
    }
    
    /**
     * Removes email configuration
     */
    suspend fun removeEmailConfiguration(configId: Long): Boolean = withContext(Dispatchers.IO) {
        try {
            val keyPrefix = "config_${configId}_"
            
            secureStorageManager.removeEncryptedData("${keyPrefix}$KEY_EMAIL_ADDRESS")
            secureStorageManager.removeEncryptedData("${keyPrefix}$KEY_EMAIL_SMTP_SERVER")
            secureStorageManager.removeEncryptedData("${keyPrefix}$KEY_EMAIL_SMTP_PORT")
            secureStorageManager.removeEncryptedData("${keyPrefix}$KEY_EMAIL_USERNAME")
            secureStorageManager.removeEncryptedData("${keyPrefix}$KEY_EMAIL_PASSWORD")
            
            true
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Deletes configuration and all associated data
     */
    suspend fun deleteConfiguration(configId: Long): Boolean = withContext(Dispatchers.IO) {
        try {
            database.withTransaction {
                // Delete watchlist items first to maintain referential integrity
                watchlistDao.deleteByConfigId(configId)
                // Delete configuration row
                configurationDao.deleteById(configId)
            }
            
            // Remove encrypted email configuration
            removeEmailConfiguration(configId)
            
            true
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Validates configuration completeness
     */
    suspend fun isConfigurationValid(configId: Long): Boolean = withContext(Dispatchers.IO) {
        try {
            val config = configurationDao.getById(configId) ?: return@withContext false
            val watchlistSize = watchlistDao.getWatchlistSize(configId)
            val emailConfig = getEmailConfiguration(configId)
            
            // Configuration is valid if:
            // 1. Has valid MACD parameters
            // 2. Has at least one ticker in watchlist
            // 3. Has email configuration
            isValidMacdParameters(config.macdFastPeriod, config.macdSlowPeriod, config.macdSignalPeriod) &&
                    watchlistSize > 0 &&
                    emailConfig != null
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Input validation and sanitization methods
     */
    private fun sanitizeTicker(ticker: String): String {
        return ticker.trim().uppercase().replace(Regex("[^A-Z0-9.-]"), "")
    }
    
    private fun isValidTicker(ticker: String): Boolean {
        return ticker.isNotBlank() && 
                ticker.length in 1..10 && 
                ticker.matches(Regex("^[A-Z0-9.-]+$"))
    }
    
    private fun isValidEmail(email: String): Boolean {
        val emailPattern = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        return email.isNotBlank() && 
                email.length <= 254 && 
                emailPattern.matches(email)
    }
    
    private fun isValidMacdParameters(fastEma: Int, slowEma: Int, signalEma: Int): Boolean {
        return fastEma in MIN_EMA_PERIOD..MAX_EMA_PERIOD &&
                slowEma in MIN_EMA_PERIOD..MAX_EMA_PERIOD &&
                signalEma in MIN_EMA_PERIOD..MAX_EMA_PERIOD &&
                fastEma < slowEma // Fast EMA must be less than Slow EMA
    }
    
    /**
     * Data class for email configuration
     */
    data class EmailConfiguration(
        val emailAddress: String,
        val smtpServer: String,
        val smtpPort: Int,
        val username: String?,
        val password: String?
    )
}