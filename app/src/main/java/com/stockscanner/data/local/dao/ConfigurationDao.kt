package com.stockscanner.data.local.dao

import androidx.room.*
import com.stockscanner.data.local.entity.ConfigurationEntity
import kotlinx.coroutines.flow.Flow
import java.util.*

/**
 * Data Access Object for Configuration entities.
 * 
 * Provides database operations for user configurations including MACD parameters,
 * email settings, and scanner configuration management.
 * 
 * Constitutional Requirements:
 * - Validate configuration parameters
 * - Maintain referential integrity with users
 * - Support real-time configuration updates
 */
@Dao
interface ConfigurationDao {
    
    /**
     * Insert operations
     */
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(configuration: ConfigurationEntity): Long
    
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAll(configurations: List<ConfigurationEntity>): List<Long>
    
    /**
     * Update operations
     */
    @Update
    suspend fun update(configuration: ConfigurationEntity): Int
    
    @Update
    suspend fun updateAll(configurations: List<ConfigurationEntity>): Int
    
    /**
     * Upsert operation (insert or update)
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(configuration: ConfigurationEntity): Long
    
    /**
     * Delete operations
     */
    @Delete
    suspend fun delete(configuration: ConfigurationEntity): Int
    
    @Query("DELETE FROM configurations WHERE id = :configId")
    suspend fun deleteById(configId: Long): Int
    
    @Query("DELETE FROM configurations WHERE userId = :userId")
    suspend fun deleteByUserId(userId: String): Int
    
    @Query("DELETE FROM configurations")
    suspend fun deleteAll(): Int
    
    /**
     * Query operations
     */
    @Query("SELECT * FROM configurations WHERE id = :configId")
    suspend fun getById(configId: Long): ConfigurationEntity?
    
    @Query("SELECT * FROM configurations WHERE id = :configId")
    fun getByIdFlow(configId: Long): Flow<ConfigurationEntity?>
    
    @Query("SELECT * FROM configurations WHERE userId = :userId")
    suspend fun getByUserId(userId: String): ConfigurationEntity?
    
    @Query("SELECT * FROM configurations WHERE userId = :userId")
    fun getByUserIdFlow(userId: String): Flow<ConfigurationEntity?>
    
    @Query("SELECT * FROM configurations WHERE userId = :userId AND isActive = 1")
    suspend fun getActiveByUserId(userId: String): List<ConfigurationEntity>
    
    @Query("SELECT * FROM configurations WHERE userId = :userId AND isActive = 1")
    fun getActiveByUserIdFlow(userId: String): Flow<List<ConfigurationEntity>>
    
    @Query("SELECT * FROM configurations WHERE userId = :userId AND isDefault = 1 LIMIT 1")
    suspend fun getDefaultByUserId(userId: String): ConfigurationEntity?
    
    @Query("SELECT * FROM configurations WHERE userId = :userId AND isDefault = 1 LIMIT 1")
    fun getDefaultByUserIdFlow(userId: String): Flow<ConfigurationEntity?>
    
    @Query("SELECT * FROM configurations ORDER BY createdAt DESC")
    suspend fun getAll(): List<ConfigurationEntity>
    
    @Query("SELECT * FROM configurations ORDER BY createdAt DESC")
    fun getAllFlow(): Flow<List<ConfigurationEntity>>
    
    @Query("SELECT COUNT(*) FROM configurations")
    suspend fun getConfigurationCount(): Int
    
    @Query("SELECT COUNT(*) FROM configurations WHERE userId = :userId")
    suspend fun getConfigurationCountByUser(userId: String): Int
    
    @Query("SELECT COUNT(*) FROM configurations WHERE isActive = 1")
    suspend fun getActiveConfigurationCount(): Int
    
    /**
     * Configuration management
     */
    @Query("UPDATE configurations SET isDefault = 0 WHERE userId = :userId")
    suspend fun clearDefaultForUser(userId: String): Int
    
    @Query("UPDATE configurations SET isActive = :active WHERE id = :configId")
    suspend fun setActive(configId: Long, active: Boolean): Int
    
    @Query("UPDATE configurations SET lastUsedAt = :timestamp WHERE id = :configId")
    suspend fun updateLastUsed(configId: Long, timestamp: Date): Int
    
    /**
     * Email configuration updates
     */
    @Query("UPDATE configurations SET recipientEmail = :email WHERE id = :configId")
    suspend fun updateRecipientEmail(configId: Long, email: String): Int
    
    @Query("UPDATE configurations SET emailEnabled = :enabled WHERE id = :configId")
    suspend fun setEmailEnabled(configId: Long, enabled: Boolean): Int
    
    /**
     * MACD parameter updates
     */
    @Query("UPDATE configurations SET macdFastPeriod = :fastPeriod, macdSlowPeriod = :slowPeriod, macdSignalPeriod = :signalPeriod WHERE id = :configId")
    suspend fun updateMACDParameters(configId: Long, fastPeriod: Int, slowPeriod: Int, signalPeriod: Int): Int
    
    @Query("UPDATE configurations SET useCustomMACD = :useCustom WHERE id = :configId")
    suspend fun setUseCustomMACD(configId: Long, useCustom: Boolean): Int
    
    /**
     * Scanner configuration updates
     */
    @Query("UPDATE configurations SET maxWatchlistSize = :maxSize WHERE id = :configId")
    suspend fun updateMaxWatchlistSize(configId: Long, maxSize: Int): Int
    
