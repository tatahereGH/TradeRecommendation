package com.stockscanner.data.remote;

import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class ApiResilienceTest_MembersInjector implements MembersInjector<ApiResilienceTest> {
  private final Provider<MarketDataService> marketDataServiceProvider;

  public ApiResilienceTest_MembersInjector(Provider<MarketDataService> marketDataServiceProvider) {
    this.marketDataServiceProvider = marketDataServiceProvider;
  }

  public static MembersInjector<ApiResilienceTest> create(
      Provider<MarketDataService> marketDataServiceProvider) {
    return new ApiResilienceTest_MembersInjector(marketDataServiceProvider);
  }

  @Override
  public void injectMembers(ApiResilienceTest instance) {
    injectMarketDataService(instance, marketDataServiceProvider.get());
  }

  @InjectedFieldSignature("com.stockscanner.data.remote.ApiResilienceTest.marketDataService")
  public static void injectMarketDataService(ApiResilienceTest instance,
      MarketDataService marketDataService) {
    instance.marketDataService = marketDataService;
  }
}
