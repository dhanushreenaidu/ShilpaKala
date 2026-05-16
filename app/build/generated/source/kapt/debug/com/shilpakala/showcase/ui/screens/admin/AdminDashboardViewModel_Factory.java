package com.shilpakala.showcase.ui.screens.admin;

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
public final class AdminDashboardViewModel_Factory implements Factory<AdminDashboardViewModel> {
  private final Provider<GalleryRepository> repositoryProvider;

  public AdminDashboardViewModel_Factory(Provider<GalleryRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public AdminDashboardViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static AdminDashboardViewModel_Factory create(
      Provider<GalleryRepository> repositoryProvider) {
    return new AdminDashboardViewModel_Factory(repositoryProvider);
  }

  public static AdminDashboardViewModel newInstance(GalleryRepository repository) {
    return new AdminDashboardViewModel(repository);
  }
}
