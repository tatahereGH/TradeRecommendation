package com.stockscanner.di;

import android.content.SharedPreferences;
import com.stockscanner.preferences.ThemePreferenceStorage;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class ThemeModule_ProvideThemePreferenceStorageFactory implements Factory<ThemePreferenceStorage> {
  private final Provider<SharedPreferences> prefsProvider;

  public ThemeModule_ProvideThemePreferenceStorageFactory(
      Provider<SharedPreferences> prefsProvider) {
    this.prefsProvider = prefsProvider;
  }

  @Override
  public ThemePreferenceStorage get() {
    return provideThemePreferenceStorage(prefsProvider.get());
  }

  public static ThemeModule_ProvideThemePreferenceStorageFactory create(
      Provider<SharedPreferences> prefsProvider) {
    return new ThemeModule_ProvideThemePreferenceStorageFactory(prefsProvider);
  }

  public static ThemePreferenceStorage provideThemePreferenceStorage(SharedPreferences prefs) {
    return Preconditions.checkNotNullFromProvides(ThemeModule.INSTANCE.provideThemePreferenceStorage(prefs));
  }
}
