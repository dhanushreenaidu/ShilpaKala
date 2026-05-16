package com.shilpakala.showcase.util;

import com.shilpakala.showcase.domain.repository.GalleryRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class DataSeeder_Factory implements Factory<DataSeeder> {
  private final Provider<GalleryRepository> galleryRepositoryProvider;

  public DataSeeder_Factory(Provider<GalleryRepository> galleryRepositoryProvider) {
    this.galleryRepositoryProvider = galleryRepositoryProvider;
  }

  @Override
  public DataSeeder get() {
    return newInstance(galleryRepositoryProvider.get());
  }

  public static DataSeeder_Factory create(Provider<GalleryRepository> galleryRepositoryProvider) {
    return new DataSeeder_Factory(galleryRepositoryProvider);
  }

  public static DataSeeder newInstance(GalleryRepository galleryRepository) {
    return new DataSeeder(galleryRepository);
  }
}
