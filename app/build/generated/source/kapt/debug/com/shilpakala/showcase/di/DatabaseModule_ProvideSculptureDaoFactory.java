package com.shilpakala.showcase.di;

import com.shilpakala.showcase.data.local.ShilpaKalaDatabase;
import com.shilpakala.showcase.data.local.dao.SculptureDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideSculptureDaoFactory implements Factory<SculptureDao> {
  private final Provider<ShilpaKalaDatabase> databaseProvider;

  public DatabaseModule_ProvideSculptureDaoFactory(Provider<ShilpaKalaDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public SculptureDao get() {
    return provideSculptureDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideSculptureDaoFactory create(
      Provider<ShilpaKalaDatabase> databaseProvider) {
    return new DatabaseModule_ProvideSculptureDaoFactory(databaseProvider);
  }

  public static SculptureDao provideSculptureDao(ShilpaKalaDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideSculptureDao(database));
  }
}
