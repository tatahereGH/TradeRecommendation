package com.stockscanner.ui.auth;

import com.stockscanner.data.repository.AuthenticationRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class BiometricSetupViewModel_Factory implements Factory<BiometricSetupViewModel> {
  private final Provider<AuthenticationRepository> authRepositoryProvider;

  public BiometricSetupViewModel_Factory(
      Provider<AuthenticationRepository> authRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public BiometricSetupViewModel get() {
    return newInstance(authRepositoryProvider.get());
  }

  public static BiometricSetupViewModel_Factory create(
      Provider<AuthenticationRepository> authRepositoryProvider) {
    return new BiometricSetupViewModel_Factory(authRepositoryProvider);
  }

  public static BiometricSetupViewModel newInstance(AuthenticationRepository authRepository) {
    return new BiometricSetupViewModel(authRepository);
  }
}
