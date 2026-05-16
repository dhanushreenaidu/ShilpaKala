package com.shilpakala.showcase.ui.screens.admin;

import android.content.Context;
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
public final class EditSculptureViewModel_Factory implements Factory<EditSculptureViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<GalleryRepository> repositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<Context> contextProvider;

  public EditSculptureViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<GalleryRepository> repositoryProvider,
      Provider<AuthRepository> authRepositoryProvider, Provider<Context> contextProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.repositoryProvider = repositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public EditSculptureViewModel get() {
    return newInstance(savedStateHandleProvider.get(), repositoryProvider.get(), authRepositoryProvider.get(), contextProvider.get());
  }

  public static EditSculptureViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<GalleryRepository> repositoryProvider,
      Provider<AuthRepository> authRepositoryProvider, Provider<Context> contextProvider) {
    return new EditSculptureViewModel_Factory(savedStateHandleProvider, repositoryProvider, authRepositoryProvider, contextProvider);
  }

  public static EditSculptureViewModel newInstance(SavedStateHandle savedStateHandle,
      GalleryRepository repository, AuthRepository authRepository, Context context) {
    return new EditSculptureViewModel(savedStateHandle, repository, authRepository, context);
  }
}
