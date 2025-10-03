package com.stockscanner.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class ThemeModule_ProvideThemeSharedPreferencesFactory implements Factory<SharedPreferences> {
  private final Provider<Context> contextProvider;

  public ThemeModule_ProvideThemeSharedPreferencesFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public SharedPreferences get() {
    return provideThemeSharedPreferences(contextProvider.get());
  }

  public static ThemeModule_ProvideThemeSharedPreferencesFactory create(
      Provider<Context> contextProvider) {
    return new ThemeModule_ProvideThemeSharedPreferencesFactory(contextProvider);
  }

  public static SharedPreferences provideThemeSharedPreferences(Context context) {
    return Preconditions.checkNotNullFromProvides(ThemeModule.INSTANCE.provideThemeSharedPreferences(context));
  }
}
