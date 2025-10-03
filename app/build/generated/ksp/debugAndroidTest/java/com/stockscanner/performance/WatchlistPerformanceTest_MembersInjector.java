package com.stockscanner.performance;

import com.stockscanner.data.repository.ScannerRepository;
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
public final class WatchlistPerformanceTest_MembersInjector implements MembersInjector<WatchlistPerformanceTest> {
  private final Provider<ScannerRepository> scannerRepositoryProvider;

  public WatchlistPerformanceTest_MembersInjector(
      Provider<ScannerRepository> scannerRepositoryProvider) {
    this.scannerRepositoryProvider = scannerRepositoryProvider;
  }

  public static MembersInjector<WatchlistPerformanceTest> create(
      Provider<ScannerRepository> scannerRepositoryProvider) {
    return new WatchlistPerformanceTest_MembersInjector(scannerRepositoryProvider);
  }

  @Override
  public void injectMembers(WatchlistPerformanceTest instance) {
    injectScannerRepository(instance, scannerRepositoryProvider.get());
  }

  @InjectedFieldSignature("com.stockscanner.performance.WatchlistPerformanceTest.scannerRepository")
  public static void injectScannerRepository(WatchlistPerformanceTest instance,
      ScannerRepository scannerRepository) {
    instance.scannerRepository = scannerRepository;
  }
}
