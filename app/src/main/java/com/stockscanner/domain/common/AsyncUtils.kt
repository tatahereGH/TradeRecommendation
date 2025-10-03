package com.stockscanner.domain.common

import android.content.Context
import androidx.lifecycle.*
import androidx.work.*
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.CoroutineContext

/**
 * Centralized asynchronous utilities for Android-compliant operations.
 * Implements proper lifecycle awareness and background processing patterns.
 * 
 * Features:
 * - Lifecycle-aware coroutines with proper cancellation
 * - WorkManager integration for background tasks
 * - Flow-based reactive operations
 * - Error handling with retry mechanisms
 * - Performance monitoring and timeout handling
 */
@Singleton
class AsyncUtils @Inject constructor(
    private val context: Context
) {
    
    /**
     * Creates a lifecycle-aware coroutine scope that automatically cancels
     * when the lifecycle owner is destroyed
     */
    fun createLifecycleScope(lifecycleOwner: LifecycleOwner): CoroutineScope {
        return lifecycleOwner.lifecycleScope
    }
    
    /**
     * Executes a suspend function with proper error handling and timeout
     */
    suspend fun <T> executeWithTimeout(
        timeoutMs: Long = DEFAULT_TIMEOUT_MS,
        block: suspend CoroutineScope.() -> T
    ): Result<T> {
        return try {
            withTimeout(timeoutMs) {
                Result.success(block())
            }
        } catch (e: TimeoutCancellationException) {
            Result.failure(AsyncException.TimeoutException("Operation timed out after ${timeoutMs}ms"))
        } catch (e: CancellationException) {
            Result.failure(AsyncException.CancelledException("Operation was cancelled"))
        } catch (e: Exception) {
            Result.failure(AsyncException.ExecutionException("Operation failed", e))
        }
    }
    
    /**
     * Executes a flow with retry logic and proper error handling
     */
    fun <T> executeFlowWithRetry(
        maxRetries: Int = DEFAULT_MAX_RETRIES,
        delayMs: Long = DEFAULT_RETRY_DELAY_MS,
        flow: () -> Flow<T>
    ): Flow<Result<T>> {
        return flow()
            .map { Result.success(it) }
            .retry(maxRetries.toLong()) { cause ->
                delay(delayMs)
                cause !is AsyncException.CancelledException
            }
            .catch { e ->
                emit(Result.failure(e))
            }
    }
    
    /**
     * Schedules periodic background work using WorkManager
     */
    fun schedulePeriodicWork(
        workName: String,
        workClass: Class<out ListenableWorker>,
        repeatIntervalHours: Long = 24,
        constraints: Constraints = getDefaultConstraints()
    ): Operation {
        val workRequest = PeriodicWorkRequestBuilder<ListenableWorker>(
            repeatIntervalHours,
            TimeUnit.HOURS
        )
            .setConstraints(constraints)
            .addTag(workName)
            .build()
            
        return WorkManager.getInstance(context)
            .enqueueUniquePeriodicWork(
                workName,
                ExistingPeriodicWorkPolicy.KEEP,
                workRequest
            )
    }
    
    /**
     * Schedules one-time background work with optional delay
     */
    fun scheduleOneTimeWork(
        workName: String,
        workClass: Class<out ListenableWorker>,
        delaySeconds: Long = 0,
        constraints: Constraints = getDefaultConstraints(),
        inputData: Data = Data.EMPTY
    ): Operation {
        val workRequest = OneTimeWorkRequestBuilder<ListenableWorker>()
            .setInitialDelay(delaySeconds, TimeUnit.SECONDS)
            .setConstraints(constraints)
            .setInputData(inputData)
            .addTag(workName)
            .build()
            
        return WorkManager.getInstance(context)
            .enqueueUniqueWork(
                workName,
                ExistingWorkPolicy.REPLACE,
                workRequest
            )
    }
    
    /**
     * Cancels all work with the specified tag
     */
    fun cancelWork(workName: String): Operation {
        return WorkManager.getInstance(context)
            .cancelUniqueWork(workName)
    }
    
    /**
     * Observes work status as a Flow
     */
    fun observeWorkStatus(workName: String): Flow<WorkInfo.State> {
        return WorkManager.getInstance(context)
            .getWorkInfosForUniqueWorkLiveData(workName)
            .asFlow()
            .map { workInfos ->
                workInfos.firstOrNull()?.state ?: WorkInfo.State.CANCELLED
            }
            .distinctUntilChanged()
    }
    
    /**
     * Creates a cold Flow that emits progress updates
     */
    fun <T> createProgressFlow(
        operation: suspend (ProgressCallback) -> T
    ): Flow<ProgressUpdate<T>> {
        return flow {
            val progressCallback = object : ProgressCallback {
                override suspend fun updateProgress(percentage: Int, message: String) {
                    emit(ProgressUpdate.Progress(percentage, message))
                }
            }
            
            try {
                emit(ProgressUpdate.Loading)
                val result = operation(progressCallback)
                emit(ProgressUpdate.Success(result))
            } catch (e: Exception) {
                emit(ProgressUpdate.Error(e))
            }
        }.flowOn(Dispatchers.IO)
    }
    
    /**
     * Debounces a Flow to prevent excessive emissions
     */
    fun <T> Flow<T>.debounceLatest(timeoutMs: Long = DEFAULT_DEBOUNCE_MS): Flow<T> {
        return debounce(timeoutMs).distinctUntilChanged()
    }
    
    /**
     * Converts a callback-based API to a suspend function
     */
    suspend fun <T> awaitCallback(
        timeoutMs: Long = DEFAULT_TIMEOUT_MS,
        block: (callback: (Result<T>) -> Unit) -> Unit
    ): T {
        return withTimeout(timeoutMs) {
            suspendCancellableCoroutine { continuation ->
                block { result ->
                    continuation.resumeWith(result)
                }
            }
        }
    }
    
    /**
     * Executes multiple operations concurrently and combines results
     */
    suspend fun <T> executeParallel(
        operations: List<suspend () -> T>,
        maxConcurrency: Int = DEFAULT_MAX_CONCURRENCY
    ): List<Result<T>> {
        return withContext(Dispatchers.IO) {
            operations.map { operation ->
                async {
                    try {
                        Result.success(operation())
                    } catch (e: Exception) {
                        Result.failure(e)
                    }
                }
            }.awaitAll()
        }
    }
    
    /**
     * Creates default constraints for background work
     */
    private fun getDefaultConstraints(): Constraints {
        return Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .setRequiresBatteryNotLow(true)
            .setRequiresStorageNotLow(true)
            .build()
    }
    
    companion object {
        private const val DEFAULT_TIMEOUT_MS = 30_000L
        private const val DEFAULT_MAX_RETRIES = 3
        private const val DEFAULT_RETRY_DELAY_MS = 1_000L
        private const val DEFAULT_DEBOUNCE_MS = 300L
        private const val DEFAULT_MAX_CONCURRENCY = 4
    }
}

