package com.stockscanner.data.repository

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.*
import com.stockscanner.R
import com.stockscanner.data.local.entity.ScanResultEntity
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton
import javax.mail.*
import javax.mail.internet.*

/**
 * Repository for email delivery using WorkManager for background operations.
 * 
 * Handles:
 * - Weekly scan report email generation and delivery
 * - Individual scan result emails
 * - HTML email templates with Material Design styling
 * - Background email delivery with WorkManager
 * - SMTP configuration and authentication
 * 
 * Constitutional Requirements:
 * - Asynchronous operations with WorkManager for background delivery
 * - Secure SMTP configuration with encrypted credential storage
 * - Always send email report, even if no stocks qualify
 * - HTML email templates with professional formatting
 * - Simple email functionality without over-engineering
 */
@Singleton
class EmailRepository @Inject constructor(
    @ApplicationContext private val context: Context,
    private val configurationRepository: ConfigurationRepository
) {
    
    private val workManager = WorkManager.getInstance(context)
    private val notificationManager = NotificationManagerCompat.from(context)
    
    init {
        createNotificationChannel()
    }
    
    companion object {
        // Work configuration
        private const val EMAIL_WORK_TAG = "email_delivery"
        private const val WEEKLY_REPORT_WORK_NAME = "weekly_report_email"
        private const val INDIVIDUAL_RESULT_WORK_NAME = "individual_result_email"
        
        // Notification configuration
        private const val EMAIL_NOTIFICATION_CHANNEL_ID = "email_delivery_channel"
        private const val EMAIL_NOTIFICATION_CHANNEL_NAME = "Email Delivery"
        private const val EMAIL_NOTIFICATION_CHANNEL_DESCRIPTION = "Notifications for email delivery status"
        private const val NOTIFICATION_ID_EMAIL_SUCCESS = 1001
        private const val NOTIFICATION_ID_EMAIL_ERROR = 1002
        
        // Email templates
        private const val SMTP_TIMEOUT_SECONDS = 30L
        private const val MAX_RETRY_ATTEMPTS = 3
    }
    
    /**
     * Sends weekly scan report email
     */
    suspend fun sendWeeklyScanReport(
        configurationId: Long,
        scanResults: List<ScanResultEntity>
    ): Boolean = withContext(Dispatchers.IO) {
        try {
            val emailConfig = configurationRepository.getEmailConfiguration(configurationId)
                ?: return@withContext false
            
            val workRequest = createWeeklyReportWorkRequest(configurationId, emailConfig.emailAddress, scanResults)
            
            workManager.enqueueUniqueWork(
                "${WEEKLY_REPORT_WORK_NAME}_${configurationId}",
                ExistingWorkPolicy.REPLACE,
                workRequest
            )
            
            true
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Sends individual scan result email
     */
    suspend fun sendIndividualResult(
        configurationId: Long,
        scanResult: ScanResultEntity
    ): Boolean = withContext(Dispatchers.IO) {
        try {
            val emailConfig = configurationRepository.getEmailConfiguration(configurationId)
                ?: return@withContext false
            
            val workRequest = createIndividualResultWorkRequest(configurationId, emailConfig.emailAddress, scanResult)
            
            workManager.enqueueUniqueWork(
                "${INDIVIDUAL_RESULT_WORK_NAME}_${configurationId}_${scanResult.ticker}",
                ExistingWorkPolicy.REPLACE,
                workRequest
            )
            
            true
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Creates work request for weekly report email
     */
    private fun createWeeklyReportWorkRequest(
        configurationId: Long,
        emailAddress: String,
        scanResults: List<ScanResultEntity>
    ): OneTimeWorkRequest {
        
        val inputData = workDataOf(
            "type" to "weekly_report",
            "configuration_id" to configurationId,
            "email_address" to emailAddress,
            "total_scanned" to scanResults.size,
            "buy_signals_count" to scanResults.count { it.hasBuySignal },
            "scan_timestamp" to Date().toString()
        )
        
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()
        
        return OneTimeWorkRequestBuilder<EmailWorker>()
            .setInputData(inputData)
            .setConstraints(constraints)
            .setBackoffCriteria(
                BackoffPolicy.EXPONENTIAL,
                10000L,
                TimeUnit.MILLISECONDS
            )
            .addTag(EMAIL_WORK_TAG)
            .build()
    }
    
    /**
     * Creates work request for individual result email
     */
    private fun createIndividualResultWorkRequest(
        configurationId: Long,
        emailAddress: String,
        scanResult: ScanResultEntity
    ): OneTimeWorkRequest {
        
        val inputData = workDataOf(
            "type" to "individual_result",
            "configuration_id" to configurationId,
            "email_address" to emailAddress,
            "ticker" to scanResult.ticker,
            "close_price" to scanResult.closePrice,
            "ema200" to scanResult.ema200Value,
            "macd_histogram" to scanResult.macdHistogram,
            "has_buy_signal" to scanResult.hasBuySignal,
            "scan_timestamp" to scanResult.scanTimestamp.toString()
        )
        
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()
        
        return OneTimeWorkRequestBuilder<EmailWorker>()
            .setInputData(inputData)
            .setConstraints(constraints)
            .setBackoffCriteria(
                BackoffPolicy.EXPONENTIAL,
                10000L,
                TimeUnit.MILLISECONDS
            )
            .addTag(EMAIL_WORK_TAG)
            .build()
    }
    
    /**
     * WorkManager Worker for email delivery
     */
    class EmailWorker(
        context: Context,
        params: WorkerParameters,
        private val configurationRepository: ConfigurationRepository
    ) : CoroutineWorker(context, params) {
        
        override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
            try {
                val type = inputData.getString("type")
                    ?: return@withContext Result.failure(workDataOf("error" to "Missing email type"))
                
                val configurationIdStr = inputData.getString("configuration_id")
                    ?: return@withContext Result.failure(workDataOf("error" to "Missing configuration ID"))
                val configurationId = configurationIdStr.toLongOrNull()
                    ?: return@withContext Result.failure(workDataOf("error" to "Invalid configuration ID"))
                
                val emailAddress = inputData.getString("email_address")
                    ?: return@withContext Result.failure(workDataOf("error" to "Missing email address"))
                
                val emailConfig = configurationRepository.getEmailConfiguration(configurationId)
                    ?: return@withContext Result.failure(workDataOf("error" to "Email configuration not found"))
                
                when (type) {
                    "weekly_report" -> sendWeeklyReportEmail(emailConfig, inputData)
                    "individual_result" -> sendIndividualResultEmail(emailConfig, inputData)
                    else -> return@withContext Result.failure(workDataOf("error" to "Unknown email type"))
                }
                
                Result.success()
                
            } catch (e: Exception) {
                Result.failure(workDataOf("error" to e.message))
            }
        }
        
        /**
         * Sends weekly report email
         */
        private suspend fun sendWeeklyReportEmail(
            emailConfig: ConfigurationRepository.EmailConfiguration,
            inputData: Data
        ) {
            val totalScanned = inputData.getInt("total_scanned", 0)
            val buySignalsCount = inputData.getInt("buy_signals_count", 0)
            val scanTimestamp = inputData.getString("scan_timestamp") ?: ""
            
            val subject = "Weekly Stock Scanner Report - ${SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Date())}"
            val htmlContent = generateWeeklyReportHtml(totalScanned, buySignalsCount, scanTimestamp)
            
            sendEmail(emailConfig, subject, htmlContent)
        }
        
        /**
         * Sends individual result email
         */
        private suspend fun sendIndividualResultEmail(
            emailConfig: ConfigurationRepository.EmailConfiguration,
            inputData: Data
        ) {
            val ticker = inputData.getString("ticker") ?: ""
            val closePrice = inputData.getDouble("close_price", 0.0)
            val ema200 = inputData.getDouble("ema200", 0.0)
            val macdHistogram = inputData.getDouble("macd_histogram", 0.0)
            val hasBuySignal = inputData.getBoolean("has_buy_signal", false)
            val scanTimestamp = inputData.getString("scan_timestamp") ?: ""
            
            val subject = if (hasBuySignal) {
                "🟢 BUY SIGNAL: $ticker - Stock Scanner Alert"
            } else {
                "📊 Stock Analysis: $ticker - No Signal"
            }
            
            val htmlContent = generateIndividualResultHtml(
                ticker, closePrice, ema200, macdHistogram, hasBuySignal, scanTimestamp
            )
            
            sendEmail(emailConfig, subject, htmlContent)
        }
        
        /**
         * Sends email using SMTP with notification support
         */
        private suspend fun sendEmail(
            emailConfig: ConfigurationRepository.EmailConfiguration,
            subject: String,
            htmlContent: String
        ) = withContext(Dispatchers.IO) {
            try {
                val props = Properties().apply {
                    put("mail.smtp.auth", "true")
                    put("mail.smtp.starttls.enable", "true")
                    put("mail.smtp.host", emailConfig.smtpServer)
                    put("mail.smtp.port", emailConfig.smtpPort.toString())
                    put("mail.smtp.timeout", (SMTP_TIMEOUT_SECONDS * 1000).toString())
                    put("mail.smtp.connectiontimeout", (SMTP_TIMEOUT_SECONDS * 1000).toString())
                }
                
                val authenticator = object : Authenticator() {
                    override fun getPasswordAuthentication(): PasswordAuthentication {
                        return PasswordAuthentication(
                            emailConfig.username ?: emailConfig.emailAddress,
                            emailConfig.password ?: ""
                        )
                    }
                }
                
                val session = Session.getInstance(props, authenticator)
                
                val message = MimeMessage(session).apply {
                    setFrom(InternetAddress(emailConfig.emailAddress))
                    setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailConfig.emailAddress))
                    setSubject(subject)
                    setContent(htmlContent, "text/html; charset=utf-8")
                    sentDate = Date()
                }
                
                Transport.send(message)
                
                // Show success notification
                withContext(Dispatchers.Main) {
                    val emailRepository = EmailRepository(applicationContext, configurationRepository)
                    emailRepository.showEmailSuccessNotification(emailConfig.emailAddress, subject)
                }
                
            } catch (e: Exception) {
                // Show error notification
                withContext(Dispatchers.Main) {
                    val emailRepository = EmailRepository(applicationContext, configurationRepository)
                    emailRepository.showEmailErrorNotification(e.message ?: "Unknown error")
                }
                throw e
            }
        }
        
        /**
         * Generates HTML for weekly report email
         */
        private fun generateWeeklyReportHtml(
            totalScanned: Int,
            buySignalsCount: Int,
            scanTimestamp: String
        ): String {
            return """
                <!DOCTYPE html>
                <html>
                <head>
                    <meta charset="utf-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>Weekly Stock Scanner Report</title>
                    <style>
                        body {
                            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                            line-height: 1.6;
                            color: #333;
                            max-width: 600px;
                            margin: 0 auto;
                            padding: 20px;
                        }
                        .header {
                            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                            color: white;
                            padding: 30px 20px;
                            border-radius: 10px;
                            text-align: center;
                            margin-bottom: 30px;
                        }
                        .header h1 {
                            margin: 0;
                            font-size: 28px;
                            font-weight: 300;
                        }
                        .summary-card {
                            background: #f8f9fa;
                            border: 1px solid #e9ecef;
                            border-radius: 8px;
                            padding: 25px;
                            margin-bottom: 25px;
                        }
                        .metric-row {
                            display: flex;
                            justify-content: space-between;
                            align-items: center;
                            padding: 10px 0;
                            border-bottom: 1px solid #e9ecef;
                        }
                        .metric-row:last-child {
                            border-bottom: none;
                        }
                        .metric-label {
                            font-weight: 600;
                            color: #495057;
                        }
                        .metric-value {
                            font-size: 18px;
                            font-weight: 700;
                        }
                        .buy-signals {
                            color: #28a745;
                        }
                        .total-scanned {
                            color: #6f42c1;
                        }
                        .success-rate {
                            color: #fd7e14;
                        }
                        .footer {
                            text-align: center;
                            margin-top: 40px;
                            padding-top: 20px;
                            border-top: 1px solid #e9ecef;
                            color: #6c757d;
                            font-size: 14px;
                        }
                        .buy-signal-badge {
                            background: #d4edda;
                            color: #155724;
                            padding: 8px 16px;
                            border-radius: 20px;
                            font-weight: 600;
                            display: inline-block;
                            margin-top: 10px;
                        }
                        .no-signals-badge {
                            background: #f8d7da;
                            color: #721c24;
                            padding: 8px 16px;
                            border-radius: 20px;
                            font-weight: 600;
                            display: inline-block;
                            margin-top: 10px;
                        }
                    </style>
                </head>
                <body>
                    <div class="header">
                        <h1>📊 Weekly Stock Scanner Report</h1>
                        <p style="margin: 10px 0 0 0; opacity: 0.9;">${SimpleDateFormat("EEEE, MMMM dd, yyyy", Locale.getDefault()).format(Date())}</p>
                    </div>
                    
                    <div class="summary-card">
                        <h2 style="margin-top: 0; color: #495057;">Scan Results Summary</h2>
                        
                        <div class="metric-row">
                            <span class="metric-label">Stocks Scanned</span>
                            <span class="metric-value total-scanned">$totalScanned</span>
                        </div>
                        
                        <div class="metric-row">
                            <span class="metric-label">Buy Signals Found</span>
                            <span class="metric-value buy-signals">$buySignalsCount</span>
                        </div>
                        
                        <div class="metric-row">
                            <span class="metric-label">Success Rate</span>
                            <span class="metric-value success-rate">${if (totalScanned > 0) String.format("%.1f%%", (buySignalsCount.toDouble() / totalScanned) * 100) else "0%"}</span>
                        </div>
                        
                        <div class="metric-row">
                            <span class="metric-label">Scan Completed</span>
                            <span class="metric-value">${try { SimpleDateFormat("MMM dd, yyyy 'at' h:mm a", Locale.getDefault()).format(SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy", Locale.ENGLISH).parse(scanTimestamp)) } catch (e: Exception) { scanTimestamp }}</span>
                        </div>
                        
                        ${if (buySignalsCount > 0) {
                            """<div style="text-align: center;">
                                <span class="buy-signal-badge">🟢 $buySignalsCount Buy Signal${if (buySignalsCount != 1) "s" else ""} Detected</span>
                            </div>"""
                        } else {
                            """<div style="text-align: center;">
                                <span class="no-signals-badge">🔴 No Buy Signals This Week</span>
                            </div>"""
                        }}
                    </div>
                    
                    <div class="summary-card">
                        <h3 style="margin-top: 0; color: #495057;">📈 Analysis Criteria</h3>
                        <p><strong>Buy Signal Conditions:</strong></p>
                        <ul style="padding-left: 20px;">
                            <li>Stock price above 200-period EMA</li>
                            <li>MACD Histogram positive (Custom: Fast 100, Slow 200, Signal 50)</li>
                        </ul>
                        
                        <p style="margin-top: 20px;"><strong>Data Sources:</strong> Alpha Vantage (Primary), Yahoo Finance (Fallback)</p>
                    </div>
                    
                    ${if (buySignalsCount > 0) {
                        """<div class="summary-card">
                            <h3 style="margin-top: 0; color: #28a745;">🎯 Next Steps</h3>
                            <p>Review the individual buy signals and consider:</p>
                            <ul style="padding-left: 20px;">
                                <li>Additional fundamental analysis</li>
                                <li>Current market conditions and trends</li>
                                <li>Your risk tolerance and portfolio allocation</li>
                                <li>Position sizing and entry strategies</li>
                            </ul>
                        </div>"""
                    } else {
                        """<div class="summary-card">
                            <h3 style="margin-top: 0; color: #6c757d;">🔍 No Signals This Week</h3>
                            <p>No stocks in your watchlist met the buy signal criteria this week. This is normal and part of a disciplined approach to investing.</p>
                            <p><strong>Consider:</strong></p>
                            <ul style="padding-left: 20px;">
                                <li>Review and update your watchlist</li>
                                <li>Monitor market conditions for entry opportunities</li>
                                <li>Continue with your regular scanning schedule</li>
                            </ul>
                        </div>"""
                    }}
                    
                    <div class="footer">
                        <p>This report was generated automatically by your Stock Scanner application.</p>
                        <p><strong>Disclaimer:</strong> This is for educational purposes only. Always conduct your own research before making investment decisions.</p>
                    </div>
                </body>
                </html>
            """.trimIndent()
        }
        
        /**
         * Generates HTML for individual result email
         */
        private fun generateIndividualResultHtml(
            ticker: String,
            closePrice: Double,
            ema200: Double,
            macdHistogram: Double,
            hasBuySignal: Boolean,
            scanTimestamp: String
        ): String {
            return """
                <!DOCTYPE html>
                <html>
                <head>
                    <meta charset="utf-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>Stock Analysis: $ticker</title>
                    <style>
                        body {
                            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                            line-height: 1.6;
                            color: #333;
                            max-width: 600px;
                            margin: 0 auto;
                            padding: 20px;
                        }
                        .header {
                            background: ${if (hasBuySignal) "linear-gradient(135deg, #28a745 0%, #20c997 100%)" else "linear-gradient(135deg, #6c757d 0%, #495057 100%)"};
                            color: white;
                            padding: 30px 20px;
                            border-radius: 10px;
                            text-align: center;
                            margin-bottom: 30px;
                        }
                        .ticker-symbol {
                            font-size: 36px;
                            font-weight: 700;
                            margin: 0;
                        }
                        .signal-status {
                            font-size: 18px;
                            margin: 10px 0 0 0;
                            opacity: 0.9;
                        }
                        .analysis-card {
                            background: #f8f9fa;
                            border: 1px solid #e9ecef;
                            border-radius: 8px;
                            padding: 25px;
                            margin-bottom: 25px;
                        }
                        .metric-row {
                            display: flex;
                            justify-content: space-between;
                            align-items: center;
                            padding: 12px 0;
                            border-bottom: 1px solid #e9ecef;
                        }
                        .metric-row:last-child {
                            border-bottom: none;
                        }
                        .metric-label {
                            font-weight: 600;
                            color: #495057;
                        }
                        .metric-value {
                            font-size: 18px;
                            font-weight: 700;
                        }
                        .price-above {
                            color: #28a745;
                        }
                        .price-below {
                            color: #dc3545;
                        }
                        .macd-positive {
                            color: #28a745;
                        }
                        .macd-negative {
                            color: #dc3545;
                        }
                        .signal-badge {
                            padding: 12px 24px;
                            border-radius: 25px;
                            font-weight: 700;
                            font-size: 16px;
                            text-align: center;
                            margin: 20px 0;
                        }
                        .buy-signal {
                            background: #d4edda;
                            color: #155724;
                            border: 2px solid #c3e6cb;
                        }
                        .no-signal {
                            background: #f8d7da;
                            color: #721c24;
                            border: 2px solid #f5c6cb;
                        }
                        .footer {
                            text-align: center;
                            margin-top: 30px;
                            padding-top: 20px;
                            border-top: 1px solid #e9ecef;
                            color: #6c757d;
                            font-size: 14px;
                        }
                    </style>
                </head>
                <body>
                    <div class="header">
                        <h1 class="ticker-symbol">$ticker</h1>
                        <p class="signal-status">${if (hasBuySignal) "🟢 BUY SIGNAL DETECTED" else "🔴 No Buy Signal"}</p>
                    </div>
                    
                    <div class="analysis-card">
                        <h2 style="margin-top: 0; color: #495057;">📊 Technical Analysis</h2>
                        
                        <div class="metric-row">
                            <span class="metric-label">Close Price</span>
                            <span class="metric-value">$${String.format("%.2f", closePrice)}</span>
                        </div>
                        
                        <div class="metric-row">
                            <span class="metric-label">200-Period EMA</span>
                            <span class="metric-value">$${String.format("%.2f", ema200)}</span>
                        </div>
                        
                        <div class="metric-row">
                            <span class="metric-label">Price vs EMA</span>
                            <span class="metric-value ${if (closePrice > ema200) "price-above" else "price-below"}">
                                ${if (closePrice > ema200) "Above ✓" else "Below ✗"}
                            </span>
                        </div>
                        
                        <div class="metric-row">
                            <span class="metric-label">MACD Histogram</span>
                            <span class="metric-value">${String.format("%.4f", macdHistogram)}</span>
                        </div>
                        
                        <div class="metric-row">
                            <span class="metric-label">MACD Signal</span>
                            <span class="metric-value ${if (macdHistogram > 0) "macd-positive" else "macd-negative"}">
                                ${if (macdHistogram > 0) "Positive ✓" else "Negative ✗"}
                            </span>
                        </div>
                    </div>
                    
                    <div class="signal-badge ${if (hasBuySignal) "buy-signal" else "no-signal"}">
                        ${if (hasBuySignal) "🟢 BUY SIGNAL: Both conditions met!" else "🔴 NO SIGNAL: Conditions not met"}
                    </div>
                    
                    <div class="analysis-card">
                        <h3 style="margin-top: 0; color: #495057;">📈 Signal Criteria</h3>
                        <p><strong>Buy Signal Requirements:</strong></p>
                        <ul style="padding-left: 20px;">
                            <li ${if (closePrice > ema200) "style=\"color: #28a745;\"" else "style=\"color: #dc3545;\""}>
                                Price above 200-EMA: ${if (closePrice > ema200) "✓ Met" else "✗ Not met"}
                            </li>
                            <li ${if (macdHistogram > 0) "style=\"color: #28a745;\"" else "style=\"color: #dc3545;\""}>
                                MACD Histogram positive: ${if (macdHistogram > 0) "✓ Met" else "✗ Not met"}
                            </li>
                        </ul>
                    </div>
                    
                    <div class="footer">
                        <p>Analysis completed: ${try { SimpleDateFormat("MMM dd, yyyy 'at' h:mm a", Locale.getDefault()).format(SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy", Locale.ENGLISH).parse(scanTimestamp)) } catch (e: Exception) { scanTimestamp }}</p>
                        <p><strong>Disclaimer:</strong> This is for educational purposes only. Always conduct your own research before making investment decisions.</p>
                    </div>
                </body>
                </html>
            """.trimIndent()
        }
    }
    
    // ===========================================
    // Notification Management
    // ===========================================
    
    /**
     * Creates notification channel for email delivery status
     */
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                EMAIL_NOTIFICATION_CHANNEL_ID,
                EMAIL_NOTIFICATION_CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = EMAIL_NOTIFICATION_CHANNEL_DESCRIPTION
                enableLights(true)
                enableVibration(false)
            }
            
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
    
    /**
     * Shows success notification for email delivery
     */
    fun showEmailSuccessNotification(recipientEmail: String, reportType: String) {
        val notification = NotificationCompat.Builder(context, EMAIL_NOTIFICATION_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_email_success)
            .setContentTitle("Email Sent Successfully")
            .setContentText("$reportType sent to $recipientEmail")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()
        
        notificationManager.notify(NOTIFICATION_ID_EMAIL_SUCCESS, notification)
    }
    
    /**
     * Shows error notification for email delivery
     */
    fun showEmailErrorNotification(error: String) {
        val notification = NotificationCompat.Builder(context, EMAIL_NOTIFICATION_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_email_error)
            .setContentTitle("Email Delivery Failed")
            .setContentText("Failed to send email: $error")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()
        
        notificationManager.notify(NOTIFICATION_ID_EMAIL_ERROR, notification)
    }
}