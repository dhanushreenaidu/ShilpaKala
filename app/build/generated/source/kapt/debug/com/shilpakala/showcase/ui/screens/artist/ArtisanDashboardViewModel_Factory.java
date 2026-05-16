package com.shilpakala.showcase.ui.screens.artist;

import com.shilpakala.showcase.domain.repository.AuthRepository;
import com.shilpakala.showcase.domain.repository.GalleryRepository;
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
public final class ArtisanDashboardViewModel_Factory implements Factory<ArtisanDashboardViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<GalleryRepository> galleryRepositoryProvider;

  public ArtisanDashboardViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<GalleryRepository> galleryRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.galleryRepositoryProvider = galleryRepositoryProvider;
  }

  @Override
  public ArtisanDashboardViewModel get() {
    return newInstance(authRepositoryProvider.get(), galleryRepositoryProvider.get());
  }

  public static ArtisanDashboardViewModel_Factory create(
      Provider<AuthRepository> authRepositoryProvider,
      Provider<GalleryRepository> galleryRepositoryProvider) {
    return new ArtisanDashboardViewModel_Factory(authRepositoryProvider, galleryRepositoryProvider);
  }

  public static ArtisanDashboardViewModel newInstance(AuthRepository authRepository,
      GalleryRepository galleryRepository) {
    return new ArtisanDashboardViewModel(authRepository, galleryRepository);
  }
}
