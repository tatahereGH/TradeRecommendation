package com.stockscanner.data.local.converter

import androidx.room.TypeConverter
import java.math.BigDecimal
import java.math.RoundingMode

/**
 * Room type converter for BigDecimal values.
 * 
 * Converts BigDecimal to/from String for database storage while maintaining
 * precision for financial calculations. Uses string representation to avoid
 * floating-point precision issues with monetary values.
 * 
 * Constitutional Requirements:
 * - Maintain exact precision for financial calculations
 * - No data loss during conversion
 * - Proper scaling for monetary values
 */
class BigDecimalTypeConverter {
    
    companion object {
        /**
         * Default scale for monetary values (2 decimal places)
         */
        const val MONETARY_SCALE = 2
        
        /**
         * Default scale for technical indicators (6 decimal places)
         */
        const val INDICATOR_SCALE = 6
        
        /**
         * Maximum scale allowed (prevents excessive precision)
         */
        const val MAX_SCALE = 10
        
        /**
         * Default rounding mode for financial calculations
         */
        val DEFAULT_ROUNDING = RoundingMode.HALF_UP
    }
    
    /**
     * Converts BigDecimal to String for database storage
     * 
     * @param bigDecimal BigDecimal value to convert
     * @return String representation or null if input is null
     */
    @TypeConverter
    fun fromBigDecimal(bigDecimal: BigDecimal?): String? {
        return bigDecimal?.toPlainString()
    }
    
    /**
     * Converts String from database to BigDecimal
     * 
     * @param bigDecimalString String representation from database
     * @return BigDecimal value or null if input is null/invalid
     */
    @TypeConverter
    fun toBigDecimal(bigDecimalString: String?): BigDecimal? {
        return if (bigDecimalString.isNullOrBlank()) {
            null
        } else {
            try {
                BigDecimal(bigDecimalString)
            } catch (e: NumberFormatException) {
                null
            }
        }
    }
    
    /**
     * Converts BigDecimal to String with specific scale for monetary values
     * 
     * @param bigDecimal BigDecimal value to convert
     * @return String representation with monetary scale
     */
    fun fromBigDecimalMonetary(bigDecimal: BigDecimal?): String? {
        return bigDecimal?.setScale(MONETARY_SCALE, DEFAULT_ROUNDING)?.toPlainString()
    }
    
    /**
     * Converts String to BigDecimal with monetary scale
     * 
     * @param bigDecimalString String representation from database
     * @return BigDecimal value with monetary scale
     */
    fun toBigDecimalMonetary(bigDecimalString: String?): BigDecimal? {
        return toBigDecimal(bigDecimalString)?.setScale(MONETARY_SCALE, DEFAULT_ROUNDING)
    }
    
    /**
     * Converts BigDecimal to String with specific scale for technical indicators
     * 
     * @param bigDecimal BigDecimal value to convert
     * @return String representation with indicator scale
     */
    fun fromBigDecimalIndicator(bigDecimal: BigDecimal?): String? {
        return bigDecimal?.setScale(INDICATOR_SCALE, DEFAULT_ROUNDING)?.toPlainString()
    }
    
    /**
     * Converts String to BigDecimal with indicator scale
     * 
     * @param bigDecimalString String representation from database
     * @return BigDecimal value with indicator scale
     */
    fun toBigDecimalIndicator(bigDecimalString: String?): BigDecimal? {
        return toBigDecimal(bigDecimalString)?.setScale(INDICATOR_SCALE, DEFAULT_ROUNDING)
    }
    
    /**
     * Validates BigDecimal value for financial use
     * 
     * @param value BigDecimal to validate
     * @return true if valid for financial calculations
     */
    fun isValidFinancialValue(value: BigDecimal?): Boolean {
        if (value == null) return false
        
        return try {
            // Check for reasonable bounds
            val isPositive = value >= BigDecimal.ZERO
            val isNotTooLarge = value < BigDecimal("999999999.99")
            val hasReasonableScale = value.scale() <= MAX_SCALE
            
            isPositive && isNotTooLarge && hasReasonableScale
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Sanitizes BigDecimal for database storage
     * 
     * @param value BigDecimal to sanitize
     * @param scale Target scale for the value
     * @return Sanitized BigDecimal or null if invalid
     */
    fun sanitizeForStorage(value: BigDecimal?, scale: Int = MONETARY_SCALE): BigDecimal? {
        if (value == null) return null
        
        return try {
            if (isValidFinancialValue(value)) {
                value.setScale(scale, DEFAULT_ROUNDING)
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
}