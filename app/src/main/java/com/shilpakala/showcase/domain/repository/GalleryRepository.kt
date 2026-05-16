package com.shilpakala.showcase.domain.repository

import com.shilpakala.showcase.domain.model.Artist
import com.shilpakala.showcase.domain.model.HeritageStory
import com.shilpakala.showcase.domain.model.Sculpture
import com.shilpakala.showcase.domain.model.Inquiry
import kotlinx.coroutines.flow.Flow

interface GalleryRepository {
    fun getFeaturedSculptures(): Flow<List<Sculpture>>
    fun getAllSculptures(): Flow<List<Sculpture>>
    fun getSculptureById(id: String): Flow<Sculpture?>
    fun getSculpturesByArtist(artistId: String): Flow<List<Sculpture>>

    fun getFeaturedArtists(): Flow<List<Artist>>
    fun getAllArtists(): Flow<List<Artist>>
    fun getArtistById(id: String): Flow<Artist?>
    fun getArtistByUserId(userId: String): Flow<Artist?>

    fun getHeritageStories(): Flow<List<HeritageStory>>
    suspend fun addHeritageStory(story: HeritageStory): Result<Unit>

    fun getAllCollections(): Flow<List<com.shilpakala.showcase.domain.model.HeritageCollection>>
    fun getTrendingCollections(): Flow<List<com.shilpakala.showcase.domain.model.HeritageCollection>>
    suspend fun addCollection(collection: com.shilpakala.showcase.domain.model.HeritageCollection): Result<Unit>

    fun searchSculptures(query: String): Flow<List<Sculpture>>
    fun getSculpturesByCategory(category: String): Flow<List<Sculpture>>

    // Favorites
    fun isFavorite(userId: String, sculptureId: String): Flow<Boolean>
    suspend fun addFavorite(userId: String, sculptureId: String): Result<Unit>
    suspend fun removeFavorite(userId: String, sculptureId: String): Result<Unit>
    fun getFavoriteSculptureIds(userId: String): Flow<List<String>>

    // Artist / Sculpture CRUD
    suspend fun addSculpture(sculpture: Sculpture): Result<Unit>
    suspend fun updateSculpture(sculpture: Sculpture): Result<Unit>
    suspend fun deleteSculpture(id: String): Result<Unit>
    suspend fun deleteSculptureWithImages(id: String, imageUrls: List<String>): Result<Unit>
    suspend fun addArtist(artist: Artist): Result<Unit>
    suspend fun updateArtist(artist: Artist): Result<Unit>
    suspend fun deleteArtist(id: String): Result<Unit>

    // Image management
    suspend fun uploadImage(imageBytes: ByteArray, fileName: String): Result<String>
    suspend fun deleteImage(imageUrl: String): Result<Unit>

    // Inquiries & Analytics
    suspend fun trackInquiry(sculptureId: String, artistId: String, buyerId: String): Result<Unit>
    suspend fun recordView(sculptureId: String): Result<Unit>
    fun getInquiriesForArtist(artistId: String): Flow<List<Inquiry>>
    fun getInquiriesForUser(userId: String): Flow<List<Inquiry>>
    
    suspend fun verifyArtist(artistId: String, verified: Boolean): Result<Unit>
    suspend fun toggleFeatureSculpture(sculptureId: String, isFeatured: Boolean): Result<Unit>
    suspend fun clearAllData(): Result<Unit>
}
