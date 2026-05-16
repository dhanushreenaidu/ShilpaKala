package com.shilpakala.showcase.data.repository;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.shilpakala.showcase.data.local.dao.ArtistDao;
import com.shilpakala.showcase.data.local.dao.SculptureDao;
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
public final class GalleryRepositoryImpl_Factory implements Factory<GalleryRepositoryImpl> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  private final Provider<FirebaseStorage> storageProvider;

  private final Provider<SculptureDao> sculptureDaoProvider;

  private final Provider<ArtistDao> artistDaoProvider;

  public GalleryRepositoryImpl_Factory(Provider<FirebaseFirestore> firestoreProvider,
      Provider<FirebaseStorage> storageProvider, Provider<SculptureDao> sculptureDaoProvider,
      Provider<ArtistDao> artistDaoProvider) {
    this.firestoreProvider = firestoreProvider;
    this.storageProvider = storageProvider;
    this.sculptureDaoProvider = sculptureDaoProvider;
    this.artistDaoProvider = artistDaoProvider;
  }

  @Override
  public GalleryRepositoryImpl get() {
    return newInstance(firestoreProvider.get(), storageProvider.get(), sculptureDaoProvider.get(), artistDaoProvider.get());
  }

  public static GalleryRepositoryImpl_Factory create(Provider<FirebaseFirestore> firestoreProvider,
      Provider<FirebaseStorage> storageProvider, Provider<SculptureDao> sculptureDaoProvider,
      Provider<ArtistDao> artistDaoProvider) {
    return new GalleryRepositoryImpl_Factory(firestoreProvider, storageProvider, sculptureDaoProvider, artistDaoProvider);
  }

  public static GalleryRepositoryImpl newInstance(FirebaseFirestore firestore,
      FirebaseStorage storage, SculptureDao sculptureDao, ArtistDao artistDao) {
    return new GalleryRepositoryImpl(firestore, storage, sculptureDao, artistDao);
  }
}
