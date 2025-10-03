package com.stockscanner.data.repository;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class EmailRepository_Factory implements Factory<EmailRepository> {
  private final Provider<Context> contextProvider;

  private final Provider<ConfigurationRepository> configurationRepositoryProvider;

  public EmailRepository_Factory(Provider<Context> contextProvider,
      Provider<ConfigurationRepository> configurationRepositoryProvider) {
    this.contextProvider = contextProvider;
    this.configurationRepositoryProvider = configurationRepositoryProvider;
  }

  @Override
  public EmailRepository get() {
    return newInstance(contextProvider.get(), configurationRepositoryProvider.get());
  }

  public static EmailRepository_Factory create(Provider<Context> contextProvider,
      Provider<ConfigurationRepository> configurationRepositoryProvider) {
    return new EmailRepository_Factory(contextProvider, configurationRepositoryProvider);
  }

  public static EmailRepository newInstance(Context context,
      ConfigurationRepository configurationRepository) {
    return new EmailRepository(context, configurationRepository);
  }
}
