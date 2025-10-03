package com.stockscanner.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo
import androidx.room.Index
import androidx.room.ForeignKey
import java.util.*

/**
 * Report entity for Room database with SQLCipher encryption.
 * 
 * Represents email reports generated and sent to users.
 * Tracks report generation, delivery status, and content metadata.
 * 
 * Security Features:
 * - Foreign key relationship with ConfigurationEntity
 * - Email delivery audit trail
 * - Report content and status tracking
 * - Performance monitoring for report generation
 */
@Entity(
    tableName = "reports",
    indices = [
        Index(value = ["configurationId"]),
        Index(value = ["generatedAt"]),
        Index(value = ["deliveryStatus"]),
        Index(value = ["reportType"]),
        Index(value = ["sentAt"])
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
data class ReportEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long? = null,
    
    /**
     * Configuration ID - foreign key to configurations table
     */
    @ColumnInfo(name = "configurationId")
    val configurationId: Long,
    
    /**
     * Type of report generated
     */
    @ColumnInfo(name = "reportType")
    val reportType: String = ReportType.WEEKLY_SCAN.name,
    
    /**
     * Email subject line used for the report
     */
    @ColumnInfo(name = "subject")
    val subject: String,
    
    /**
     * Recipient email address (encrypted by SQLCipher)
     */
    @ColumnInfo(name = "recipientEmail")
    val recipientEmail: String,
    
    /**
     * Total number of stocks scanned
     */
    @ColumnInfo(name = "totalScanned")
    val totalScanned: Int,
    
    /**
     * Number of stocks with buy signals
     */
    @ColumnInfo(name = "buySignalsFound")
    val buySignalsFound: Int,
    
    /**
     * Report generation status
     */
    @ColumnInfo(name = "generationStatus")
    val generationStatus: String = ReportStatus.PENDING.name,
    
    /**
     * Email delivery status
     */
    @ColumnInfo(name = "deliveryStatus")
    val deliveryStatus: String = DeliveryStatus.PENDING.name,
    
    /**
     * HTML content of the report (may be large)
     */
    @ColumnInfo(name = "htmlContent")
    val htmlContent: String? = null,
    
    /**
     * Plain text version of the report
     */
    @ColumnInfo(name = "textContent")
    val textContent: String? = null,
    
    /**
     * Size of the report content in bytes
     */
    @ColumnInfo(name = "contentSizeBytes")
    val contentSizeBytes: Long? = null,
    
    /**
     * Time taken to generate the report in milliseconds
     */
    @ColumnInfo(name = "generationTimeMs")
    val generationTimeMs: Long? = null,
    
    /**
     * Time taken to send the email in milliseconds
     */
    @ColumnInfo(name = "deliveryTimeMs")
    val deliveryTimeMs: Long? = null,
    
    /**
     * Timestamp when report generation started
     */
    @ColumnInfo(name = "generatedAt")
    val generatedAt: Date = Date(),
    
    /**
     * Timestamp when email was successfully sent
     */
    @ColumnInfo(name = "sentAt")
    val sentAt: Date? = null,
    
    /**
     * Error message if generation or delivery failed
     */
    @ColumnInfo(name = "errorMessage")
    val errorMessage: String? = null,
    
    /**
     * Number of retry attempts for delivery
     */
    @ColumnInfo(name = "retryCount")
    val retryCount: Int = 0,
    
    /**
     * Maximum number of retry attempts allowed
     */
    @ColumnInfo(name = "maxRetries")
    val maxRetries: Int = 3,
    
    /**
     * Timestamp when next retry should be attempted
     */
    @ColumnInfo(name = "nextRetryAt")
    val nextRetryAt: Date? = null,
    
    /**
     * SMTP server response or tracking ID
     */
    @ColumnInfo(name = "smtpResponse")
    val smtpResponse: String? = null,
    
    /**
     * Timestamp when this record was created
     */
    @ColumnInfo(name = "createdAt")
    val createdAt: Date = Date(),
    
    /**
     * Last modification timestamp
     */
    @ColumnInfo(name = "lastModified")
    val lastModified: Date = Date()
) {
    /**
     * Gets the current report status as enum
     */
    fun getGenerationStatusEnum(): ReportStatus {
        return try {
            ReportStatus.valueOf(generationStatus)
        } catch (e: IllegalArgumentException) {
            ReportStatus.UNKNOWN
        }
    }
    
    /**
     * Gets the current delivery status as enum
     */
    fun getDeliveryStatusEnum(): DeliveryStatus {
        return try {
            DeliveryStatus.valueOf(deliveryStatus)
        } catch (e: IllegalArgumentException) {
            DeliveryStatus.UNKNOWN
        }
    }
    
    /**
     * Gets the report type as enum
     */
    fun getReportTypeEnum(): ReportType {
        return try {
            ReportType.valueOf(reportType)
        } catch (e: IllegalArgumentException) {
            ReportType.UNKNOWN
        }
    }
    
    /**
     * Checks if the report was successfully delivered
     */
    fun isDelivered(): Boolean {
        return getDeliveryStatusEnum() == DeliveryStatus.DELIVERED && sentAt != null
    }
    
    /**
     * Checks if the report generation failed
     */
    fun isGenerationFailed(): Boolean {
        return getGenerationStatusEnum() == ReportStatus.FAILED
    }
    
    /**
     * Checks if the delivery failed permanently (exceeded max retries)
     */
    fun isDeliveryFailed(): Boolean {
        return getDeliveryStatusEnum() == DeliveryStatus.FAILED || retryCount >= maxRetries
    }
    
    /**
     * Checks if a retry should be attempted
     */
    fun shouldRetry(): Boolean {
        return getDeliveryStatusEnum() in listOf(DeliveryStatus.PENDING, DeliveryStatus.RETRYING) &&
               retryCount < maxRetries &&
               (nextRetryAt == null || nextRetryAt.time <= System.currentTimeMillis())
    }
    
    /**
     * Gets the total processing time from generation to delivery
     */
    fun getTotalProcessingTimeMs(): Long? {
        return if (generatedAt != null && sentAt != null) {
            sentAt.time - generatedAt.time
        } else {
            null
        }
    }
    
    /**
     * Gets the buy signal success rate as percentage
     */
    fun getBuySignalSuccessRate(): Double {
        return if (totalScanned > 0) {
            (buySignalsFound.toDouble() / totalScanned.toDouble()) * 100.0
        } else {
            0.0
        }
    }
    
    /**
     * Gets a summary of the report
     */
    fun getSummary(): String {
        val statusText = when {
            isDelivered() -> "Delivered"
            isDeliveryFailed() -> "Failed"
            isGenerationFailed() -> "Generation Failed"
            else -> "Pending"
        }
        
        return "Report for ${recipientEmail}: $buySignalsFound/$totalScanned buy signals ($statusText)"
    }
    
    companion object {
        /**
         * Creates a new report entity
         */
        fun create(
            configurationId: Long,
            recipientEmail: String,
            totalScanned: Int,
            buySignalsFound: Int,
            reportType: ReportType = ReportType.WEEKLY_SCAN
        ): ReportEntity {
            val subject = generateSubject(reportType, buySignalsFound, totalScanned)
            
            return ReportEntity(
                configurationId = configurationId,
                reportType = reportType.name,
                subject = subject,
                recipientEmail = recipientEmail,
                totalScanned = totalScanned,
                buySignalsFound = buySignalsFound,
                generatedAt = Date(),
                createdAt = Date(),
                lastModified = Date()
            )
        }
        
        /**
         * Generates appropriate subject line for report type
         */
        private fun generateSubject(
            reportType: ReportType,
            buySignalsFound: Int,
            totalScanned: Int
        ): String {
            val date = java.text.SimpleDateFormat("MMM dd, yyyy", Locale.US).format(Date())
            
            return when (reportType) {
                ReportType.WEEKLY_SCAN -> "Weekly Stock Scanner Results - $date ($buySignalsFound of $totalScanned)"
                ReportType.DAILY_SCAN -> "Daily Stock Scanner Results - $date ($buySignalsFound of $totalScanned)"
                ReportType.CUSTOM_SCAN -> "Custom Stock Scan Results - $date ($buySignalsFound of $totalScanned)"
                ReportType.SUMMARY -> "Stock Scanner Summary Report - $date"
                ReportType.UNKNOWN -> "Stock Scanner Report - $date"
            }
        }
        
        /**
         * Default retry delay in milliseconds (exponential backoff)
         */
        fun getRetryDelayMs(retryCount: Int): Long {
            val baseDelayMs = 60000L // 1 minute
            return baseDelayMs * (1L shl retryCount.coerceAtMost(6)) // Max 64 minutes
        }
    }
}

/**
 * Report type enumeration
 */
enum class ReportType {
    WEEKLY_SCAN,    // Weekly technical analysis report
    DAILY_SCAN,     // Daily technical analysis report
    CUSTOM_SCAN,    // User-initiated scan report
    SUMMARY,        // Summary/statistics report
    UNKNOWN         // Fallback for unknown types
}

/**
 * Report generation status enumeration
 */
enum class ReportStatus {
    PENDING,        // Report generation not started
    GENERATING,     // Currently generating report
    COMPLETED,      // Report generation completed successfully
    FAILED,         // Report generation failed
    UNKNOWN         // Fallback for unknown status
}

/**
 * Email delivery status enumeration
 */
enum class DeliveryStatus {
    PENDING,        // Not yet sent
    SENDING,        // Currently being sent
    DELIVERED,      // Successfully delivered
    RETRYING,       // Retrying after failure
    FAILED,         // Permanently failed (max retries exceeded)
    UNKNOWN         // Fallback for unknown status
}

/**
 * Extension functions for working with report collections
 */

/**
 * Filters reports by delivery status
 */
fun List<ReportEntity>.byDeliveryStatus(status: DeliveryStatus): List<ReportEntity> {
    return filter { it.getDeliveryStatusEnum() == status }
}

/**
 * Gets reports that need retry
 */
fun List<ReportEntity>.needingRetry(): List<ReportEntity> {
    return filter { it.shouldRetry() }
}

/**
 * Gets successfully delivered reports
 */
fun List<ReportEntity>.delivered(): List<ReportEntity> {
    return filter { it.isDelivered() }
}

/**
 * Gets failed reports
 */
fun List<ReportEntity>.failed(): List<ReportEntity> {
    return filter { it.isDeliveryFailed() }
}

/**
 * Groups reports by recipient email
 */
fun List<ReportEntity>.groupByRecipient(): Map<String, List<ReportEntity>> {
    return groupBy { it.recipientEmail }
}

/**
 * Calculates average delivery time for successful reports
 */
fun List<ReportEntity>.averageDeliveryTimeMs(): Double? {
    val deliveredReports = delivered()
    if (deliveredReports.isEmpty()) return null
    
    val totalTimes = deliveredReports.mapNotNull { it.getTotalProcessingTimeMs() }
    return if (totalTimes.isNotEmpty()) {
        totalTimes.average()
    } else {
        null
    }
}