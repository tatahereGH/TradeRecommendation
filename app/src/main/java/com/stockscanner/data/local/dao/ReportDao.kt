package com.stockscanner.data.local.dao

import androidx.room.*
import com.stockscanner.data.local.entity.ReportEntity
import com.stockscanner.data.local.entity.ReportType
import com.stockscanner.data.local.entity.ReportStatus
import com.stockscanner.data.local.entity.DeliveryStatus
import kotlinx.coroutines.flow.Flow
import java.util.*

/**
 * Data Access Object for Report entities.
 * 
 * Provides database operations for email report tracking, delivery status,
 * and performance analytics with retry logic and audit trail support.
 * 
 * Constitutional Requirements:
 * - Track email delivery audit trail
 * - Support retry mechanism with exponential backoff
 * - Monitor report generation and delivery performance
 */
@Dao
interface ReportDao {
    
    /**
     * Insert operations
     */
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(report: ReportEntity): Long
    
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAll(reports: List<ReportEntity>): List<Long>
    
    /**
     * Update operations
     */
    @Update
    suspend fun update(report: ReportEntity): Int
    
    @Update
    suspend fun updateAll(reports: List<ReportEntity>): Int
    
    /**
     * Delete operations
     */
    @Delete
    suspend fun delete(report: ReportEntity): Int
    
    @Query("DELETE FROM reports WHERE id = :reportId")
    suspend fun deleteById(reportId: Long): Int
    
    @Query("DELETE FROM reports WHERE configurationId = :configId")
    suspend fun deleteByConfigurationId(configId: Long): Int
    
    @Query("DELETE FROM reports WHERE generatedAt < :cutoffDate")
    suspend fun deleteOlderThan(cutoffDate: Date): Int
    
    @Query("DELETE FROM reports")
    suspend fun deleteAll(): Int
    
    /**
     * Query operations
     */
    @Query("SELECT * FROM reports WHERE id = :reportId")
    suspend fun getById(reportId: Long): ReportEntity?
    
    @Query("SELECT * FROM reports WHERE id = :reportId")
    fun getByIdFlow(reportId: Long): Flow<ReportEntity?>
    
    @Query("SELECT * FROM reports WHERE configurationId = :configId ORDER BY generatedAt DESC")
    suspend fun getByConfigurationId(configId: Long): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE configurationId = :configId ORDER BY generatedAt DESC")
    fun getByConfigurationIdFlow(configId: Long): Flow<List<ReportEntity>>
    
    @Query("SELECT * FROM reports WHERE recipientEmail = :email ORDER BY generatedAt DESC")
    suspend fun getByRecipientEmail(email: String): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE recipientEmail = :email ORDER BY generatedAt DESC")
    fun getByRecipientEmailFlow(email: String): Flow<List<ReportEntity>>
    
    @Query("SELECT * FROM reports ORDER BY generatedAt DESC")
    suspend fun getAll(): List<ReportEntity>
    
    @Query("SELECT * FROM reports ORDER BY generatedAt DESC")
    fun getAllFlow(): Flow<List<ReportEntity>>
    
    /**
     * Status-based queries
     */
    @Query("SELECT * FROM reports WHERE generationStatus = :status ORDER BY generatedAt DESC")
    suspend fun getByGenerationStatus(status: String): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE deliveryStatus = :status ORDER BY generatedAt DESC")
    suspend fun getByDeliveryStatus(status: String): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE generationStatus = 'PENDING' OR generationStatus = 'GENERATING' ORDER BY generatedAt ASC")
    suspend fun getPendingGeneration(): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE deliveryStatus = 'PENDING' OR deliveryStatus = 'SENDING' ORDER BY generatedAt ASC")
    suspend fun getPendingDelivery(): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE deliveryStatus = 'DELIVERED' ORDER BY sentAt DESC")
    suspend fun getDeliveredReports(): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE deliveryStatus = 'FAILED' ORDER BY generatedAt DESC")
    suspend fun getFailedReports(): List<ReportEntity>
    
