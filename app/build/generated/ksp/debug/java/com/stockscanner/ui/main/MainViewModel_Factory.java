package com.stockscanner.ui.main;

import com.stockscanner.data.repository.AuthenticationRepository;
import com.stockscanner.data.repository.ConfigurationRepository;
import com.stockscanner.data.repository.EmailRepository;
import com.stockscanner.data.repository.ScannerRepository;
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
public final class MainViewModel_Factory implements Factory<MainViewModel> {
  private final Provider<AuthenticationRepository> authRepositoryProvider;

  private final Provider<ConfigurationRepository> configRepositoryProvider;

  private final Provider<ScannerRepository> scannerRepositoryProvider;

  private final Provider<EmailRepository> emailRepositoryProvider;

  public MainViewModel_Factory(Provider<AuthenticationRepository> authRepositoryProvider,
      Provider<ConfigurationRepository> configRepositoryProvider,
      Provider<ScannerRepository> scannerRepositoryProvider,
      Provider<EmailRepository> emailRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.configRepositoryProvider = configRepositoryProvider;
    this.scannerRepositoryProvider = scannerRepositoryProvider;
    this.emailRepositoryProvider = emailRepositoryProvider;
  }

  @Override
  public MainViewModel get() {
    return newInstance(authRepositoryProvider.get(), configRepositoryProvider.get(), scannerRepositoryProvider.get(), emailRepositoryProvider.get());
  }

  public static MainViewModel_Factory create(
      Provider<AuthenticationRepository> authRepositoryProvider,
      Provider<ConfigurationRepository> configRepositoryProvider,
      Provider<ScannerRepository> scannerRepositoryProvider,
      Provider<EmailRepository> emailRepositoryProvider) {
    return new MainViewModel_Factory(authRepositoryProvider, configRepositoryProvider, scannerRepositoryProvider, emailRepositoryProvider);
  }

  public static MainViewModel newInstance(AuthenticationRepository authRepository,
      ConfigurationRepository configRepository, ScannerRepository scannerRepository,
      EmailRepository emailRepository) {
    return new MainViewModel(authRepository, configRepository, scannerRepository, emailRepository);
  }
}
