package com.shilpakala.showcase.ui.screens.artisans;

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
public final class ArtisansViewModel_Factory implements Factory<ArtisansViewModel> {
  private final Provider<GalleryRepository> repositoryProvider;

  public ArtisansViewModel_Factory(Provider<GalleryRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ArtisansViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ArtisansViewModel_Factory create(Provider<GalleryRepository> repositoryProvider) {
    return new ArtisansViewModel_Factory(repositoryProvider);
  }

  public static ArtisansViewModel newInstance(GalleryRepository repository) {
    return new ArtisansViewModel(repository);
  }
}
