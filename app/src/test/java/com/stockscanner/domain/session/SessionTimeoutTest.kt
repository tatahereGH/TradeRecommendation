package com.stockscanner.domain.session

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Basic unit test skeleton for session timeout logic (T047).
 * Uses a very short override timeout to simulate expiry quickly.
 */
class SessionTimeoutTest {

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun sessionTimesOutAfterThreshold() = runBlocking {
        val sessionManager = SessionManager()
        sessionManager.start(timeoutOverrideMs = 200) // 200 ms for fast test
        sessionManager.recordActivity()
        // Wait > 200ms
        Thread.sleep(350)
        val timedOut = sessionManager.timedOut.first()
        assertTrue("Expected session to timeout", timedOut)
    }

    @Test
    fun activityPreventsTimeout() = runBlocking {
        val sessionManager = SessionManager()
        sessionManager.start(timeoutOverrideMs = 400)
        sessionManager.recordActivity()
        Thread.sleep(150)
        sessionManager.recordActivity()
        Thread.sleep(150)
        val timedOutEarly = sessionManager.timedOut.first()
        assertFalse("Session should not have timed out yet", timedOutEarly)
    }
}
