package com.shilpakala.showcase.di

import com.shilpakala.showcase.data.repository.FirebaseAuthRepositoryImpl
import com.shilpakala.showcase.data.repository.GalleryRepositoryImpl
import com.shilpakala.showcase.domain.repository.AuthRepository
import com.shilpakala.showcase.domain.repository.GalleryRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindGalleryRepository(
        galleryRepositoryImpl: GalleryRepositoryImpl
    ): GalleryRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        firebaseAuthRepositoryImpl: FirebaseAuthRepositoryImpl
    ): AuthRepository
}
