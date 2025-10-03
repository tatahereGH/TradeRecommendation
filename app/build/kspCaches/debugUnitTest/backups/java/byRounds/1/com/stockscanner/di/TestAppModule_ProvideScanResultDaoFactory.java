package com.stockscanner.di;

import com.stockscanner.data.local.dao.ScanResultDao;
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
public final class TestAppModule_ProvideScanResultDaoFactory implements Factory<ScanResultDao> {
  private final Provider<StockScannerDatabase> dbProvider;

  public TestAppModule_ProvideScanResultDaoFactory(Provider<StockScannerDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ScanResultDao get() {
    return provideScanResultDao(dbProvider.get());
  }

  public static TestAppModule_ProvideScanResultDaoFactory create(
      Provider<StockScannerDatabase> dbProvider) {
    return new TestAppModule_ProvideScanResultDaoFactory(dbProvider);
  }

  public static ScanResultDao provideScanResultDao(StockScannerDatabase db) {
    return Preconditions.checkNotNullFromProvides(TestAppModule.INSTANCE.provideScanResultDao(db));
  }
}
