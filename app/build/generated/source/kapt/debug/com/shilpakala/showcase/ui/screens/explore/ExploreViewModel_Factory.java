package com.shilpakala.showcase.ui.screens.explore;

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
public final class ExploreViewModel_Factory implements Factory<ExploreViewModel> {
  private final Provider<GalleryRepository> repositoryProvider;

  public ExploreViewModel_Factory(Provider<GalleryRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ExploreViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ExploreViewModel_Factory create(Provider<GalleryRepository> repositoryProvider) {
    return new ExploreViewModel_Factory(repositoryProvider);
  }

  public static ExploreViewModel newInstance(GalleryRepository repository) {
    return new ExploreViewModel(repository);
  }
}
