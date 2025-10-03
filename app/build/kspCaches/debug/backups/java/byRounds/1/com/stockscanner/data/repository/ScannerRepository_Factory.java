package com.stockscanner.data.repository;

import android.content.Context;
import com.stockscanner.data.local.database.StockScannerDatabase;
import com.stockscanner.data.remote.MarketDataService;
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
public final class ScannerRepository_Factory implements Factory<ScannerRepository> {
  private final Provider<Context> contextProvider;

  private final Provider<StockScannerDatabase> databaseProvider;

  private final Provider<MarketDataService> marketDataServiceProvider;

  private final Provider<ConfigurationRepository> configurationRepositoryProvider;

  public ScannerRepository_Factory(Provider<Context> contextProvider,
      Provider<StockScannerDatabase> databaseProvider,
      Provider<MarketDataService> marketDataServiceProvider,
      Provider<ConfigurationRepository> configurationRepositoryProvider) {
    this.contextProvider = contextProvider;
    this.databaseProvider = databaseProvider;
    this.marketDataServiceProvider = marketDataServiceProvider;
    this.configurationRepositoryProvider = configurationRepositoryProvider;
  }

  @Override
  public ScannerRepository get() {
    return newInstance(contextProvider.get(), databaseProvider.get(), marketDataServiceProvider.get(), configurationRepositoryProvider.get());
  }

  public static ScannerRepository_Factory create(Provider<Context> contextProvider,
      Provider<StockScannerDatabase> databaseProvider,
      Provider<MarketDataService> marketDataServiceProvider,
      Provider<ConfigurationRepository> configurationRepositoryProvider) {
    return new ScannerRepository_Factory(contextProvider, databaseProvider, marketDataServiceProvider, configurationRepositoryProvider);
  }

  public static ScannerRepository newInstance(Context context, StockScannerDatabase database,
      MarketDataService marketDataService, ConfigurationRepository configurationRepository) {
    return new ScannerRepository(context, database, marketDataService, configurationRepository);
  }
}
