package com.stockscanner.di;

import com.stockscanner.data.local.dao.WatchlistItemDao;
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
public final class TestAppModule_ProvideWatchlistDaoFactory implements Factory<WatchlistItemDao> {
  private final Provider<StockScannerDatabase> dbProvider;

  public TestAppModule_ProvideWatchlistDaoFactory(Provider<StockScannerDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public WatchlistItemDao get() {
    return provideWatchlistDao(dbProvider.get());
  }

  public static TestAppModule_ProvideWatchlistDaoFactory create(
      Provider<StockScannerDatabase> dbProvider) {
    return new TestAppModule_ProvideWatchlistDaoFactory(dbProvider);
  }

  public static WatchlistItemDao provideWatchlistDao(StockScannerDatabase db) {
    return Preconditions.checkNotNullFromProvides(TestAppModule.INSTANCE.provideWatchlistDao(db));
  }
}
