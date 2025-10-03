package com.stockscanner.di

import android.content.Context
import androidx.room.Room
import com.stockscanner.data.local.database.StockScannerDatabase
import com.stockscanner.data.local.SecureStorageManager
import com.stockscanner.data.local.dao.UserDao
import com.stockscanner.data.local.dao.ConfigurationDao
import com.stockscanner.data.local.dao.WatchlistItemDao
import com.stockscanner.data.local.dao.ScanResultDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton

/**
 * Test-only DI module providing in-memory Room database and required DAOs.
 * This satisfies repository constructor injection for JVM unit tests (Robolectric-backed).
 */
@Module
@InstallIn(SingletonComponent::class)
object TestAppModule {

    @Provides
    @Singleton
    fun provideInMemoryDb(
        @ApplicationContext context: Context,
        secureStorageManager: SecureStorageManager // kept to satisfy graph if referenced elsewhere
    ): StockScannerDatabase {
        return Room.inMemoryDatabaseBuilder(
            context,
            StockScannerDatabase::class.java
        )
            .allowMainThreadQueries() // acceptable for tests
            .build()
    }

    @Provides
    fun provideUserDao(db: StockScannerDatabase): UserDao = db.userDao()

    @Provides
    fun provideConfigurationDao(db: StockScannerDatabase): ConfigurationDao = db.configurationDao()

    @Provides
    fun provideWatchlistDao(db: StockScannerDatabase): WatchlistItemDao = db.watchlistItemDao()

    @Provides
    fun provideScanResultDao(db: StockScannerDatabase): ScanResultDao = db.scanResultDao()
}
