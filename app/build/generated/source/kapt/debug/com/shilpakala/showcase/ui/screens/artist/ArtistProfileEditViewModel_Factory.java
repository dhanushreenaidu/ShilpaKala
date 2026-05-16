package com.shilpakala.showcase.ui.screens.artist;

import android.content.Context;
import com.shilpakala.showcase.domain.repository.AuthRepository;
import com.shilpakala.showcase.domain.repository.GalleryRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class ArtistProfileEditViewModel_Factory implements Factory<ArtistProfileEditViewModel> {
  private final Provider<GalleryRepository> galleryRepositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<Context> contextProvider;

  public ArtistProfileEditViewModel_Factory(Provider<GalleryRepository> galleryRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider, Provider<Context> contextProvider) {
    this.galleryRepositoryProvider = galleryRepositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public ArtistProfileEditViewModel get() {
    return newInstance(galleryRepositoryProvider.get(), authRepositoryProvider.get(), contextProvider.get());
  }

  public static ArtistProfileEditViewModel_Factory create(
      Provider<GalleryRepository> galleryRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider, Provider<Context> contextProvider) {
    return new ArtistProfileEditViewModel_Factory(galleryRepositoryProvider, authRepositoryProvider, contextProvider);
  }

  public static ArtistProfileEditViewModel newInstance(GalleryRepository galleryRepository,
      AuthRepository authRepository, Context context) {
    return new ArtistProfileEditViewModel(galleryRepository, authRepository, context);
  }
}
