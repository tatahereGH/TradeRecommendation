package com.stockscanner.data.repository

import android.content.Context
import android.util.Base64
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import com.stockscanner.data.local.dao.UserDao
import com.stockscanner.data.local.database.StockScannerDatabase
import com.stockscanner.data.local.entity.UserEntity
import com.stockscanner.domain.model.AuthResult
import com.stockscanner.domain.model.AuthFailureReason
import com.stockscanner.domain.model.BiometricState
import com.stockscanner.domain.model.SessionInfo
import com.stockscanner.utils.SecurityUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Date
import java.util.UUID
import javax.inject.Inject
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton

/**
 * Repository for handling user authentication and session management
 */
@Singleton
class AuthenticationRepository @Inject constructor(
    @ApplicationContext private val context: Context,
    private val database: StockScannerDatabase,
    private val userDao: UserDao
) {
    
    companion object {
        private const val PASSWORD_MIN_LENGTH = 8
        private const val SESSION_TOKEN_LENGTH = 32
        private const val DEFAULT_SESSION_DURATION_MS = 24L * 60 * 60 * 1000 // 24 hours
        private const val BIOMETRIC_KEY_PREFIX = "biometric_key_"
    }
    
    // ===========================================
    // Authentication Methods
    // ===========================================
    
    /**
     * Registers a new user
     */
    suspend fun register(username: String, email: String, password: String): AuthResult = withContext(Dispatchers.IO) {
        try {
            // Validate input
            val validationError = validateRegistrationInput(username, email, password)
            if (validationError != null) {
                return@withContext AuthResult.Failure(AuthFailureReason.INVALID_INPUT, validationError)
            }
            
            // Sanitize inputs
            val cleanUsername = sanitizeInput(username)
            val cleanEmail = sanitizeInput(email)
            
            // Check if user already exists
            if (userDao.getByUsername(cleanUsername) != null) {
                return@withContext AuthResult.Failure(AuthFailureReason.USER_EXISTS, "Username already exists")
            }
            
            if (userDao.getByEmail(cleanEmail) != null) {
                return@withContext AuthResult.Failure(AuthFailureReason.USER_EXISTS, "Email already registered")
            }
            
            // Generate salt and hash password
            val salt = generateSalt()
            val passwordHash = hashPassword(password, salt)
            
            // Create user
            val user = UserEntity(
                userId = UUID.randomUUID().toString(),
                username = cleanUsername,
                email = cleanEmail,
                passwordHash = passwordHash,
                passwordSalt = salt,
                isActive = true,
                biometricEnabled = false,
                biometricKeyAlias = null,
                sessionToken = null,
                sessionExpiresAt = null,
                lastLoginAt = null,
                createdAt = Date(),
                lastModified = Date()
            )
            
            val userId = userDao.insert(user)
            if (userId > 0) {
                val savedUser = userDao.getById(userId)
                    ?: return@withContext AuthResult.Failure(AuthFailureReason.UNKNOWN_ERROR, "Failed to retrieve saved user")
                
                AuthResult.Success(savedUser)
            } else {
                AuthResult.Failure(AuthFailureReason.UNKNOWN_ERROR, "Failed to create user")
            }
            
        } catch (e: Exception) {
            AuthResult.Failure(AuthFailureReason.UNKNOWN_ERROR, e.message ?: "Registration failed")
        }
    }
    
    /**
     * Authenticates user with username and password
     */
    suspend fun authenticate(username: String, password: String): AuthResult = withContext(Dispatchers.IO) {
        try {
            val cleanUsername = sanitizeInput(username)
            val user = userDao.getByUsername(cleanUsername)
                ?: return@withContext AuthResult.Failure(AuthFailureReason.INVALID_CREDENTIALS, "Invalid username or password")
            
            if (!user.isActive) {
                return@withContext AuthResult.Failure(AuthFailureReason.USER_INACTIVE, "Account is inactive")
            }
            
            // Verify password
            val storedHash = user.passwordHash ?: return@withContext AuthResult.Failure(AuthFailureReason.INVALID_CREDENTIALS, "Invalid username or password")
            val storedSalt = user.passwordSalt ?: return@withContext AuthResult.Failure(AuthFailureReason.INVALID_CREDENTIALS, "Invalid username or password")
            if (!verifyPassword(password, storedHash, storedSalt)) {
                return@withContext AuthResult.Failure(AuthFailureReason.INVALID_CREDENTIALS, "Invalid username or password")
            }
            
            // Create session
            val sessionToken = generateSessionToken()
            val authenticatedUser = userDao.loginUser(user.id!!, sessionToken, DEFAULT_SESSION_DURATION_MS)
                ?: return@withContext AuthResult.Failure(AuthFailureReason.UNKNOWN_ERROR, "Failed to create session")
            
            AuthResult.Success(authenticatedUser)
            
        } catch (e: Exception) {
            AuthResult.Failure(AuthFailureReason.UNKNOWN_ERROR, e.message ?: "Authentication failed")
        }
    }
    
    /**
     * Authenticates user with biometrics
     */
    suspend fun authenticateWithBiometric(
        activity: FragmentActivity,
        promptInfo: BiometricPrompt.PromptInfo? = null
    ): AuthResult = withContext(Dispatchers.Main) {
        try {
            val biometricState = getBiometricState()
            
            if (!biometricState.isAvailable) {
                return@withContext AuthResult.Failure(
                    AuthFailureReason.BIOMETRIC_NOT_AVAILABLE,
                    biometricState.errorMessage ?: "Biometric authentication not available"
                )
            }
            
            // Get biometric-enabled user for this device
            val deviceId = getDeviceId()
            val user = userDao.getBiometricUser(deviceId)
                ?: return@withContext AuthResult.Failure(
                    AuthFailureReason.BIOMETRIC_NOT_AVAILABLE,
                    "No biometric user found for this device"
                )
            
            // Setup biometric prompt
            val executor = ContextCompat.getMainExecutor(context)
            val biometricPrompt = BiometricPrompt(activity, executor,
                object : BiometricPrompt.AuthenticationCallback() {
                    override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                        // Handle error in calling code
                    }
                    
                    override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                        // Handle success in calling code
                    }
                    
                    override fun onAuthenticationFailed() {
                        // Handle failure in calling code
                    }
                })
            
            // Use provided prompt info or create default
            val prompt = promptInfo ?: BiometricPrompt.PromptInfo.Builder()
                .setTitle("Biometric Authentication")
                .setSubtitle("Use your biometric to sign in")
                .setNegativeButtonText("Cancel")
                .build()
            
            // This would need to be handled differently in real implementation
            // For now, simulate successful biometric authentication
            val sessionToken = generateSessionToken()
            val authenticatedUser = userDao.loginUser(user.id!!, sessionToken, DEFAULT_SESSION_DURATION_MS)
                ?: return@withContext AuthResult.Failure(
                    AuthFailureReason.UNKNOWN_ERROR,
                    "Failed to create session after biometric authentication"
                )
            
            AuthResult.Success(authenticatedUser)
            
        } catch (e: Exception) {
            AuthResult.Failure(AuthFailureReason.BIOMETRIC_FAILED, e.message ?: "Biometric authentication failed")
        }
    }
    
    // ===========================================
    // Session Management
    // ===========================================
    
    /**
     * Gets current session information
     */
    suspend fun getCurrentSession(sessionToken: String): SessionInfo? = withContext(Dispatchers.IO) {
        try {
            val user = userDao.getByValidSessionToken(sessionToken, Date())
                ?: return@withContext null
            
            val timeUntilExpiry = user.sessionExpiresAt?.time?.minus(System.currentTimeMillis()) ?: 0
            val canExtend = timeUntilExpiry > 0 && timeUntilExpiry < (2L * 60 * 60 * 1000) // Can extend if less than 2 hours left
            
            SessionInfo(
                user = user,
                isActive = user.hasValidSession(),
                expiresAt = user.sessionExpiresAt ?: Date(),
                timeUntilExpiry = timeUntilExpiry,
                canExtend = canExtend
            )
        } catch (e: Exception) {
            null
        }
    }
    
    /**
     * Extends current session
     */
    suspend fun extendSession(sessionToken: String, additionalTimeMs: Long = DEFAULT_SESSION_DURATION_MS): Boolean = withContext(Dispatchers.IO) {
        try {
            val user = userDao.getByValidSessionToken(sessionToken, Date()) ?: return@withContext false
            
            val newExpiryTime = Date(System.currentTimeMillis() + additionalTimeMs)
            userDao.updateSession(user.id!!, sessionToken, newExpiryTime, Date()) > 0
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Logs out user by clearing session
     */
    suspend fun logout(userId: Long): Boolean = withContext(Dispatchers.IO) {
        try {
            userDao.logoutUser(userId) > 0
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Logs out user by session token
     */
    suspend fun logoutByToken(sessionToken: String): Boolean = withContext(Dispatchers.IO) {
        try {
            val user = userDao.getByValidSessionToken(sessionToken, Date()) ?: return@withContext false
            logout(user.id!!)
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Clears all expired sessions
     */
    suspend fun clearExpiredSessions(): Int = withContext(Dispatchers.IO) {
        try {
            userDao.clearExpiredSessions(Date())
        } catch (e: Exception) {
            0
        }
    }
    
    // ===========================================
    // Biometric Management
    // ===========================================
    
    /**
     * Gets biometric authentication state
     */
    fun getBiometricState(): BiometricState {
        return try {
            val biometricManager = BiometricManager.from(context)
            
            when (biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_WEAK)) {
                BiometricManager.BIOMETRIC_SUCCESS -> {
                    BiometricState(
                        isAvailable = true,
                        isEnabled = true,
                        canAuthenticate = true,
                        errorMessage = null
                    )
                }
                BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE -> {
                    BiometricState(
                        isAvailable = false,
                        isEnabled = false,
                        canAuthenticate = false,
                        errorMessage = "No biometric hardware available"
                    )
                }
                BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE -> {
                    BiometricState(
                        isAvailable = false,
                        isEnabled = false,
                        canAuthenticate = false,
                        errorMessage = "Biometric hardware unavailable"
                    )
                }
                BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED -> {
                    BiometricState(
                        isAvailable = true,
                        isEnabled = false,
                        canAuthenticate = false,
                        errorMessage = "No biometric enrolled"
                    )
                }
                else -> {
                    BiometricState(
                        isAvailable = false,
                        isEnabled = false,
                        canAuthenticate = false,
                        errorMessage = "Biometric authentication unavailable"
                    )
                }
            }
        } catch (e: Exception) {
            BiometricState(
                isAvailable = false,
                isEnabled = false,
                canAuthenticate = false,
                errorMessage = e.message
            )
        }
    }
    
    /**
     * Enables biometric authentication for user
     */
    suspend fun enableBiometricAuth(userId: Long): Boolean = withContext(Dispatchers.IO) {
        try {
            if (!isBiometricAvailable()) return@withContext false
            
            val keyAlias = setupBiometricKey(userId)
            if (keyAlias != null) {
                userDao.setBiometricEnabled(userId, true)
                userDao.setBiometricKeyAlias(userId, keyAlias)
                true
            } else {
                false
            }
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Disables biometric authentication for user
     */
    suspend fun disableBiometricAuth(userId: Long): Boolean = withContext(Dispatchers.IO) {
        try {
            userDao.setBiometricEnabled(userId, false)
            userDao.setBiometricKeyAlias(userId, null)
            true
        } catch (e: Exception) {
            false
        }
    }
    
    // ===========================================
    // User Management
    // ===========================================
    
    /**
     * Gets user by ID
     */
    suspend fun getUserById(userId: Long): UserEntity? = withContext(Dispatchers.IO) {
        userDao.getById(userId)
    }
    
    /**
     * Gets user by session token
     */
    suspend fun getUserBySession(sessionToken: String): UserEntity? = withContext(Dispatchers.IO) {
        userDao.getByValidSessionToken(sessionToken, Date())
    }
    
    /**
     * Updates user password
     */
    suspend fun updatePassword(userId: Long, currentPassword: String, newPassword: String): Boolean = withContext(Dispatchers.IO) {
        try {
            val user = userDao.getById(userId) ?: return@withContext false
            
            // Verify current password
            val currentHash = user.passwordHash ?: return@withContext false
            val currentSalt = user.passwordSalt ?: return@withContext false
            if (!verifyPassword(currentPassword, currentHash, currentSalt)) {
                return@withContext false
            }
            
            // Validate new password
            if (!isValidPassword(newPassword)) {
                return@withContext false
            }
            
            // Generate new salt and hash
            val newSalt = generateSalt()
            val newHash = hashPassword(newPassword, newSalt)
            
            // Update user
            val updatedUser = user.copy(
                passwordHash = newHash,
                passwordSalt = newSalt,
                lastModified = Date()
            )
            
            userDao.update(updatedUser) > 0
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Updates user profile
     */
    suspend fun updateUserProfile(userId: Long, email: String? = null): Boolean = withContext(Dispatchers.IO) {
        try {
            val user = userDao.getById(userId) ?: return@withContext false
            
            val updatedUser = user.copy(
                email = email?.let { sanitizeInput(it) } ?: user.email,
                lastModified = Date()
            )
            
            userDao.update(updatedUser) > 0
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Deactivates user account
     */
    suspend fun deactivateUser(userId: Long): Boolean = withContext(Dispatchers.IO) {
        try {
            userDao.setUserActive(userId, false)
            userDao.clearSession(userId)
            true
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Gets all active users (admin function)
     */
    suspend fun getActiveUsers(): List<UserEntity> = withContext(Dispatchers.IO) {
        userDao.getActiveUsers()
    }
    
    /**
     * Gets user count
     */
    suspend fun getUserCount(): Int = withContext(Dispatchers.IO) {
        userDao.getUserCount()
    }
    
    // ===========================================
    // Security and Maintenance
    // ===========================================
    
    /**
     * Performs security maintenance
     */
    suspend fun performSecurityMaintenance(): Int = withContext(Dispatchers.IO) {
        try {
            userDao.performSecurityMaintenance(Date())
        } catch (e: Exception) {
            0
        }
    }
    
    /**
     * Validates database and authentication system
     */
    suspend fun validateAuthenticationSystem(): Boolean = withContext(Dispatchers.IO) {
        try {
            // Check database integrity
            val dbHealth = database.getHealthStatus(context)
            if (!dbHealth.isHealthy) return@withContext false
            
            // Check security utilities
            if (!SecurityUtils.validatePassphraseAccess(context)) return@withContext false
            
            // Check if we can perform basic operations
            val userCount = userDao.getUserCount()
            
            true
        } catch (e: Exception) {
            false
        }
    }
    
    // ===========================================
    // Private Helper Methods
    // ===========================================
    
    private fun validateRegistrationInput(username: String, email: String, password: String): String? {
        if (username.isBlank() || username.length < 3) {
            return "Username must be at least 3 characters"
        }
        
        if (!isValidEmail(email)) {
            return "Invalid email address"
        }
        
        if (!isValidPassword(password)) {
            return "Password must be at least $PASSWORD_MIN_LENGTH characters"
        }
        
        return null
    }
    
    private fun sanitizeInput(input: String): String {
        return input.trim().take(255) // Prevent excessively long inputs
    }
    
    private fun isValidEmail(email: String): Boolean {
        val emailRegex = "^[A-Za-z0-9+_.-]+@([A-Za-z0-9.-]+\\.[A-Za-z]{2,})$".toRegex()
        return email.matches(emailRegex) && email.length <= 254
    }
    
    private fun isValidPassword(password: String): Boolean {
        return password.length >= PASSWORD_MIN_LENGTH && password.length <= 128
    }
    
    private fun generateSalt(): String {
        val salt = ByteArray(16)
        SecureRandom().nextBytes(salt)
        return Base64.encodeToString(salt, Base64.NO_WRAP)
    }
    
    private fun hashPassword(password: String, salt: String): String {
        val saltBytes = Base64.decode(salt, Base64.NO_WRAP)
        val digest = MessageDigest.getInstance("SHA-256")
        
        digest.update(saltBytes)
        val hash = digest.digest(password.toByteArray())
        
        return Base64.encodeToString(hash, Base64.NO_WRAP)
    }
    
    private fun verifyPassword(password: String, hash: String, salt: String): Boolean {
        return try {
            val computedHash = hashPassword(password, salt)
            computedHash == hash
        } catch (e: Exception) {
            false
        }
    }
    
    private fun generateSessionToken(): String {
        val token = ByteArray(SESSION_TOKEN_LENGTH)
        SecureRandom().nextBytes(token)
        return Base64.encodeToString(token, Base64.NO_WRAP)
    }
    
    private fun generateDeviceId(): String {
        val deviceInfo = StringBuilder()
        deviceInfo.append(android.os.Build.MODEL)
        deviceInfo.append(android.os.Build.MANUFACTURER)
        deviceInfo.append(android.os.Build.SERIAL ?: "unknown")
        deviceInfo.append(System.currentTimeMillis())
        
        val digest = MessageDigest.getInstance("SHA-256")
        val hash = digest.digest(deviceInfo.toString().toByteArray())
        return Base64.encodeToString(hash, Base64.NO_WRAP)
    }
    
    private fun getDeviceId(): String {
        return generateDeviceId() // In real implementation, this would be stored
    }
    
    private fun isBiometricAvailable(): Boolean {
        return getBiometricState().canAuthenticate
    }
    
    private fun setupBiometricKey(userId: Long): String? {
        return try {
            val keyAlias = "$BIOMETRIC_KEY_PREFIX$userId"
            SecurityUtils.createHardwareBackedKey()
            keyAlias
        } catch (e: Exception) {
            null
        }
    }
    
    // ===========================================
    // Flow-based Reactive Queries
    // ===========================================
    
    /**
     * Observes current user session
     */
    fun observeUserSession(sessionToken: String): Flow<SessionInfo?> {
        return userDao.getAllFlow().map { users ->
            users.find { 
                it.sessionToken == sessionToken && it.hasValidSession() 
            }?.let { user ->
                val timeUntilExpiry = user.sessionExpiresAt?.time?.minus(System.currentTimeMillis()) ?: 0
                SessionInfo(
                    user = user,
                    isActive = user.hasValidSession(),
                    expiresAt = user.sessionExpiresAt ?: Date(),
                    timeUntilExpiry = timeUntilExpiry,
                    canExtend = timeUntilExpiry > 0 && timeUntilExpiry < (2L * 60 * 60 * 1000)
                )
            }
        }
    }
    
    /**
     * Observes user by ID
     */
    fun observeUser(userId: Long): Flow<UserEntity?> {
        return userDao.getByIdFlow(userId)
    }
    
    /**
     * Observes all active users
     */
    fun observeActiveUsers(): Flow<List<UserEntity>> {
        return userDao.getActiveUsersFlow()
    }
}