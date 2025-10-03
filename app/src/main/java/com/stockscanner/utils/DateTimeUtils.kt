package com.stockscanner.utils

import java.time.Duration
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.concurrent.TimeUnit

/**
 * Utility class for date and time formatting operations.
 * 
 * Provides consistent date/time formatting throughout the application
 * for user display, logging, and report generation.
 * 
 * Constitutional Requirements:
 * - Simple utility functions without over-engineering
 * - Consistent formatting across all UI components
 * - Proper locale support for international users
 */
object DateTimeUtils {
    
    // Standard formatters for consistent display
    private val DISPLAY_DATE_TIME = DateTimeFormatter.ofPattern("MMM dd, yyyy 'at' h:mm a")
    private val DISPLAY_DATE = DateTimeFormatter.ofPattern("MMM dd, yyyy")
    private val DISPLAY_TIME = DateTimeFormatter.ofPattern("h:mm a")
    private val ISO_DATE_TIME = DateTimeFormatter.ISO_LOCAL_DATE_TIME
    
    /**
     * Formats LocalDateTime for user display
     * Format: "Sep 28, 2025 at 2:30 PM"
     */
    fun formatDateTime(dateTime: LocalDateTime): String {
        return try {
            dateTime.format(DISPLAY_DATE_TIME)
        } catch (e: Exception) {
            "Unknown"
        }
    }
    
    /**
     * Formats LocalDateTime for date only display
     * Format: "Sep 28, 2025"
     */
    fun formatDate(dateTime: LocalDateTime): String {
        return try {
            dateTime.format(DISPLAY_DATE)
        } catch (e: Exception) {
            "Unknown"
        }
    }
    
    /**
     * Formats LocalDateTime for time only display
     * Format: "2:30 PM"
     */
    fun formatTime(dateTime: LocalDateTime): String {
        return try {
            dateTime.format(DISPLAY_TIME)
        } catch (e: Exception) {
            "Unknown"
        }
    }
    
    /**
     * Formats duration in milliseconds to human readable string
     */
    fun formatDuration(durationMs: Long): String {
        return try {
            val duration = Duration.ofMillis(durationMs)
            
            val hours = duration.toHours()
            val minutes = duration.toMinutesPart()
            val seconds = duration.toSecondsPart()
            
            when {
                hours > 0 -> "${hours}h ${minutes}m ${seconds}s"
                minutes > 0 -> "${minutes}m ${seconds}s"
                else -> "${seconds}s"
            }
        } catch (e: Exception) {
            "Unknown"
        }
    }
    
    /**
     * Formats duration object to human readable string
     */
    fun formatDuration(duration: Duration): String {
        return formatDuration(duration.toMillis())
    }
    
    /**
     * Formats estimated time remaining for progress display
     */
    fun formatTimeRemaining(estimatedMs: Long): String {
        return try {
            val totalSeconds = estimatedMs / 1000
            
            when {
                totalSeconds < 60 -> "${totalSeconds}s remaining"
                totalSeconds < 3600 -> {
                    val minutes = totalSeconds / 60
                    val seconds = totalSeconds % 60
                    "${minutes}m ${seconds}s remaining"
                }
                else -> {
                    val hours = totalSeconds / 3600
                    val minutes = (totalSeconds % 3600) / 60
                    "${hours}h ${minutes}m remaining"
                }
            }
        } catch (e: Exception) {
            "Calculating..."
        }
    }
    
    /**
     * Formats scan timestamp for report generation
     */
    fun formatScanTimestamp(dateTime: LocalDateTime): String {
        return try {
            "Scan completed on ${formatDateTime(dateTime)}"
        } catch (e: Exception) {
            "Scan completed"
        }
    }
    
    /**
     * Formats last login for user display
     */
    fun formatLastLogin(dateTime: LocalDateTime): String {
        return try {
            val now = LocalDateTime.now()
            val duration = Duration.between(dateTime, now)
            
            when {
                duration.toDays() > 7 -> "Last seen ${formatDate(dateTime)}"
                duration.toDays() >= 1 -> "Last seen ${duration.toDays()} day${if (duration.toDays() > 1) "s" else ""} ago"
                duration.toHours() >= 1 -> "Last seen ${duration.toHours()} hour${if (duration.toHours() > 1) "s" else ""} ago"
                duration.toMinutes() >= 1 -> "Last seen ${duration.toMinutes()} minute${if (duration.toMinutes() > 1) "s" else ""} ago"
                else -> "Active now"
            }
        } catch (e: Exception) {
            "Recently active"
        }
    }
    
    /**
     * Parses ISO date time string back to LocalDateTime
     */
    fun parseDateTime(dateTimeString: String): LocalDateTime? {
        return try {
            LocalDateTime.parse(dateTimeString, ISO_DATE_TIME)
        } catch (e: Exception) {
            try {
                // Try standard format as fallback
                LocalDateTime.parse(dateTimeString)
            } catch (e2: Exception) {
                null
            }
        }
    }
    
    /**
     * Gets current timestamp for database storage
     */
    fun getCurrentTimestamp(): LocalDateTime = LocalDateTime.now()
    
    /**
     * Checks if a timestamp is recent (within last 24 hours)
     */
    fun isRecent(dateTime: LocalDateTime): Boolean {
        return try {
            val now = LocalDateTime.now()
            val duration = Duration.between(dateTime, now)
            duration.toHours() <= 24
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Gets relative time description for notifications
     */
    fun getRelativeTimeDescription(dateTime: LocalDateTime): String {
        return try {
            val now = LocalDateTime.now()
            val duration = Duration.between(dateTime, now)
            
            when {
                duration.toMinutes() < 1 -> "Just now"
                duration.toMinutes() < 60 -> "${duration.toMinutes()} minutes ago"
                duration.toHours() < 24 -> "${duration.toHours()} hours ago"
                duration.toDays() < 7 -> "${duration.toDays()} days ago"
                else -> formatDate(dateTime)
            }
        } catch (e: Exception) {
            "Some time ago"
        }
    }
}