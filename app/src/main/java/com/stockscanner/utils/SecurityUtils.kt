package com.stockscanner.utils

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys
import java.security.KeyStore
import java.security.SecureRandom
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import android.util.Base64

/**
 * Security utilities for database encryption and key management.
 * 
 * Provides hardware-backed security for database passphrases using
 * Android Keystore and EncryptedSharedPreferences.
 * 
 * Constitutional Requirements:
 * - Hardware-backed encryption for sensitive data
 * - Secure key generation and storage
 * - No hardcoded credentials or keys
 */
object SecurityUtils {
    
    private const val KEYSTORE_ALIAS = "StockScannerDatabaseKey"
    private const val PREFS_FILENAME = "stock_scanner_secure_prefs"
    private const val DATABASE_PASSPHRASE_KEY = "database_passphrase"
    private const val PASSPHRASE_LENGTH = 32 // 256 bits
    
    /**
     * Gets the database encryption passphrase, creating one if needed
     */
    fun getDatabasePassphrase(context: Context): String {
        return try {
            val encryptedPrefs = getEncryptedSharedPreferences(context)
            
            // Try to get existing passphrase
            var passphrase = encryptedPrefs.getString(DATABASE_PASSPHRASE_KEY, null)
            
            if (passphrase == null) {
                // Generate new passphrase
                passphrase = generateSecurePassphrase()
                
                // Store it securely
                encryptedPrefs.edit()
                    .putString(DATABASE_PASSPHRASE_KEY, passphrase)
                    .apply()
            }
            
            passphrase
        } catch (e: Exception) {
            // Fallback to device-specific passphrase if secure storage fails
            generateDeviceSpecificPassphrase(context)
        }
    }
    
    /**
     * Generates a cryptographically secure random passphrase
     */
    private fun generateSecurePassphrase(): String {
        val random = SecureRandom()
        val bytes = ByteArray(PASSPHRASE_LENGTH)
        random.nextBytes(bytes)
        return Base64.encodeToString(bytes, Base64.NO_WRAP)
    }
    
    /**
     * Creates device-specific passphrase as fallback
     */
    private fun generateDeviceSpecificPassphrase(context: Context): String {
        val deviceInfo = StringBuilder()
        
        // Use device-specific information
        deviceInfo.append(android.os.Build.SERIAL ?: "unknown")
        deviceInfo.append(android.os.Build.MODEL)
        deviceInfo.append(android.os.Build.MANUFACTURER)
        deviceInfo.append(context.packageName)
        
        // Hash the device info for consistent passphrase
        val digest = java.security.MessageDigest.getInstance("SHA-256")
        val hash = digest.digest(deviceInfo.toString().toByteArray())
        return Base64.encodeToString(hash, Base64.NO_WRAP)
    }
    
    /**
     * Gets encrypted shared preferences for secure storage
     */
    private fun getEncryptedSharedPreferences(context: Context): android.content.SharedPreferences {
        val masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)
        
        return EncryptedSharedPreferences.create(
            PREFS_FILENAME,
            masterKeyAlias,
            context,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }
    
    /**
     * Rotates the database passphrase (for maintenance)
     */
    fun rotateDatabasePassphrase(context: Context): String {
        val newPassphrase = generateSecurePassphrase()
        
        try {
            val encryptedPrefs = getEncryptedSharedPreferences(context)
            encryptedPrefs.edit()
                .putString(DATABASE_PASSPHRASE_KEY, newPassphrase)
                .apply()
        } catch (e: Exception) {
            // If rotation fails, return current passphrase
            return getDatabasePassphrase(context)
        }
        
        return newPassphrase
    }
    
    /**
     * Validates that the current passphrase is accessible
     */
    fun validatePassphraseAccess(context: Context): Boolean {
        return try {
            val passphrase = getDatabasePassphrase(context)
            passphrase.isNotEmpty() && passphrase.length >= 16
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Clears stored passphrase (for security reset)
     */
    fun clearStoredPassphrase(context: Context): Boolean {
        return try {
            val encryptedPrefs = getEncryptedSharedPreferences(context)
            encryptedPrefs.edit()
                .remove(DATABASE_PASSPHRASE_KEY)
                .apply()
            true
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Creates hardware-backed secret key for additional encryption
     */
    fun createHardwareBackedKey(): SecretKey? {
        return try {
            val keyGenerator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
            
            val keyGenParameterSpec = KeyGenParameterSpec.Builder(
                KEYSTORE_ALIAS,
                KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
            )
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(256)
                .setUserAuthenticationRequired(false) // Set to true for biometric protection
                .build()
            
            keyGenerator.init(keyGenParameterSpec)
            keyGenerator.generateKey()
        } catch (e: Exception) {
            null
        }
    }
    
    /**
     * Gets existing hardware-backed key
     */
    fun getHardwareBackedKey(): SecretKey? {
        return try {
            val keyStore = KeyStore.getInstance("AndroidKeyStore")
            keyStore.load(null)
            
            if (keyStore.containsAlias(KEYSTORE_ALIAS)) {
                keyStore.getKey(KEYSTORE_ALIAS, null) as SecretKey
            } else {
                createHardwareBackedKey()
            }
        } catch (e: Exception) {
            null
        }
    }
}