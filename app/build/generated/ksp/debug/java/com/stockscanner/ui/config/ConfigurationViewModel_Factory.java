package com.stockscanner.ui.config;

import com.stockscanner.data.repository.ConfigurationRepository;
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
public final class ConfigurationViewModel_Factory implements Factory<ConfigurationViewModel> {
  private final Provider<ConfigurationRepository> configRepositoryProvider;

  public ConfigurationViewModel_Factory(
      Provider<ConfigurationRepository> configRepositoryProvider) {
    this.configRepositoryProvider = configRepositoryProvider;
  }

  @Override
  public ConfigurationViewModel get() {
    return newInstance(configRepositoryProvider.get());
  }

  public static ConfigurationViewModel_Factory create(
      Provider<ConfigurationRepository> configRepositoryProvider) {
    return new ConfigurationViewModel_Factory(configRepositoryProvider);
  }

  public static ConfigurationViewModel newInstance(ConfigurationRepository configRepository) {
    return new ConfigurationViewModel(configRepository);
  }
}
