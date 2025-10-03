package com.stockscanner.data.local.dao

import androidx.room.*
import com.stockscanner.data.local.entity.WatchlistItemEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for WatchlistItem entities.
 * 
 * Provides database operations for managing stock tickers in user watchlists
 * with proper ordering, validation, and configuration relationships.
 * 
 * Constitutional Requirements:
 * - Maintain ticker validation and formatting
 * - Support position-based ordering
 * - Ensure referential integrity with configurations
 */
@Dao
interface WatchlistItemDao {
    
    /**
     * Insert operations
     */
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(item: WatchlistItemEntity)
    
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAll(items: List<WatchlistItemEntity>)
    
    /**
     * Update operations
     */
    @Update
    suspend fun update(item: WatchlistItemEntity): Int
    
    /**
     * Delete operations
     */
    @Delete
    suspend fun delete(item: WatchlistItemEntity): Int
    
    @Query("DELETE FROM watchlist_items WHERE id = :itemId")
    suspend fun deleteById(itemId: Long): Int
    
    @Query("DELETE FROM watchlist_items WHERE configurationId = :configId")
    suspend fun deleteByConfigurationId(configId: Long): Int
    
    /**
     * Query operations used by repositories
     */
    @Query("SELECT * FROM watchlist_items WHERE id = :itemId")
    suspend fun getById(itemId: Long): WatchlistItemEntity?
    
    @Query("SELECT * FROM watchlist_items WHERE configurationId = :configId ORDER BY addedAt ASC")
    suspend fun getByConfigurationId(configId: Long): List<WatchlistItemEntity>
    
    @Query("SELECT * FROM watchlist_items WHERE configurationId = :configId ORDER BY addedAt ASC")
    fun getByConfigurationIdFlow(configId: Long): Flow<List<WatchlistItemEntity>>
    
    /**
     * Methods referenced by repositories
     */
    @Query("SELECT COUNT(*) FROM watchlist_items WHERE configurationId = :configId")
    suspend fun getWatchlistSize(configId: Long): Int
    
    @Query("SELECT * FROM watchlist_items WHERE configurationId = :configId AND ticker = :ticker LIMIT 1")
    suspend fun getByConfigIdAndTicker(configId: Long, ticker: String): WatchlistItemEntity?
    
    @Query("DELETE FROM watchlist_items WHERE configurationId = :configId AND ticker = :ticker")
    suspend fun deleteByConfigIdAndTicker(configId: Long, ticker: String): Int
    
    @Query("SELECT ticker FROM watchlist_items WHERE configurationId = :configId ORDER BY addedAt ASC")
    suspend fun getTickersByConfigId(configId: Long): List<String>
    
    @Query("SELECT * FROM watchlist_items WHERE configurationId = :configId ORDER BY addedAt ASC")
    fun getByConfigIdFlow(configId: Long): Flow<List<WatchlistItemEntity>>
    
    @Query("DELETE FROM watchlist_items WHERE configurationId = :configId")
    suspend fun deleteByConfigId(configId: Long): Int
    
    /**
     * Additional useful queries
     */
    @Query("SELECT ticker FROM watchlist_items WHERE configurationId = :configId")
    suspend fun getAllTickers(configId: Long): List<String>
    
    @Query("SELECT COUNT(*) FROM watchlist_items")
    suspend fun getTotalCount(): Int
}