package com.stockscanner.di

import android.content.Context
import android.content.SharedPreferences
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.stockscanner.preferences.ThemePreferenceStorage

@Module
@InstallIn(SingletonComponent::class)
object ThemeModule {

    private const val THEME_PREFS = "theme_prefs"

    @Provides
    @Singleton
    fun provideThemeSharedPreferences(@ApplicationContext context: Context): SharedPreferences =
        context.getSharedPreferences(THEME_PREFS, Context.MODE_PRIVATE)

    @Provides
    @Singleton
    fun provideThemePreferenceStorage(prefs: SharedPreferences): ThemePreferenceStorage =
        ThemePreferenceStorage(prefs)
}
