package com.stockscanner.data.remote;

import com.stockscanner.data.local.SecureStorageManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class MarketDataService_Factory implements Factory<MarketDataService> {
  private final Provider<SecureStorageManager> secureStorageManagerProvider;

  public MarketDataService_Factory(Provider<SecureStorageManager> secureStorageManagerProvider) {
    this.secureStorageManagerProvider = secureStorageManagerProvider;
  }

  @Override
  public MarketDataService get() {
    return newInstance(secureStorageManagerProvider.get());
  }

  public static MarketDataService_Factory create(
      Provider<SecureStorageManager> secureStorageManagerProvider) {
    return new MarketDataService_Factory(secureStorageManagerProvider);
  }

  public static MarketDataService newInstance(SecureStorageManager secureStorageManager) {
    return new MarketDataService(secureStorageManager);
  }
}
