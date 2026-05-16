package com.shilpakala.showcase.ui.screens.auth;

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
public final class AuthViewModel_Factory implements Factory<AuthViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<GalleryRepository> galleryRepositoryProvider;

  private final Provider<DataSeeder> dataSeederProvider;

  public AuthViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<GalleryRepository> galleryRepositoryProvider,
      Provider<DataSeeder> dataSeederProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.galleryRepositoryProvider = galleryRepositoryProvider;
    this.dataSeederProvider = dataSeederProvider;
  }

  @Override
  public AuthViewModel get() {
    return newInstance(authRepositoryProvider.get(), galleryRepositoryProvider.get(), dataSeederProvider.get());
  }

  public static AuthViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<GalleryRepository> galleryRepositoryProvider,
      Provider<DataSeeder> dataSeederProvider) {
    return new AuthViewModel_Factory(authRepositoryProvider, galleryRepositoryProvider, dataSeederProvider);
  }

  public static AuthViewModel newInstance(AuthRepository authRepository,
      GalleryRepository galleryRepository, DataSeeder dataSeeder) {
    return new AuthViewModel(authRepository, galleryRepository, dataSeeder);
  }
}