    /**
     * Retry logic queries
     */
    @Query("SELECT * FROM reports WHERE deliveryStatus IN ('PENDING', 'RETRYING') AND retryCount < maxRetries AND (nextRetryAt IS NULL OR nextRetryAt <= :currentTime) ORDER BY generatedAt ASC")
    suspend fun getReportsForRetry(currentTime: Date): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE retryCount >= maxRetries AND deliveryStatus != 'DELIVERED' ORDER BY generatedAt DESC")
    suspend fun getExceededMaxRetries(): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE deliveryStatus = 'RETRYING' ORDER BY nextRetryAt ASC")
    suspend fun getRetryingReports(): List<ReportEntity>
    
    /**
     * Report type queries
     */
    @Query("SELECT * FROM reports WHERE reportType = :type ORDER BY generatedAt DESC")
    suspend fun getByReportType(type: String): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE reportType = 'WEEKLY_SCAN' ORDER BY generatedAt DESC")
    suspend fun getWeeklyReports(): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE reportType = 'DAILY_SCAN' ORDER BY generatedAt DESC")
    suspend fun getDailyReports(): List<ReportEntity>
    
    /**
     * Date-based queries
     */
    @Query("SELECT * FROM reports WHERE generatedAt >= :fromDate AND generatedAt <= :toDate ORDER BY generatedAt DESC")
    suspend fun getByDateRange(fromDate: Date, toDate: Date): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE sentAt >= :fromDate AND sentAt <= :toDate ORDER BY sentAt DESC")
    suspend fun getBySentDateRange(fromDate: Date, toDate: Date): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE generatedAt >= :sinceDate ORDER BY generatedAt DESC")
    suspend fun getRecentReports(sinceDate: Date): List<ReportEntity>
    
    /**
     * Performance queries
     */
    @Query("SELECT * FROM reports WHERE buySignalsFound > 0 ORDER BY buySignalsFound DESC, generatedAt DESC")
    suspend fun getReportsWithBuySignals(): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE buySignalsFound = 0 ORDER BY generatedAt DESC")
    suspend fun getReportsWithoutBuySignals(): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE generationTimeMs IS NOT NULL ORDER BY generationTimeMs ASC")
    suspend fun getReportsByGenerationTime(): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE deliveryTimeMs IS NOT NULL ORDER BY deliveryTimeMs ASC")
    suspend fun getReportsByDeliveryTime(): List<ReportEntity>
    
    /**
     * Content-based queries
     */
    @Query("SELECT * FROM reports WHERE contentSizeBytes > :minSize ORDER BY contentSizeBytes DESC")
    suspend fun getLargeReports(minSize: Long): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE htmlContent IS NOT NULL ORDER BY generatedAt DESC")
    suspend fun getReportsWithHtmlContent(): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE errorMessage IS NOT NULL ORDER BY generatedAt DESC")
    suspend fun getReportsWithErrors(): List<ReportEntity>
    
    /**
     * Counting operations
     */
    @Query("SELECT COUNT(*) FROM reports")
    suspend fun getReportCount(): Int
    
    @Query("SELECT COUNT(*) FROM reports WHERE configurationId = :configId")
    suspend fun getReportCountByConfig(configId: Long): Int
    
    @Query("SELECT COUNT(*) FROM reports WHERE recipientEmail = :email")
    suspend fun getReportCountByEmail(email: String): Int
    
    @Query("SELECT COUNT(*) FROM reports WHERE deliveryStatus = 'DELIVERED'")
    suspend fun getDeliveredReportCount(): Int
    
    @Query("SELECT COUNT(*) FROM reports WHERE deliveryStatus = 'FAILED'")
    suspend fun getFailedReportCount(): Int
    
    @Query("SELECT COUNT(*) FROM reports WHERE buySignalsFound > 0")
    suspend fun getReportsWithSignalsCount(): Int
    
    @Query("SELECT COUNT(*) FROM reports WHERE generatedAt >= :sinceDate")
    suspend fun getRecentReportCount(sinceDate: Date): Int
    
    @Query("SELECT COUNT(DISTINCT recipientEmail) FROM reports")
    suspend fun getUniqueRecipientCount(): Int
    
    @Query("SELECT COUNT(DISTINCT configurationId) FROM reports")
    suspend fun getUniqueConfigurationCount(): Int
    
    /**
     * Statistics and analytics
     */
    @Query("SELECT AVG(totalScanned) FROM reports WHERE totalScanned > 0")
    suspend fun getAverageScannedCount(): Double?
    
