package com.stockscanner.di;

import com.stockscanner.data.local.dao.ConfigurationDao;
import com.stockscanner.data.local.database.StockScannerDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class TestAppModule_ProvideConfigurationDaoFactory implements Factory<ConfigurationDao> {
  private final Provider<StockScannerDatabase> dbProvider;

  public TestAppModule_ProvideConfigurationDaoFactory(Provider<StockScannerDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ConfigurationDao get() {
    return provideConfigurationDao(dbProvider.get());
  }

  public static TestAppModule_ProvideConfigurationDaoFactory create(
      Provider<StockScannerDatabase> dbProvider) {
    return new TestAppModule_ProvideConfigurationDaoFactory(dbProvider);
  }

  public static ConfigurationDao provideConfigurationDao(StockScannerDatabase db) {
    return Preconditions.checkNotNullFromProvides(TestAppModule.INSTANCE.provideConfigurationDao(db));
  }
}
