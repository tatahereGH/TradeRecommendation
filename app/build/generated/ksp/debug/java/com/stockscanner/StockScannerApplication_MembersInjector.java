package com.stockscanner;

import androidx.hilt.work.HiltWorkerFactory;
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
public final class StockScannerApplication_MembersInjector implements MembersInjector<StockScannerApplication> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public StockScannerApplication_MembersInjector(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<StockScannerApplication> create(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new StockScannerApplication_MembersInjector(workerFactoryProvider);
  }

  @Override
  public void injectMembers(StockScannerApplication instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.stockscanner.StockScannerApplication.workerFactory")
  public static void injectWorkerFactory(StockScannerApplication instance,
      HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
