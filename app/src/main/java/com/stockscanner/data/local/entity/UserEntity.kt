package com.stockscanner.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo
import androidx.room.Index
import java.util.*

/**
 * User entity for Room database with SQLCipher encryption.
 * 
 * Represents authenticated users with secure session management.
 * All PII fields are encrypted at the database level using SQLCipher.
 * 
 * Security Features:
 * - Unique user identification with generated IDs
 * - Encrypted email storage (handled by SQLCipher)
 * - Session token management with expiration
 * - Account creation and last access tracking
 * - Soft delete capability for data retention policies
 */
@Entity(
    tableName = "users",
    indices = [
        Index(value = ["userId"], unique = true),
        Index(value = ["email"], unique = true),
        Index(value = ["sessionToken"], unique = true)
    ]
)
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long? = null,
    
    /**
     * Unique user identifier - generated UUID
     */
    @ColumnInfo(name = "userId")
    val userId: String,
    
    /**
     * Username for authentication
     */
    @ColumnInfo(name = "username")
    val username: String? = null,
    
    /**
     * User email address - encrypted by SQLCipher
     * Used for email delivery and authentication
     */
    @ColumnInfo(name = "email")
    val email: String,
    
    /**
     * Password hash for authentication
     */
    @ColumnInfo(name = "passwordHash")
    val passwordHash: String? = null,
    
    /**
     * Password salt for authentication
     */
    @ColumnInfo(name = "passwordSalt")
    val passwordSalt: String? = null,
    
    /**
     * Device identifier for this user
     */
    @ColumnInfo(name = "deviceId")
    val deviceId: String? = null,
    
    /**
     * Current session token - null if no active session
     * JWT token for API authentication
     */
    @ColumnInfo(name = "sessionToken")
    val sessionToken: String? = null,
    
    /**
     * Session expiration timestamp - null if no active session
     */
    @ColumnInfo(name = "sessionExpiry")
    val sessionExpiry: Date? = null,
    
    /**
     * Session expiration timestamp (alternative name used in DAO)
     */
    @ColumnInfo(name = "sessionExpiresAt")
    val sessionExpiresAt: Date? = null,
    
    /**
     * Number of failed login attempts
     */
    @ColumnInfo(name = "failedLoginAttempts")
    val failedLoginAttempts: Int = 0,
    
    /**
     * Whether the account is locked due to failed attempts
     */
    @ColumnInfo(name = "isLocked")
    val isLocked: Boolean = false,
    
    /**
     * Whether the account is active
     */
    @ColumnInfo(name = "isActive")
    val isActive: Boolean = true,
    
    /**
     * Last login timestamp
     */
    @ColumnInfo(name = "lastLoginAt")
    val lastLoginAt: Date? = null,
    
    /**
     * Last failed login timestamp
     */
    @ColumnInfo(name = "lastFailedLoginAt")
    val lastFailedLoginAt: Date? = null,
    
    /**
     * Biometric key alias for hardware-backed authentication
     */
    @ColumnInfo(name = "biometricKeyAlias")
    val biometricKeyAlias: String? = null,
    
    /**
     * Whether biometric authentication is enabled
     */
    @ColumnInfo(name = "biometricEnabled")
    val biometricEnabled: Boolean = false,
    
    /**
     * Last successful authentication timestamp
     */
    @ColumnInfo(name = "lastAuthenticated")
    val lastAuthenticated: Date? = null,
    
    /**
     * Account creation timestamp
     */
    @ColumnInfo(name = "createdAt")
    val createdAt: Date = Date(),
    
    /**
     * Last account modification timestamp
     */
    @ColumnInfo(name = "lastModified")
    val lastModified: Date = Date(),
    
    /**
     * Soft delete flag - true if account is deactivated
     */
    @ColumnInfo(name = "isDeleted")
    val isDeleted: Boolean = false,
    
    /**
     * Account deletion timestamp - null if active
     */
    @ColumnInfo(name = "deletedAt")
    val deletedAt: Date? = null
) {
    /**
     * Checks if the current session is valid and not expired
     */
    fun hasValidSession(): Boolean {
        return sessionToken != null && 
               sessionExpiry != null && 
               sessionExpiry.time > System.currentTimeMillis()
    }
    

    
    /**
     * Gets the session time remaining in milliseconds
     */
    fun getSessionTimeRemaining(): Long {
        return if (hasValidSession()) {
            sessionExpiry!!.time - System.currentTimeMillis()
        } else {
            0L
        }
    }
    
    companion object {
        /**
         * Creates a new user entity with generated UUID
         */
        fun create(email: String, biometricEnabled: Boolean = false): UserEntity {
            return UserEntity(
                userId = UUID.randomUUID().toString(),
                email = email,
                biometricEnabled = biometricEnabled,
                createdAt = Date(),
                lastModified = Date()
            )
        }
        
        /**
         * Session duration constants
         */
        const val DEFAULT_SESSION_DURATION_MS = 24 * 60 * 60 * 1000L // 24 hours
        const val EXTENDED_SESSION_DURATION_MS = 7 * 24 * 60 * 60 * 1000L // 7 days
    }
}