package com.stockscanner.data.local.dao

import androidx.room.*
import com.stockscanner.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow
import java.util.*

/**
 * Data Access Object for User entities.
 * 
 * Provides database operations for user authentication, session management,
 * and user lifecycle operations with proper security controls.
 * 
 * Constitutional Requirements:
 * - Secure session management with proper timeout
 * - Hardware-backed authentication support
 * - No exposure of sensitive data in logs
 */
@Dao
interface UserDao {
    
    /**
     * Insert operations
     */
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(user: UserEntity): Long
    
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAll(users: List<UserEntity>): List<Long>
    
    /**
     * Update operations
     */
    @Update
    suspend fun update(user: UserEntity): Int
    
    @Update
    suspend fun updateAll(users: List<UserEntity>): Int
    
    /**
     * Delete operations
     */
    @Delete
    suspend fun delete(user: UserEntity): Int
    
    @Query("DELETE FROM users WHERE id = :userId")
    suspend fun deleteById(userId: Long): Int
    
    @Query("DELETE FROM users")
    suspend fun deleteAll(): Int
    
    /**
     * Query operations
     */
    @Query("SELECT * FROM users WHERE id = :userId")
    suspend fun getById(userId: Long): UserEntity?
    
    @Query("SELECT * FROM users WHERE id = :userId")
    fun getByIdFlow(userId: Long): Flow<UserEntity?>
    
    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    suspend fun getByUsername(username: String): UserEntity?
    
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getByEmail(email: String): UserEntity?
    
    @Query("SELECT * FROM users WHERE deviceId = :deviceId LIMIT 1")
    suspend fun getByDeviceId(deviceId: String): UserEntity?
    
    @Query("SELECT * FROM users WHERE sessionToken = :sessionToken AND sessionExpiresAt > :currentTime LIMIT 1")
    suspend fun getByValidSessionToken(sessionToken: String, currentTime: Date): UserEntity?
    
    @Query("SELECT * FROM users ORDER BY createdAt DESC")
    suspend fun getAll(): List<UserEntity>
    
    @Query("SELECT * FROM users ORDER BY createdAt DESC")
    fun getAllFlow(): Flow<List<UserEntity>>
    
    @Query("SELECT * FROM users WHERE isActive = 1 ORDER BY lastLoginAt DESC")
    suspend fun getActiveUsers(): List<UserEntity>
    
    @Query("SELECT * FROM users WHERE isActive = 1 ORDER BY lastLoginAt DESC")
    fun getActiveUsersFlow(): Flow<List<UserEntity>>
    
    @Query("SELECT COUNT(*) FROM users")
    suspend fun getUserCount(): Int
    
    @Query("SELECT COUNT(*) FROM users WHERE isActive = 1")
    suspend fun getActiveUserCount(): Int
    
    /**
     * Authentication specific queries
     */
    @Query("SELECT * FROM users WHERE username = :username AND passwordHash = :passwordHash AND isActive = 1 LIMIT 1")
    suspend fun authenticateUser(username: String, passwordHash: String): UserEntity?
    
    @Query("SELECT * FROM users WHERE biometricEnabled = 1 AND deviceId = :deviceId AND isActive = 1 LIMIT 1")
    suspend fun getBiometricUser(deviceId: String): UserEntity?
    
    @Query("UPDATE users SET sessionToken = :sessionToken, sessionExpiresAt = :expiresAt, lastLoginAt = :loginTime WHERE id = :userId")
    suspend fun updateSession(userId: Long, sessionToken: String, expiresAt: Date, loginTime: Date): Int
    
    @Query("UPDATE users SET sessionToken = NULL, sessionExpiresAt = NULL WHERE id = :userId")
    suspend fun clearSession(userId: Long): Int
    
    @Query("UPDATE users SET sessionToken = NULL, sessionExpiresAt = NULL WHERE sessionExpiresAt < :currentTime")
    suspend fun clearExpiredSessions(currentTime: Date): Int
    
    @Query("UPDATE users SET lastLoginAt = :loginTime WHERE id = :userId")
    suspend fun updateLastLogin(userId: Long, loginTime: Date): Int
    
