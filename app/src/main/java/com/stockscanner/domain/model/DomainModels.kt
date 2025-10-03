package com.stockscanner.domain.model

import com.stockscanner.data.local.entity.UserEntity
import java.util.Date

/**
 * Authentication result sealed class
 */
sealed class AuthResult {
    data class Success(val user: UserEntity) : AuthResult()
    data class Failure(val reason: AuthFailureReason, val message: String) : AuthResult()
}

/**
 * Authentication failure reasons
 */
enum class AuthFailureReason {
    INVALID_CREDENTIALS,
    USER_EXISTS,
    USER_INACTIVE,
    INVALID_INPUT,
    BIOMETRIC_NOT_AVAILABLE,
    BIOMETRIC_FAILED,
    UNKNOWN_ERROR
}

/**
 * Biometric authentication state
 */
data class BiometricState(
    val isAvailable: Boolean,
    val isEnabled: Boolean,
    val canAuthenticate: Boolean,
    val errorMessage: String?
)

/**
 * Session information
 */
data class SessionInfo(
    val user: UserEntity,
    val isActive: Boolean,
    val expiresAt: Date,
    val timeUntilExpiry: Long,
    val canExtend: Boolean
)

/**
 * Validation result
 */
data class ValidationResult(
    val isValid: Boolean,
    val errorMessage: String?
)

/**
 * Scan progress information
 */
data class ScanProgress(
    val currentTicker: String,
    val tickersProcessed: Int,
    val totalTickers: Int,
    val percentComplete: Int
)