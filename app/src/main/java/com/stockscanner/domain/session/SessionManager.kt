package com.stockscanner.domain.session

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import java.util.concurrent.atomic.AtomicLong
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Tracks user inactivity and emits timeout events after the configured threshold (default 30 minutes).
 * FR-030: Session timeout enforcement.
 */
@Singleton
class SessionManager @Inject constructor() {

    companion object {
        private const val DEFAULT_TIMEOUT_MS = 30L * 60L * 1000L // 30 minutes
        private const val CHECK_INTERVAL_MS = 30_000L // 30s granularity
    }

    private val scope = CoroutineScope(Dispatchers.Default)
    private val lastActivityTime = AtomicLong(System.currentTimeMillis())
    private var monitorJob: Job? = null

    private val _timedOut = MutableStateFlow(false)
    val timedOut: StateFlow<Boolean> = _timedOut

    private val _remainingMs = MutableStateFlow(DEFAULT_TIMEOUT_MS)
    val remainingMs: StateFlow<Long> = _remainingMs

    private var timeoutMs: Long = DEFAULT_TIMEOUT_MS

    fun recordActivity() {
        lastActivityTime.set(System.currentTimeMillis())
        if (_timedOut.value) {
            _timedOut.value = false
        }
    }

    fun start(timeoutOverrideMs: Long? = null) {
        timeoutOverrideMs?.let { timeoutMs = it }
        if (monitorJob?.isActive == true) return
        monitorJob = scope.launch {
            // Adaptive interval: if the timeout is shorter than the default check interval
            // we poll more frequently (half the timeout or minimum 50ms) to support
            // very small test overrides while keeping production polling coarse.
            val effectiveInterval = if (timeoutMs < CHECK_INTERVAL_MS) {
                (timeoutMs / 2).coerceAtLeast(50L)
            } else {
                CHECK_INTERVAL_MS
            }
            while (true) {
                val elapsed = System.currentTimeMillis() - lastActivityTime.get()
                val remaining = timeoutMs - elapsed
                _remainingMs.value = if (remaining > 0) remaining else 0
                if (remaining <= 0 && !_timedOut.value) {
                    _timedOut.value = true
                }
                delay(effectiveInterval)
            }
        }
    }

    fun stop() {
        monitorJob?.cancel()
        monitorJob = null
    }

    fun reset() {
        recordActivity()
        _timedOut.value = false
    }
}