    @Query("SELECT AVG(buySignalsFound) FROM reports")
    suspend fun getAverageBuySignalsFound(): Double?
    
    @Query("SELECT AVG(CAST(buySignalsFound AS REAL) / totalScanned * 100) FROM reports WHERE totalScanned > 0")
    suspend fun getAverageBuySignalRate(): Double?
    
    @Query("SELECT AVG(generationTimeMs) FROM reports WHERE generationTimeMs IS NOT NULL")
    suspend fun getAverageGenerationTime(): Double?
    
    @Query("SELECT AVG(deliveryTimeMs) FROM reports WHERE deliveryTimeMs IS NOT NULL")
    suspend fun getAverageDeliveryTime(): Double?
    
    @Query("SELECT AVG(contentSizeBytes) FROM reports WHERE contentSizeBytes IS NOT NULL")
    suspend fun getAverageContentSize(): Double?
    
    @Query("SELECT AVG(retryCount) FROM reports WHERE deliveryStatus = 'DELIVERED'")
    suspend fun getAverageRetryCount(): Double?
    
    @Query("SELECT COUNT(*) * 100.0 / (SELECT COUNT(*) FROM reports) FROM reports WHERE deliveryStatus = 'DELIVERED'")
    suspend fun getDeliverySuccessRate(): Double?
    
    /**
     * Top performers and analytics
     */
    @Query("SELECT recipientEmail, COUNT(*) as report_count FROM reports GROUP BY recipientEmail ORDER BY report_count DESC LIMIT :limit")
    suspend fun getTopRecipients(limit: Int): List<RecipientReportCount>
    
    @Query("SELECT configurationId, COUNT(*) as report_count FROM reports GROUP BY configurationId ORDER BY report_count DESC LIMIT :limit")
    suspend fun getTopConfigurations(limit: Int): List<ConfigReportCount>
    
    @Query("SELECT recipientEmail, AVG(CAST(buySignalsFound AS REAL) / totalScanned * 100) as avg_signal_rate FROM reports WHERE totalScanned > 0 GROUP BY recipientEmail ORDER BY avg_signal_rate DESC LIMIT :limit")
    suspend fun getBestPerformingRecipients(limit: Int): List<RecipientPerformance>
    
    /**
     * Update operations for specific fields
     */
    @Query("UPDATE reports SET generationStatus = :status, generationTimeMs = :timeMs WHERE id = :reportId")
    suspend fun updateGenerationStatus(reportId: Long, status: String, timeMs: Long?): Int
    
    @Query("UPDATE reports SET deliveryStatus = :status, deliveryTimeMs = :timeMs, sentAt = :sentAt WHERE id = :reportId")
    suspend fun updateDeliveryStatus(reportId: Long, status: String, timeMs: Long?, sentAt: Date?): Int
    
    @Query("UPDATE reports SET retryCount = :retryCount, nextRetryAt = :nextRetryAt WHERE id = :reportId")
    suspend fun updateRetryInfo(reportId: Long, retryCount: Int, nextRetryAt: Date?): Int
    
    @Query("UPDATE reports SET errorMessage = :errorMessage WHERE id = :reportId")
    suspend fun updateErrorMessage(reportId: Long, errorMessage: String?): Int
    
    @Query("UPDATE reports SET smtpResponse = :response WHERE id = :reportId")
    suspend fun updateSmtpResponse(reportId: Long, response: String?): Int
    
    @Query("UPDATE reports SET htmlContent = :htmlContent, textContent = :textContent, contentSizeBytes = :sizeBytes WHERE id = :reportId")
    suspend fun updateContent(reportId: Long, htmlContent: String?, textContent: String?, sizeBytes: Long?): Int
    
    /**
     * Maintenance operations
     */
    @Query("DELETE FROM reports WHERE deliveryStatus = 'DELIVERED' AND generatedAt < :cutoffDate")
    suspend fun deleteOldDeliveredReports(cutoffDate: Date): Int
    
    @Query("DELETE FROM reports WHERE deliveryStatus = 'FAILED' AND retryCount >= maxRetries AND generatedAt < :cutoffDate")
    suspend fun deleteOldFailedReports(cutoffDate: Date): Int
    
