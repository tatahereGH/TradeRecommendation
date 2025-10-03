package com.stockscanner.domain.common;

import android.content.Context;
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
public final class AsyncUtils_Factory implements Factory<AsyncUtils> {
  private final Provider<Context> contextProvider;

  public AsyncUtils_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public AsyncUtils get() {
    return newInstance(contextProvider.get());
  }

  public static AsyncUtils_Factory create(Provider<Context> contextProvider) {
    return new AsyncUtils_Factory(contextProvider);
  }

  public static AsyncUtils newInstance(Context context) {
    return new AsyncUtils(context);
  }
}
