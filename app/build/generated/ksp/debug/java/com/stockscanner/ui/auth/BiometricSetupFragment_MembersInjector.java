package com.stockscanner.ui.auth;

import com.stockscanner.data.repository.AuthenticationRepository;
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
public final class BiometricSetupFragment_MembersInjector implements MembersInjector<BiometricSetupFragment> {
  private final Provider<AuthenticationRepository> authRepositoryProvider;

  public BiometricSetupFragment_MembersInjector(
      Provider<AuthenticationRepository> authRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
  }

  public static MembersInjector<BiometricSetupFragment> create(
      Provider<AuthenticationRepository> authRepositoryProvider) {
    return new BiometricSetupFragment_MembersInjector(authRepositoryProvider);
  }

  @Override
  public void injectMembers(BiometricSetupFragment instance) {
    injectAuthRepository(instance, authRepositoryProvider.get());
  }

  @InjectedFieldSignature("com.stockscanner.ui.auth.BiometricSetupFragment.authRepository")
  public static void injectAuthRepository(BiometricSetupFragment instance,
      AuthenticationRepository authRepository) {
    instance.authRepository = authRepository;
  }
}