    @Query("UPDATE reports SET htmlContent = NULL, textContent = NULL WHERE generatedAt < :cutoffDate AND deliveryStatus = 'DELIVERED'")
    suspend fun clearOldReportContent(cutoffDate: Date): Int
    
    /**
     * Search operations
     */
    @Query("SELECT * FROM reports WHERE subject LIKE '%' || :searchTerm || '%' OR recipientEmail LIKE '%' || :searchTerm || '%' ORDER BY generatedAt DESC")
    suspend fun searchReports(searchTerm: String): List<ReportEntity>
    
    @Query("SELECT * FROM reports WHERE errorMessage LIKE '%' || :errorPattern || '%' ORDER BY generatedAt DESC")
    suspend fun searchByErrorMessage(errorPattern: String): List<ReportEntity>
    
    /**
     * Transaction operations
     */
    @Transaction
    suspend fun createAndStartReport(configId: Long, recipientEmail: String, totalScanned: Int, buySignalsFound: Int): ReportEntity {
        val report = ReportEntity.create(configId, recipientEmail, totalScanned, buySignalsFound)
        val reportId = insert(report)
        
        // Mark as generating
        updateGenerationStatus(reportId, ReportStatus.GENERATING.name, null)
        
        return getById(reportId)!!
    }
    
    @Transaction
    suspend fun completeReportGeneration(reportId: Long, htmlContent: String, textContent: String, generationTimeMs: Long): Boolean {
        return try {
            val contentSize = (htmlContent.length + textContent.length).toLong()
            
            updateContent(reportId, htmlContent, textContent, contentSize)
            updateGenerationStatus(reportId, ReportStatus.COMPLETED.name, generationTimeMs)
            
            true
        } catch (e: Exception) {
            updateGenerationStatus(reportId, ReportStatus.FAILED.name, generationTimeMs)
            updateErrorMessage(reportId, e.message)
            false
        }
    }
    
    @Transaction
    suspend fun completeReportDelivery(reportId: Long, deliveryTimeMs: Long, smtpResponse: String?): Boolean {
        return try {
            updateDeliveryStatus(reportId, DeliveryStatus.DELIVERED.name, deliveryTimeMs, Date())
            updateSmtpResponse(reportId, smtpResponse)
            true
        } catch (e: Exception) {
            false
        }
    }
    
    @Transaction
    suspend fun markReportForRetry(reportId: Long, errorMessage: String): Boolean {
        val report = getById(reportId) ?: return false
        
        val newRetryCount = report.retryCount + 1
        val nextRetryDelay = ReportEntity.getRetryDelayMs(newRetryCount)
        val nextRetryAt = Date(System.currentTimeMillis() + nextRetryDelay)
        
        return if (newRetryCount < report.maxRetries) {
            updateDeliveryStatus(reportId, DeliveryStatus.RETRYING.name, null, null)
            updateRetryInfo(reportId, newRetryCount, nextRetryAt)
            updateErrorMessage(reportId, errorMessage)
            true
        } else {
            updateDeliveryStatus(reportId, DeliveryStatus.FAILED.name, null, null)
            updateErrorMessage(reportId, "Max retries exceeded: $errorMessage")
            false
        }
    }
    
    @Transaction
    suspend fun performMaintenanceCleanup(retentionDays: Int): Int {
        val cutoffDate = Date(System.currentTimeMillis() - (retentionDays * 24L * 60 * 60 * 1000))
        
        // Clear old report content to save space
        clearOldReportContent(cutoffDate)
        
        // Delete old delivered reports
        val deletedDelivered = deleteOldDeliveredReports(cutoffDate)
        
        // Delete old failed reports
        val deletedFailed = deleteOldFailedReports(cutoffDate)
        
        return deletedDelivered + deletedFailed
    }
    
    /**
     * Data classes for aggregated results
     */
    data class RecipientReportCount(
        val recipientEmail: String,
        val report_count: Int
    )
    
    data class ConfigReportCount(
        val configurationId: Long,
        val report_count: Int
    )
    
    data class RecipientPerformance(
        val recipientEmail: String,
        val avg_signal_rate: Double
    )
}