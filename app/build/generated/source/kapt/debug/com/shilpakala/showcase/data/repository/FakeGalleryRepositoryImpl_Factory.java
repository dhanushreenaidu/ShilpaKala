package com.shilpakala.showcase.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class FakeGalleryRepositoryImpl_Factory implements Factory<FakeGalleryRepositoryImpl> {
  @Override
  public FakeGalleryRepositoryImpl get() {
    return newInstance();
  }

  public static FakeGalleryRepositoryImpl_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static FakeGalleryRepositoryImpl newInstance() {
    return new FakeGalleryRepositoryImpl();
  }

  private static final class InstanceHolder {
    private static final FakeGalleryRepositoryImpl_Factory INSTANCE = new FakeGalleryRepositoryImpl_Factory();
  }
}
