package com.stockscanner.preferences;

import android.content.SharedPreferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class ThemePreferenceStorage_Factory implements Factory<ThemePreferenceStorage> {
  private final Provider<SharedPreferences> prefsProvider;

  public ThemePreferenceStorage_Factory(Provider<SharedPreferences> prefsProvider) {
    this.prefsProvider = prefsProvider;
  }

  @Override
  public ThemePreferenceStorage get() {
    return newInstance(prefsProvider.get());
  }

  public static ThemePreferenceStorage_Factory create(Provider<SharedPreferences> prefsProvider) {
    return new ThemePreferenceStorage_Factory(prefsProvider);
  }

  public static ThemePreferenceStorage newInstance(SharedPreferences prefs) {
    return new ThemePreferenceStorage(prefs);
  }
}
