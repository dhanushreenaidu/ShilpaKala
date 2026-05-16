package com.shilpakala.showcase.ui.screens.splash;

import com.shilpakala.showcase.util.DataSeeder;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class SplashViewModel_Factory implements Factory<SplashViewModel> {
  private final Provider<DataSeeder> dataSeederProvider;

  public SplashViewModel_Factory(Provider<DataSeeder> dataSeederProvider) {
    this.dataSeederProvider = dataSeederProvider;
  }

  @Override
  public SplashViewModel get() {
    return newInstance(dataSeederProvider.get());
  }

  public static SplashViewModel_Factory create(Provider<DataSeeder> dataSeederProvider) {
    return new SplashViewModel_Factory(dataSeederProvider);
  }

  public static SplashViewModel newInstance(DataSeeder dataSeeder) {
    return new SplashViewModel(dataSeeder);
  }
}
