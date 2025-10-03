package com.stockscanner.data.repository;

import android.content.Context;
import com.stockscanner.data.local.SecureStorageManager;
import com.stockscanner.data.local.database.StockScannerDatabase;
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
public final class ConfigurationRepository_Factory implements Factory<ConfigurationRepository> {
  private final Provider<Context> contextProvider;

  private final Provider<StockScannerDatabase> databaseProvider;

  private final Provider<SecureStorageManager> secureStorageManagerProvider;

  public ConfigurationRepository_Factory(Provider<Context> contextProvider,
      Provider<StockScannerDatabase> databaseProvider,
      Provider<SecureStorageManager> secureStorageManagerProvider) {
    this.contextProvider = contextProvider;
    this.databaseProvider = databaseProvider;
    this.secureStorageManagerProvider = secureStorageManagerProvider;
  }

  @Override
  public ConfigurationRepository get() {
    return newInstance(contextProvider.get(), databaseProvider.get(), secureStorageManagerProvider.get());
  }

  public static ConfigurationRepository_Factory create(Provider<Context> contextProvider,
      Provider<StockScannerDatabase> databaseProvider,
      Provider<SecureStorageManager> secureStorageManagerProvider) {
    return new ConfigurationRepository_Factory(contextProvider, databaseProvider, secureStorageManagerProvider);
  }

  public static ConfigurationRepository newInstance(Context context, StockScannerDatabase database,
      SecureStorageManager secureStorageManager) {
    return new ConfigurationRepository(context, database, secureStorageManager);
  }
}
