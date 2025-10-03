package com.stockscanner.data.repository;

import android.content.Context;
import com.stockscanner.data.local.dao.UserDao;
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
public final class AuthenticationRepository_Factory implements Factory<AuthenticationRepository> {
  private final Provider<Context> contextProvider;

  private final Provider<StockScannerDatabase> databaseProvider;

  private final Provider<UserDao> userDaoProvider;

  public AuthenticationRepository_Factory(Provider<Context> contextProvider,
      Provider<StockScannerDatabase> databaseProvider, Provider<UserDao> userDaoProvider) {
    this.contextProvider = contextProvider;
    this.databaseProvider = databaseProvider;
    this.userDaoProvider = userDaoProvider;
  }

  @Override
  public AuthenticationRepository get() {
    return newInstance(contextProvider.get(), databaseProvider.get(), userDaoProvider.get());
  }

  public static AuthenticationRepository_Factory create(Provider<Context> contextProvider,
      Provider<StockScannerDatabase> databaseProvider, Provider<UserDao> userDaoProvider) {
    return new AuthenticationRepository_Factory(contextProvider, databaseProvider, userDaoProvider);
  }

  public static AuthenticationRepository newInstance(Context context, StockScannerDatabase database,
      UserDao userDao) {
    return new AuthenticationRepository(context, database, userDao);
  }
}
