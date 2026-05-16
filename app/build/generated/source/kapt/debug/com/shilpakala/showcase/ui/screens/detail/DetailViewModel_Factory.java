package com.shilpakala.showcase.ui.screens.detail;

import androidx.lifecycle.SavedStateHandle;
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
public final class DetailViewModel_Factory implements Factory<DetailViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<GalleryRepository> galleryRepositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  public DetailViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<GalleryRepository> galleryRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.galleryRepositoryProvider = galleryRepositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public DetailViewModel get() {
    return newInstance(savedStateHandleProvider.get(), galleryRepositoryProvider.get(), authRepositoryProvider.get());
  }

  public static DetailViewModel_Factory create(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<GalleryRepository> galleryRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    return new DetailViewModel_Factory(savedStateHandleProvider, galleryRepositoryProvider, authRepositoryProvider);
  }

  public static DetailViewModel newInstance(SavedStateHandle savedStateHandle,
      GalleryRepository galleryRepository, AuthRepository authRepository) {
    return new DetailViewModel(savedStateHandle, galleryRepository, authRepository);
  }
}
