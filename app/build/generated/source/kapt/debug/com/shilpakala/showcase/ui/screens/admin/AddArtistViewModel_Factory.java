package com.shilpakala.showcase.ui.screens.admin;

import android.content.Context;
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
public final class AddArtistViewModel_Factory implements Factory<AddArtistViewModel> {
  private final Provider<GalleryRepository> repositoryProvider;

  private final Provider<Context> contextProvider;

  public AddArtistViewModel_Factory(Provider<GalleryRepository> repositoryProvider,
      Provider<Context> contextProvider) {
    this.repositoryProvider = repositoryProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public AddArtistViewModel get() {
    return newInstance(repositoryProvider.get(), contextProvider.get());
  }

  public static AddArtistViewModel_Factory create(Provider<GalleryRepository> repositoryProvider,
      Provider<Context> contextProvider) {
    return new AddArtistViewModel_Factory(repositoryProvider, contextProvider);
  }

  public static AddArtistViewModel newInstance(GalleryRepository repository, Context context) {
    return new AddArtistViewModel(repository, context);
  }
}
