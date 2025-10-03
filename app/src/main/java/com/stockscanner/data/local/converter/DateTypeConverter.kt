package com.stockscanner.data.local.converter

import androidx.room.TypeConverter
import java.util.*

/**
 * Room type converter for Date values.
 * 
 * Converts Date to/from Long (timestamp) for database storage.
 * Provides consistent date handling across the application with
 * proper timezone and precision management.
 * 
 * Constitutional Requirements:
 * - Consistent timestamp handling
 * - Timezone-aware date storage
 * - No data loss during conversion
 */
class DateTypeConverter {
    
    /**
     * Converts Date to Long timestamp for database storage
     * 
     * @param date Date value to convert
     * @return Long timestamp (milliseconds since epoch) or null if input is null
     */
    @TypeConverter
    fun fromDate(date: Date?): Long? {
        return date?.time
    }
    
    /**
     * Converts Long timestamp from database to Date
     * 
     * @param timestamp Long timestamp from database (milliseconds since epoch)
     * @return Date value or null if input is null
     */
    @TypeConverter
    fun toDate(timestamp: Long?): Date? {
        return timestamp?.let { Date(it) }
    }
    
    /**
     * Gets current timestamp as Long
     * 
     * @return Current timestamp in milliseconds
     */
    fun getCurrentTimestamp(): Long {
        return System.currentTimeMillis()
    }
    
    /**
     * Creates Date from current time
     * 
     * @return Current Date
     */
    fun getCurrentDate(): Date {
        return Date()
    }
    
    /**
     * Converts milliseconds to Date safely
     * 
     * @param milliseconds Milliseconds since epoch
     * @return Date or null if invalid
     */
    fun safeToDate(milliseconds: Long?): Date? {
        return try {
            if (milliseconds != null && milliseconds > 0) {
                Date(milliseconds)
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
    
    /**
     * Validates timestamp value
     * 
     * @param timestamp Timestamp to validate
     * @return true if timestamp is valid
     */
    fun isValidTimestamp(timestamp: Long?): Boolean {
        if (timestamp == null) return false
        
        // Check for reasonable date range (after year 2000, before year 2100)
        val year2000 = 946684800000L // Jan 1, 2000
        val year2100 = 4102444800000L // Jan 1, 2100
        
        return timestamp in year2000..year2100
    }
    
    /**
     * Validates Date value
     * 
     * @param date Date to validate
     * @return true if date is valid
     */
    fun isValidDate(date: Date?): Boolean {
        return date != null && isValidTimestamp(date.time)
    }
    
    /**
     * Gets timestamp for start of day (00:00:00)
     * 
     * @param date Date to get start of day for
     * @return Timestamp for start of day
     */
    fun getStartOfDay(date: Date): Long {
        val calendar = Calendar.getInstance()
        calendar.time = date
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        return calendar.timeInMillis
    }
    
    /**
     * Gets timestamp for end of day (23:59:59.999)
     * 
     * @param date Date to get end of day for
     * @return Timestamp for end of day
     */
    fun getEndOfDay(date: Date): Long {
        val calendar = Calendar.getInstance()
        calendar.time = date
        calendar.set(Calendar.HOUR_OF_DAY, 23)
        calendar.set(Calendar.MINUTE, 59)
        calendar.set(Calendar.SECOND, 59)
        calendar.set(Calendar.MILLISECOND, 999)
        return calendar.timeInMillis
    }
    
    /**
     * Adds days to a date
     * 
     * @param date Base date
     * @param days Number of days to add (can be negative)
     * @return New Date with days added
     */
    fun addDays(date: Date, days: Int): Date {
        val calendar = Calendar.getInstance()
        calendar.time = date
        calendar.add(Calendar.DAY_OF_MONTH, days)
        return calendar.time
    }
    
    /**
     * Adds hours to a date
     * 
     * @param date Base date
     * @param hours Number of hours to add (can be negative)
     * @return New Date with hours added
     */
    fun addHours(date: Date, hours: Int): Date {
        val calendar = Calendar.getInstance()
        calendar.time = date
        calendar.add(Calendar.HOUR_OF_DAY, hours)
        return calendar.time
    }
    
    /**
     * Adds minutes to a date
     * 
     * @param date Base date
     * @param minutes Number of minutes to add (can be negative)
     * @return New Date with minutes added
     */
    fun addMinutes(date: Date, minutes: Int): Date {
        val calendar = Calendar.getInstance()
        calendar.time = date
        calendar.add(Calendar.MINUTE, minutes)
        return calendar.time
    }
    
    /**
     * Gets the difference between two dates in milliseconds
     * 
     * @param date1 First date
     * @param date2 Second date
     * @return Difference in milliseconds (date1 - date2)
     */
    fun getTimeDifferenceMs(date1: Date, date2: Date): Long {
        return date1.time - date2.time
    }
    
    /**
     * Gets the difference between two dates in days
     * 
     * @param date1 First date
     * @param date2 Second date
     * @return Difference in days (date1 - date2)
     */
    fun getTimeDifferenceDays(date1: Date, date2: Date): Long {
        val diffMs = getTimeDifferenceMs(date1, date2)
        return diffMs / (1000 * 60 * 60 * 24)
    }
    
    /**
     * Checks if two dates are on the same day
     * 
     * @param date1 First date
     * @param date2 Second date
     * @return true if both dates are on the same calendar day
     */
    fun isSameDay(date1: Date, date2: Date): Boolean {
        val cal1 = Calendar.getInstance()
        val cal2 = Calendar.getInstance()
        cal1.time = date1
        cal2.time = date2
        
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
               cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR)
    }
    
    /**
     * Formats date as ISO string (for debugging/logging)
     * 
     * @param date Date to format
     * @return ISO formatted string
     */
    fun toISOString(date: Date): String {
        val formatter = java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US)
        formatter.timeZone = TimeZone.getTimeZone("UTC")
        return formatter.format(date)
    }
    
    /**
     * Parses ISO string to date (for debugging/testing)
     * 
     * @param isoString ISO formatted date string
     * @return Parsed Date or null if invalid
     */
    fun fromISOString(isoString: String): Date? {
        return try {
            val formatter = java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US)
            formatter.timeZone = TimeZone.getTimeZone("UTC")
            formatter.parse(isoString)
        } catch (e: Exception) {
            null
        }
    }
}