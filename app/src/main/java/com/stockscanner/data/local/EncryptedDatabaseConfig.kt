package com.stockscanner.data.local

import android.content.Context
import com.stockscanner.data.local.database.StockScannerDatabase
import com.stockscanner.data.local.dao.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module providing the encrypted Room database (SQLCipher) and required DAOs.
 *
 * NOTE: Removed duplicate StockScannerDatabase definition that conflicted with the
 * canonical implementation in package com.stockscanner.data.local.database. This
 * resolves missing Dagger bindings seen in unit tests.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): StockScannerDatabase =
        StockScannerDatabase.getDatabase(context)

    @Provides
    fun provideUserDao(db: StockScannerDatabase): UserDao = db.userDao()
}