package com.stockscanner.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stockscanner.data.repository.AuthenticationRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class BiometricSetupEvent {
    data class ShowMessage(val message: String): BiometricSetupEvent()
    object EnrollmentComplete: BiometricSetupEvent()
}

/**
 * ViewModel coordinating enabling/disabling biometric auth for a user.
 */
class BiometricSetupViewModel @Inject constructor(
    private val authRepository: AuthenticationRepository
): ViewModel() {

    private val _uiEvents = Channel<BiometricSetupEvent>(Channel.BUFFERED)
    val uiEvents: Flow<BiometricSetupEvent> = _uiEvents.receiveAsFlow()

    fun enableBiometrics(userId: Long) {
        viewModelScope.launch {
            val success = authRepository.enableBiometricAuth(userId)
            if (success) {
                _uiEvents.send(BiometricSetupEvent.EnrollmentComplete)
            } else {
                _uiEvents.send(BiometricSetupEvent.ShowMessage("Failed to enable biometrics"))
            }
        }
    }

    fun disableBiometrics(userId: Long) {
        viewModelScope.launch {
            val success = authRepository.disableBiometricAuth(userId)
            if (success) {
                _uiEvents.send(BiometricSetupEvent.ShowMessage("Biometrics disabled"))
            } else {
                _uiEvents.send(BiometricSetupEvent.ShowMessage("Failed to disable biometrics"))
            }
        }
    }
}
