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
public final class ArtistViewModel_Factory implements Factory<ArtistViewModel> {
  private final Provider<GalleryRepository> repositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  public ArtistViewModel_Factory(Provider<GalleryRepository> repositoryProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    this.repositoryProvider = repositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public ArtistViewModel get() {
    return newInstance(repositoryProvider.get(), authRepositoryProvider.get());
  }

  public static ArtistViewModel_Factory create(Provider<GalleryRepository> repositoryProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    return new ArtistViewModel_Factory(repositoryProvider, authRepositoryProvider);
  }

  public static ArtistViewModel newInstance(GalleryRepository repository,
      AuthRepository authRepository) {
    return new ArtistViewModel(repository, authRepository);
  }
}