    @Query("UPDATE users SET failedLoginAttempts = :attempts, lastFailedLoginAt = :failedTime WHERE id = :userId")
    suspend fun updateFailedLoginAttempts(userId: Long, attempts: Int, failedTime: Date): Int
    
    @Query("UPDATE users SET failedLoginAttempts = 0, lastFailedLoginAt = NULL WHERE id = :userId")
    suspend fun resetFailedLoginAttempts(userId: Long): Int
    
    @Query("UPDATE users SET isLocked = :locked WHERE id = :userId")
    suspend fun setUserLocked(userId: Long, locked: Boolean): Int
    
    @Query("UPDATE users SET isActive = :active WHERE id = :userId")
    suspend fun setUserActive(userId: Long, active: Boolean): Int
    
    /**
     * Biometric authentication
     */
    @Query("UPDATE users SET biometricEnabled = :enabled WHERE id = :userId")
    suspend fun setBiometricEnabled(userId: Long, enabled: Boolean): Int
    
    @Query("UPDATE users SET biometricKeyAlias = :keyAlias WHERE id = :userId")
    suspend fun setBiometricKeyAlias(userId: Long, keyAlias: String?): Int
    
    /**
     * Security queries
     */
    @Query("SELECT * FROM users WHERE sessionExpiresAt < :currentTime")
    suspend fun getExpiredSessions(currentTime: Date): List<UserEntity>
    
    @Query("SELECT * FROM users WHERE failedLoginAttempts >= :maxAttempts")
    suspend fun getUsersWithExcessiveFailedAttempts(maxAttempts: Int): List<UserEntity>
    
    @Query("SELECT * FROM users WHERE isLocked = 1")
    suspend fun getLockedUsers(): List<UserEntity>
    
    @Query("SELECT * FROM users WHERE lastLoginAt < :cutoffTime AND isActive = 1")
    suspend fun getInactiveUsers(cutoffTime: Date): List<UserEntity>
    
    /**
     * Maintenance operations
     */
    @Query("DELETE FROM users WHERE isActive = 0 AND createdAt < :cutoffTime")
    suspend fun deleteInactiveUsersOlderThan(cutoffTime: Date): Int
    
    @Query("UPDATE users SET sessionToken = NULL, sessionExpiresAt = NULL WHERE sessionExpiresAt < :currentTime")
    suspend fun cleanupExpiredSessions(currentTime: Date): Int
    
    /**
     * Transaction operations
     */
    @Transaction
    suspend fun createUserWithSession(user: UserEntity, sessionToken: String, sessionDurationMs: Long): UserEntity {
        val userId = insert(user)
        val expiresAt = Date(System.currentTimeMillis() + sessionDurationMs)
        updateSession(userId, sessionToken, expiresAt, Date())
        return getById(userId)!!
    }
    
    @Transaction
    suspend fun loginUser(userId: Long, sessionToken: String, sessionDurationMs: Long): UserEntity? {
        val expiresAt = Date(System.currentTimeMillis() + sessionDurationMs)
        val loginTime = Date()
        
        updateSession(userId, sessionToken, expiresAt, loginTime)
        resetFailedLoginAttempts(userId)
        
        return getById(userId)
    }
    
    @Transaction
    suspend fun logoutUser(userId: Long): Int {
        return clearSession(userId)
    }
    
    @Transaction
    suspend fun lockUserAfterFailedAttempts(userId: Long, maxAttempts: Int): Boolean {
        val user = getById(userId) ?: return false
        
        val newAttempts = user.failedLoginAttempts + 1
        updateFailedLoginAttempts(userId, newAttempts, Date())
        
        if (newAttempts >= maxAttempts) {
            setUserLocked(userId, true)
            clearSession(userId)
            return true
        }
        
        return false
    }
    
    @Transaction
    suspend fun performSecurityMaintenance(currentTime: Date): Int {
        val expiredSessions = cleanupExpiredSessions(currentTime)
        val cutoffTime = Date(currentTime.time - (90L * 24 * 60 * 60 * 1000)) // 90 days ago
        val deletedUsers = deleteInactiveUsersOlderThan(cutoffTime)
        
        return expiredSessions + deletedUsers
    }
}