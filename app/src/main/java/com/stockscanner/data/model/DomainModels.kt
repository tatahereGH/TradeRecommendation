package com.stockscanner.data.model

import java.time.LocalDateTime

/**
 * Domain model for user information.
 */
data class User(
    val id: String,
    val username: String,
    val email: String,
    val createdAt: LocalDateTime,
    val lastLogin: LocalDateTime,
    val isActive: Boolean = true
)

/**
 * Domain model for user configuration.
 */
data class Configuration(
    val id: String,
    val userId: String,
    val macdFastPeriod: Int,
    val macdSlowPeriod: Int,
    val macdSignalPeriod: Int,
    val emailAddress: String? = null,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
) {
    fun isValid(): Boolean {
        return macdFastPeriod > 0 && 
               macdSlowPeriod > 0 && 
               macdSignalPeriod > 0 &&
               macdFastPeriod < macdSlowPeriod &&
               !emailAddress.isNullOrBlank()
    }
}

/**
 * Domain model for watchlist items.
 */
data class WatchlistItem(
    val id: String,
    val configurationId: String,
    val ticker: String,
    val addedAt: LocalDateTime
)

/**
 * Domain model for scan progress tracking.
 */
data class ScanProgress(
    val percentage: Int,
    val currentItem: Int,
    val totalItems: Int,
    val currentTicker: String?,
    val estimatedTimeRemaining: Long?,
    val buySignalsFound: Int,
    val statusMessage: String,
    val isCompleted: Boolean = false,
    val hasError: Boolean = false,
    val errorMessage: String? = null
)

/**
 * Domain model for authentication results.
 */
sealed class AuthenticationResult {
    object Success : AuthenticationResult()
    data class Error(val message: String) : AuthenticationResult()
    object BiometricRequired : AuthenticationResult()
    object UserCancelled : AuthenticationResult()
}

/**
 * Domain model for user session.
 */
data class UserSession(
    val userId: String,
    val token: String,
    val expiresAt: LocalDateTime,
    val isValid: Boolean = true
)

/**
 * Domain model for session tokens.
 */
data class SessionToken(
    val token: String,
    val expiresAt: LocalDateTime,
    val deviceId: String?
)