/**
 * Progress callback interface for long-running operations
 */
interface ProgressCallback {
    suspend fun updateProgress(percentage: Int, message: String = "")
}

/**
 * Sealed class representing progress updates
 */
sealed class ProgressUpdate<out T> {
    object Loading : ProgressUpdate<Nothing>()
    data class Progress(val percentage: Int, val message: String) : ProgressUpdate<Nothing>()
    data class Success<T>(val data: T) : ProgressUpdate<T>()
    data class Error(val exception: Throwable) : ProgressUpdate<Nothing>()
}

/**
 * Custom exceptions for async operations
 */
sealed class AsyncException(message: String, cause: Throwable? = null) : Exception(message, cause) {
    class TimeoutException(message: String) : AsyncException(message)
    class CancelledException(message: String) : AsyncException(message)
    class ExecutionException(message: String, cause: Throwable) : AsyncException(message, cause)
    class NetworkException(message: String) : AsyncException(message)
    class RateLimitException(message: String, val retryAfterMs: Long) : AsyncException(message)
}

/**
 * Extension functions for common async patterns
 */

/**
 * Safely collects a Flow with lifecycle awareness
 */
suspend fun <T> Flow<T>.safeCollect(
    lifecycleOwner: LifecycleOwner,
    minState: Lifecycle.State = Lifecycle.State.STARTED,
    collector: FlowCollector<T>
) {
    lifecycleOwner.repeatOnLifecycle(minState) {
        collect(collector)
    }
}

/**
 * Maps a Flow with error handling
 */
fun <T, R> Flow<T>.mapWithErrorHandling(
    transform: suspend (T) -> R
): Flow<Result<R>> {
    return map { value ->
        try {
            Result.success(transform(value))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

/**
 * Combines multiple Flows with proper error handling
 */
fun <T1, T2, R> Flow<T1>.combineWithErrorHandling(
    other: Flow<T2>,
    transform: suspend (T1, T2) -> R
): Flow<Result<R>> {
    return combine(other) { value1, value2 ->
        try {
            Result.success(transform(value1, value2))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

/**
 * WorkManager base worker with common functionality
 */
abstract class BaseWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {
    
    protected suspend fun updateProgress(percentage: Int, message: String = "") {
        setProgress(
            Data.Builder()
                .putInt(PROGRESS_PERCENTAGE, percentage)
                .putString(PROGRESS_MESSAGE, message)
                .build()
        )
    }
    
    protected suspend fun handleError(error: Throwable): Result {
        return when (error) {
            is AsyncException.NetworkException -> Result.retry()
            is AsyncException.RateLimitException -> {
                // Schedule retry after rate limit expires
                Result.retry()
            }
            else -> Result.failure()
        }
    }
    
    companion object {
        const val PROGRESS_PERCENTAGE = "progress_percentage"
        const val PROGRESS_MESSAGE = "progress_message"
    }
}