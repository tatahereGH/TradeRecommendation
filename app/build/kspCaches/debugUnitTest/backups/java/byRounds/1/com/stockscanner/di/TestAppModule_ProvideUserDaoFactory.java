package com.stockscanner.di;

import com.stockscanner.data.local.dao.UserDao;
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
public final class TestAppModule_ProvideUserDaoFactory implements Factory<UserDao> {
  private final Provider<StockScannerDatabase> dbProvider;

  public TestAppModule_ProvideUserDaoFactory(Provider<StockScannerDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public UserDao get() {
    return provideUserDao(dbProvider.get());
  }

  public static TestAppModule_ProvideUserDaoFactory create(
      Provider<StockScannerDatabase> dbProvider) {
    return new TestAppModule_ProvideUserDaoFactory(dbProvider);
  }

  public static UserDao provideUserDao(StockScannerDatabase db) {
    return Preconditions.checkNotNullFromProvides(TestAppModule.INSTANCE.provideUserDao(db));
  }
}
