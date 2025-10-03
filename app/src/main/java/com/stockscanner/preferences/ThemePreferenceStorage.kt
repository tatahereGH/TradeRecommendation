package com.stockscanner.preferences

import android.content.SharedPreferences
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Stores user preference for enabling Material You dynamic colors (Android 12+).
 * Security: Non-sensitive flag, stored in SharedPreferences (no PII). Simplicity-first.
 */
@Singleton
class ThemePreferenceStorage @Inject constructor(
    private val prefs: SharedPreferences
) {
    companion object {
        private const val KEY_DYNAMIC_COLOR = "dynamic_color_enabled"
        private const val DEFAULT_DYNAMIC_COLOR = true
    }

    fun isDynamicColorEnabled(): Boolean =
        prefs.getBoolean(KEY_DYNAMIC_COLOR, DEFAULT_DYNAMIC_COLOR)

    fun setDynamicColorEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DYNAMIC_COLOR, enabled).apply()
    }
}
