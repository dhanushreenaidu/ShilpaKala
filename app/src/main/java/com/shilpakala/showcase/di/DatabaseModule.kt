package com.shilpakala.showcase.di

import android.content.Context
import androidx.room.Room
import com.shilpakala.showcase.data.local.ShilpaKalaDatabase
import com.shilpakala.showcase.data.local.dao.ArtistDao
import com.shilpakala.showcase.data.local.dao.SculptureDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ShilpaKalaDatabase {
        return Room.databaseBuilder(
            context,
            ShilpaKalaDatabase::class.java,
            ShilpaKalaDatabase.DATABASE_NAME
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    @Singleton
    fun provideSculptureDao(database: ShilpaKalaDatabase): SculptureDao {
        return database.sculptureDao()
    }

    @Provides
    @Singleton
    fun provideArtistDao(database: ShilpaKalaDatabase): ArtistDao {
        return database.artistDao()
    }
}
