package com.shilpakala.showcase.ui.screens.admin;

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
public final class AddSculptureViewModel_Factory implements Factory<AddSculptureViewModel> {
  private final Provider<GalleryRepository> repositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<Context> contextProvider;

  public AddSculptureViewModel_Factory(Provider<GalleryRepository> repositoryProvider,
      Provider<AuthRepository> authRepositoryProvider, Provider<Context> contextProvider) {
    this.repositoryProvider = repositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public AddSculptureViewModel get() {
    return newInstance(repositoryProvider.get(), authRepositoryProvider.get(), contextProvider.get());
  }

  public static AddSculptureViewModel_Factory create(Provider<GalleryRepository> repositoryProvider,
      Provider<AuthRepository> authRepositoryProvider, Provider<Context> contextProvider) {
    return new AddSculptureViewModel_Factory(repositoryProvider, authRepositoryProvider, contextProvider);
  }

  public static AddSculptureViewModel newInstance(GalleryRepository repository,
      AuthRepository authRepository, Context context) {
    return new AddSculptureViewModel(repository, authRepository, context);
  }
}
