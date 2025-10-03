package com.stockscanner.ui.main

import com.stockscanner.data.local.entity.ScanResultEntity

/**
 * UI state for the Main screen
 */
data class MainUiState(
    val userId: Long? = null,
    val hasConfiguration: Boolean = false,
    val isScanRunning: Boolean = false,
    val isLoading: Boolean = false,
    val statusMessage: String = "",
    val scanResults: List<ScanResultEntity> = emptyList(),
    val error: String? = null,
    val successMessage: String? = null
)

/**
 * Navigation events from MainViewModel
 */
sealed class NavigationEvent {
    object NavigateToLogin : NavigationEvent()
    object NavigateToConfiguration : NavigationEvent()
    data class ShowScanResultDetails(val scanResult: ScanResultEntity) : NavigationEvent()
}