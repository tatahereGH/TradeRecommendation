package com.stockscanner;

import com.stockscanner.preferences.ThemePreferenceStorage;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<ThemePreferenceStorage> themePrefsProvider;

  public MainActivity_MembersInjector(Provider<ThemePreferenceStorage> themePrefsProvider) {
    this.themePrefsProvider = themePrefsProvider;
  }

  public static MembersInjector<MainActivity> create(
      Provider<ThemePreferenceStorage> themePrefsProvider) {
    return new MainActivity_MembersInjector(themePrefsProvider);
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectThemePrefs(instance, themePrefsProvider.get());
  }

  @InjectedFieldSignature("com.stockscanner.MainActivity.themePrefs")
  public static void injectThemePrefs(MainActivity instance, ThemePreferenceStorage themePrefs) {
    instance.themePrefs = themePrefs;
  }
}
