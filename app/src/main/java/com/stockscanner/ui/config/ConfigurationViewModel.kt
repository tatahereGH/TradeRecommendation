package com.stockscanner.ui.config

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stockscanner.data.local.entity.ConfigurationEntity
import com.stockscanner.data.repository.ConfigurationRepository
import com.stockscanner.domain.model.ValidationResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Configuration screen
 */
@HiltViewModel
class ConfigurationViewModel @Inject constructor(
    private val configRepository: ConfigurationRepository
) : ViewModel() {
    
    // UI State
    private val _uiState = MutableStateFlow(ConfigurationState())
    val uiState: StateFlow<ConfigurationState> = _uiState.asStateFlow()
    
    init { loadConfiguration() }
    
    /**
     * Loads existing configuration if available
     */
    fun loadConfiguration() {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true)

                // For MVP we use a placeholder user id until auth wiring is complete
                val userId = getUserIdPlaceholder()
                val config = configRepository.getConfiguration(userId)

                if (config != null) {
                    // Load watchlist tickers and email configuration separately
                    val watchlist = config.id?.let { configRepository.getWatchlistTickers(it) } ?: emptyList()
                    val emailConfig = config.id?.let { configRepository.getEmailConfiguration(it) }
                    _uiState.value = _uiState.value.copy(
                        tickers = watchlist.joinToString(", "),
                        emailAddress = emailConfig?.emailAddress ?: config.email,
                        isLoading = false,
                        hasExistingConfig = true,
                        configurationId = config.id
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        hasExistingConfig = false
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to load configuration: ${e.message}"
                )
            }
        }
    }
    
    /**
     * Updates the tickers field
     */
    fun updateTickers(tickers: String) {
        _uiState.value = _uiState.value.copy(
            tickers = tickers,
            tickersError = null
        )
    }
    
    /**
     * Updates the email address field
     */
    fun updateEmailAddress(email: String) {
        _uiState.value = _uiState.value.copy(
            emailAddress = email,
            emailError = null
        )
    }
    
    /**
     * Updates the SMTP server field
     */
    // SMTP fields removed for minimal MVP
    
    /**
     * Validates input and saves configuration
     */
    fun saveConfiguration() {
        val currentState = _uiState.value
        val tickersValidation = validateTickers(currentState.tickers)
        val emailValidation = validateEmail(currentState.emailAddress)

        _uiState.value = currentState.copy(
            tickersError = tickersValidation.errorMessage,
            emailError = emailValidation.errorMessage
        )

        if (tickersValidation.isValid && emailValidation.isValid) {
            performSave(_uiState.value)
        }
    }
    
    /**
     * Performs the actual save operation
     */
    private fun performSave(state: ConfigurationState) {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isSaving = true, error = null)

                val userId = getUserIdPlaceholder()
                // Ensure configuration exists
                val existingConfig = configRepository.getConfiguration(userId)
                    ?: run {
                        // create default if missing
                        val newId = configRepository.createConfiguration(userId)
                        configRepository.getConfiguration(userId)
                    }

                val configId = existingConfig?.id
                if (configId == null) {
                    _uiState.value = _uiState.value.copy(isSaving = false, error = "Unable to obtain configuration id")
                    return@launch
                }

                // Update email configuration (encrypted)
                val emailOk = configRepository.setEmailConfiguration(
                    configId,
                    state.emailAddress
                )

                // Update watchlist
                val tickerList = state.tickers.split(',')
                    .map { it.trim().uppercase() }
                    .filter { it.isNotBlank() }
                val watchlistOk = configRepository.updateWatchlist(configId, tickerList)

                // Update core configuration entity (only email field really changes here)
                val updatedEntity = existingConfig.copy(
                    email = state.emailAddress,
                    lastModified = java.util.Date()
                )
                val configOk = configRepository.updateConfiguration(updatedEntity)

                val success = emailOk && watchlistOk && configOk
                _uiState.value = _uiState.value.copy(
                    isSaving = false,
                    saveSuccess = success,
                    hasExistingConfig = true,
                    configurationId = configId,
                    error = if (!success) "Failed to save configuration" else null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isSaving = false,
                    error = "Error saving configuration: ${e.message}"
                )
            }
        }
    }
    
    /**
     * Clears any error messages
     */
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
    
    /**
     * Clears save success state
     */
    fun clearSaveSuccess() {
        _uiState.value = _uiState.value.copy(saveSuccess = false)
    }
    
    // ===========================================
    // Validation Methods
    // ===========================================
    
    private fun validateTickers(tickers: String): ValidationResult {
        if (tickers.isBlank()) {
            return ValidationResult(false, "Please enter at least one stock ticker")
        }
        
        val tickerList = tickers.split(",").map { it.trim().uppercase() }.filter { it.isNotBlank() }
        
        if (tickerList.isEmpty()) {
            return ValidationResult(false, "Please enter valid stock tickers")
        }
        
        if (tickerList.size > 50) {
            return ValidationResult(false, "Maximum 50 tickers allowed")
        }
        
        // Validate each ticker format (basic validation)
        val invalidTickers = tickerList.filter { ticker ->
            !ticker.matches(Regex("^[A-Z]{1,5}$"))
        }
        
        if (invalidTickers.isNotEmpty()) {
            return ValidationResult(false, "Invalid ticker format: ${invalidTickers.joinToString(", ")}")
        }
        
        return ValidationResult(true, null)
    }
    
    private fun validateEmail(email: String): ValidationResult {
        if (email.isBlank()) {
            return ValidationResult(false, "Email address is required")
        }
        
        val emailRegex = "^[A-Za-z0-9+_.-]+@([A-Za-z0-9.-]+\\.[A-Za-z]{2,})$".toRegex()
        
        if (!email.matches(emailRegex)) {
            return ValidationResult(false, "Please enter a valid email address")
        }
        
        return ValidationResult(true, null)
    }
    
    // Removed SMTP validations for MVP

    private fun getUserIdPlaceholder(): String = "demo-user"
}

/**
 * Data class representing the configuration screen state
 */
data class ConfigurationState(
    val tickers: String = "",
    val emailAddress: String = "",
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val saveSuccess: Boolean = false,
    val hasExistingConfig: Boolean = false,
    val configurationId: Long? = null,
    val error: String? = null,
    val tickersError: String? = null,
    val emailError: String? = null
)