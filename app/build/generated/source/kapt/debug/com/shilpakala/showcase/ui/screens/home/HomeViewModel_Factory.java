package com.shilpakala.showcase.ui.screens.home;

import com.shilpakala.showcase.domain.repository.AuthRepository;
import com.shilpakala.showcase.domain.repository.GalleryRepository;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<GalleryRepository> galleryRepositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<DataSeeder> dataSeederProvider;

  public HomeViewModel_Factory(Provider<GalleryRepository> galleryRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider, Provider<DataSeeder> dataSeederProvider) {
    this.galleryRepositoryProvider = galleryRepositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.dataSeederProvider = dataSeederProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(galleryRepositoryProvider.get(), authRepositoryProvider.get(), dataSeederProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<GalleryRepository> galleryRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider, Provider<DataSeeder> dataSeederProvider) {
    return new HomeViewModel_Factory(galleryRepositoryProvider, authRepositoryProvider, dataSeederProvider);
  }

  public static HomeViewModel newInstance(GalleryRepository galleryRepository,
      AuthRepository authRepository, DataSeeder dataSeeder) {
    return new HomeViewModel(galleryRepository, authRepository, dataSeeder);
  }
}