    @Query("UPDATE configurations SET scanIntervalHours = :intervalHours WHERE id = :configId")
    suspend fun updateScanInterval(configId: Long, intervalHours: Int): Int
    
    /**
     * Search and filter operations
     */
    @Query("SELECT * FROM configurations WHERE recipientEmail LIKE '%' || :emailPattern || '%'")
    suspend fun findByEmailPattern(emailPattern: String): List<ConfigurationEntity>
    
    @Query("SELECT * FROM configurations WHERE createdAt >= :fromDate AND createdAt <= :toDate")
    suspend fun findByDateRange(fromDate: Date, toDate: Date): List<ConfigurationEntity>
    
    @Query("SELECT * FROM configurations WHERE lastUsedAt >= :sinceDate")
    suspend fun findRecentlyUsed(sinceDate: Date): List<ConfigurationEntity>
    
    @Query("SELECT * FROM configurations WHERE useCustomMACD = 1")
    suspend fun findWithCustomMACD(): List<ConfigurationEntity>
    
    @Query("SELECT * FROM configurations WHERE emailEnabled = 1")
    suspend fun findWithEmailEnabled(): List<ConfigurationEntity>
    
    /**
     * Validation queries
     */
    @Query("SELECT COUNT(*) FROM configurations WHERE userId = :userId AND recipientEmail = :email")
    suspend fun countByUserAndEmail(userId: Long, email: String): Int
    
    @Query("SELECT COUNT(*) FROM configurations WHERE userId = :userId AND isDefault = 1")
    suspend fun countDefaultByUser(userId: Long): Int
    
    @Query("SELECT * FROM configurations WHERE maxWatchlistSize < :minSize OR maxWatchlistSize > :maxSize")
    suspend fun findWithInvalidWatchlistSize(minSize: Int, maxSize: Int): List<ConfigurationEntity>
    
    @Query("SELECT * FROM configurations WHERE macdFastPeriod >= macdSlowPeriod")
    suspend fun findWithInvalidMACDPeriods(): List<ConfigurationEntity>
    
    /**
     * Statistics and analytics
     */
    @Query("SELECT AVG(maxWatchlistSize) FROM configurations WHERE isActive = 1")
    suspend fun getAverageWatchlistSize(): Double?
    
    @Query("SELECT AVG(scanIntervalHours) FROM configurations WHERE isActive = 1")
    suspend fun getAverageScanInterval(): Double?
    
    @Query("SELECT COUNT(*) * 100.0 / (SELECT COUNT(*) FROM configurations WHERE isActive = 1) FROM configurations WHERE emailEnabled = 1 AND isActive = 1")
    suspend fun getEmailEnabledPercentage(): Double?
    
    @Query("SELECT COUNT(*) * 100.0 / (SELECT COUNT(*) FROM configurations WHERE isActive = 1) FROM configurations WHERE useCustomMACD = 1 AND isActive = 1")
    suspend fun getCustomMACDUsagePercentage(): Double?
    
    /**
     * Maintenance operations
     */
    @Query("DELETE FROM configurations WHERE isActive = 0 AND lastUsedAt < :cutoffDate")
    suspend fun deleteUnusedConfigurations(cutoffDate: Date): Int
    
    @Query("UPDATE configurations SET isActive = 0 WHERE lastUsedAt < :cutoffDate")
    suspend fun deactivateOldConfigurations(cutoffDate: Date): Int
    
    /**
     * Transaction operations
     */
    @Transaction
    suspend fun createDefaultConfiguration(userId: String, email: String): ConfigurationEntity {
        // Clear any existing default
        clearDefaultForUser(userId)
        
        // Create new default configuration
        val config = ConfigurationEntity.createDefault(userId, email)
        val configId = insert(config)
        
        return getById(configId)!!
    }
    
    @Transaction
    suspend fun setAsDefault(configId: Long, userId: String): Boolean {
        val config = getById(configId) ?: return false
        
        if (config.userId != userId) return false
        
        // Clear existing default
        clearDefaultForUser(userId)
        
        // Set new default
        val updatedConfig = config.copy(
            isDefault = true,
            lastUsedAt = Date(),
            lastModified = Date()
        )
        
        update(updatedConfig)
        return true
    }
    
    @Transaction
    suspend fun cloneConfiguration(configId: Long, newUserId: String? = null): ConfigurationEntity? {
        val original = getById(configId) ?: return null
        
        val cloned = original.copy(
            id = null, // Will be auto-generated
            userId = newUserId ?: original.userId,
            isDefault = false,
            createdAt = Date(),
            lastModified = Date(),
            lastUsedAt = null
        )
        
        val newConfigId = insert(cloned)
        return getById(newConfigId)
    }
    
    @Transaction
    suspend fun updateConfigurationSafely(configuration: ConfigurationEntity): Boolean {
        return try {
            // Validate configuration before update
            if (!configuration.validate().isValid) {
                return false
            }
            
            val rowsUpdated = update(configuration.copy(lastModified = Date()))
            rowsUpdated > 0
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Additional methods referenced by repositories
     */
    @Query("SELECT * FROM configurations WHERE isActive = 1 AND isDefault = 1 LIMIT 1")
    suspend fun getActiveConfiguration(): ConfigurationEntity?
}