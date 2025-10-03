package com.stockscanner.data.local.dao

import androidx.room.*
import com.stockscanner.data.local.entity.ScanResultEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for ScanResult entities.
 * 
 * Provides essential database operations for technical analysis results.
 * Simplified to include only methods actually used by repositories.
 * 
 * Constitutional Requirements:
 * - Support efficient querying for buy signal detection
 * - Enable real-time updates via Flow
 * - Clean and simple database operations
 */
@Dao
interface ScanResultDao {
    
    /**
     * Insert operations
     */
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(result: ScanResultEntity)
    
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAll(results: List<ScanResultEntity>)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(result: ScanResultEntity)
    
    /**
     * Update operations
     */
    @Update
    suspend fun update(result: ScanResultEntity): Int
    
    /**
     * Delete operations
     */
    @Delete
    suspend fun delete(result: ScanResultEntity): Int
    
    @Query("DELETE FROM scan_results WHERE id = :resultId")
    suspend fun deleteById(resultId: String): Int
    
    @Query("DELETE FROM scan_results WHERE configurationId = :configId")
    suspend fun deleteByConfigurationId(configId: Long): Int
    
    /**
     * Query operations used by repositories
     */
    @Query("SELECT * FROM scan_results WHERE id = :resultId")
    suspend fun getById(resultId: String): ScanResultEntity?
    
    @Query("SELECT * FROM scan_results WHERE configurationId = :configId ORDER BY scanTimestamp DESC")
    suspend fun getLatestResultsByConfigId(configId: Long): List<ScanResultEntity>
    
    @Query("SELECT * FROM scan_results WHERE configurationId = :configId ORDER BY scanTimestamp DESC")
    fun getResultsByConfigIdFlow(configId: Long): Flow<List<ScanResultEntity>>
    
    @Query("SELECT * FROM scan_results WHERE configurationId = :configId AND hasBuySignal = 1 ORDER BY scanTimestamp DESC")
    suspend fun getBuySignalsByConfigId(configId: Long): List<ScanResultEntity>
    
    @Query("SELECT * FROM scan_results WHERE configurationId = :configId AND ticker = :ticker ORDER BY scanTimestamp DESC LIMIT 1")
    suspend fun getByConfigIdAndTicker(configId: Long, ticker: String): ScanResultEntity?
    
    /**
     * Additional useful queries
     */
    @Query("SELECT * FROM scan_results WHERE hasBuySignal = 1 ORDER BY scanTimestamp DESC")
    suspend fun getAllBuySignals(): List<ScanResultEntity>
    
    @Query("SELECT COUNT(*) FROM scan_results WHERE configurationId = :configId")
    suspend fun getResultCountByConfig(configId: Long): Int
    
    @Query("SELECT COUNT(*) FROM scan_results WHERE configurationId = :configId AND hasBuySignal = 1")
    suspend fun getBuySignalCountByConfig(configId: Long): Int
}