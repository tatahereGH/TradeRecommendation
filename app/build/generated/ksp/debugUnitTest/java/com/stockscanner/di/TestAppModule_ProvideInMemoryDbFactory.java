package com.stockscanner.di;

import android.content.Context;
import com.stockscanner.data.local.SecureStorageManager;
import com.stockscanner.data.local.database.StockScannerDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class TestAppModule_ProvideInMemoryDbFactory implements Factory<StockScannerDatabase> {
  private final Provider<Context> contextProvider;

  private final Provider<SecureStorageManager> secureStorageManagerProvider;

  public TestAppModule_ProvideInMemoryDbFactory(Provider<Context> contextProvider,
      Provider<SecureStorageManager> secureStorageManagerProvider) {
    this.contextProvider = contextProvider;
    this.secureStorageManagerProvider = secureStorageManagerProvider;
  }

  @Override
  public StockScannerDatabase get() {
    return provideInMemoryDb(contextProvider.get(), secureStorageManagerProvider.get());
  }

  public static TestAppModule_ProvideInMemoryDbFactory create(Provider<Context> contextProvider,
      Provider<SecureStorageManager> secureStorageManagerProvider) {
    return new TestAppModule_ProvideInMemoryDbFactory(contextProvider, secureStorageManagerProvider);
  }

  public static StockScannerDatabase provideInMemoryDb(Context context,
      SecureStorageManager secureStorageManager) {
    return Preconditions.checkNotNullFromProvides(TestAppModule.INSTANCE.provideInMemoryDb(context, secureStorageManager));
  }
}
