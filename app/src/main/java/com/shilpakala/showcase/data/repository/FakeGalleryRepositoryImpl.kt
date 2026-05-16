package com.shilpakala.showcase.data.repository

import com.shilpakala.showcase.domain.model.Artist
import com.shilpakala.showcase.domain.model.HeritageStory
import com.shilpakala.showcase.domain.model.Sculpture
import com.shilpakala.showcase.domain.model.TimelineStage
import com.shilpakala.showcase.domain.model.StoryBlock
import com.shilpakala.showcase.domain.model.BlockType
import com.shilpakala.showcase.domain.model.Inquiry
import com.shilpakala.showcase.domain.repository.GalleryRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class FakeGalleryRepositoryImpl @Inject constructor() : GalleryRepository {

    private val dummyArtists = mutableListOf(
        Artist(
            id = "A1",
            name = "Ravi Shilpi",
            photoUrl = "https://images.unsplash.com/photo-1544168190-79c15427015f",
            biography = "A master stone carver from Shivarapatna with over 20 years of experience in Hoysala style sculptures.",
            yearsOfExperience = 25,
            specialtyStyles = listOf("Hoysala", "Black Stone", "Temple Art"),
            workshopLocation = "Shivarapatna, Karnataka",
            contactNumber = "+919876543210",
            portfolioStats = mapOf("Sculptures" to "150+", "Exhibitions" to "12", "Awards" to "3")
        ),
        Artist(
            id = "A2",
            name = "S. G. Vasudev",
            photoUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/6a/S_G_Vasudev_IMG_20180930_152113.jpg/512px-S_G_Vasudev_IMG_20180930_152113.jpg",
            biography = "A renowned artist from Karnataka known for profound contributions to Indian art, painting, and sculpture.",
            yearsOfExperience = 40,
            specialtyStyles = listOf("Contemporary", "Traditional", "Metalcraft"),
            workshopLocation = "Karnataka",
            contactNumber = "+919876543210",
            portfolioStats = mapOf("Artworks" to "300+", "Exhibitions" to "50", "Awards" to "15")
        )
    )

    private val dummySculptures = mutableListOf(
        Sculpture(
            id = "SK101",
            title = "Dancing Ganesha",
            artistId = "A1",
            images = listOf("https://images.unsplash.com/photo-1600018861274-124991191ec4"),
            category = "Stone Sculptures",
            material = "Black Soapstone",
            description = "An intricate carving of Lord Ganesha in a dancing posture, reflecting the classic Hoysala aesthetic with ornate jewelry detailing.",
            dimensions = "2ft x 1.5ft",
            price = 45000.0,
            story = "This piece took 3 months to carve from a single block of soapstone.",
            timelineStages = listOf(
                TimelineStage("Raw Block Selection", "https://images.unsplash.com/photo-1584727638096-042c45049ebe", "10 Jan 2023", "Selecting the perfect black soapstone."),
                TimelineStage("Initial Carving", "https://images.unsplash.com/photo-1563200742-df87f8f01b13", "05 Feb 2023", "Rough outlining of the deity."),
                TimelineStage("Polishing & Finalizing", "https://images.unsplash.com/photo-1600018861274-124991191ec4", "15 Mar 2023", "Final touches and oil polishing.")
            ),
            tags = listOf("Ganesha", "Hoysala", "Stone", "Divine")
        ),
        Sculpture(
            id = "SK102",
            title = "Wooden Nandi",
            artistId = "A1",
            images = listOf("https://images.unsplash.com/photo-1618606626574-8dbfc819bfcc"),
            category = "Wooden Carvings",
            material = "Teak Wood",
            description = "A beautifully polished wooden Nandi with brass inlay work.",
            dimensions = "1ft x 2ft",
            price = 12000.0,
            story = "Carved for a local temple procession.",
            timelineStages = emptyList(),
            tags = listOf("Nandi", "Wood", "Temple")
        )
    )

    private val dummyStories = listOf(
        HeritageStory(
            id = "H1",
            title = "The Legacy of Shivarapatna",
            author = "Cultural Team",
            date = "Oct 12, 2023",
            coverImageUrl = "https://images.unsplash.com/photo-1621235336592-3d8ea714f32d",
            contentBlocks = listOf(
                StoryBlock(BlockType.TEXT, "Shivarapatna is a small village in Karnataka, known as the 'Village of Sculptors'. For generations, families here have been crafting beautiful idols for temples worldwide."),
                StoryBlock(BlockType.QUOTE, "Our hands just follow what the ancestors taught us. The stone speaks."),
                StoryBlock(BlockType.IMAGE, "https://images.unsplash.com/photo-1584727638096-042c45049ebe")
            )
        )
    )

    override fun getFeaturedSculptures(): Flow<List<Sculpture>> = flow {
        delay(300)
        emit(dummySculptures)
    }

    override fun getAllSculptures(): Flow<List<Sculpture>> = flow {
        delay(300)
        emit(dummySculptures)
    }

    override fun getSculptureById(id: String): Flow<Sculpture?> = flow {
        delay(200)
        emit(dummySculptures.find { it.id == id })
    }

    override fun getFeaturedArtists(): Flow<List<Artist>> = flow {
        delay(300)
        emit(dummyArtists)
    }

    override fun getArtistById(id: String): Flow<Artist?> = flow {
        delay(200)
        emit(dummyArtists.find { it.id == id })
    }

    override fun getHeritageStories(): Flow<List<HeritageStory>> = flow {
        delay(300)
        emit(dummyStories)
    }

    override fun searchSculptures(query: String): Flow<List<Sculpture>> = flow {
        delay(200)
        emit(dummySculptures.filter { it.title.contains(query, ignoreCase = true) })
    }

    override fun getSculpturesByCategory(category: String): Flow<List<Sculpture>> = flow {
        delay(200)
        emit(dummySculptures.filter { it.category == category })
    }

    override suspend fun addSculpture(sculpture: Sculpture): Result<Unit> {
        delay(200)
        dummySculptures.add(sculpture)
        return Result.success(Unit)
    }

    override suspend fun addArtist(artist: Artist): Result<Unit> {
        delay(200)
        dummyArtists.add(artist)
        return Result.success(Unit)
    }

    override suspend fun uploadImage(imageBytes: ByteArray, fileName: String): Result<String> {
        delay(500)
        return Result.success("https://images.unsplash.com/photo-1600018861274-124991191ec4")
    }

    // ─── New methods required by upgraded GalleryRepository ──────────────────

    override fun getSculpturesByArtist(artistId: String): Flow<List<Sculpture>> = flow {
        delay(200)
        emit(dummySculptures.filter { it.artistId == artistId })
    }

    override fun getAllArtists(): Flow<List<Artist>> = flow {
        delay(300)
        emit(dummyArtists)
    }

    override fun getArtistByUserId(userId: String): Flow<Artist?> = flow {
        delay(200)
        emit(dummyArtists.find { it.userId == userId })
    }

    override fun isFavorite(userId: String, sculptureId: String): Flow<Boolean> = flow {
        emit(false)
    }

    override suspend fun addFavorite(userId: String, sculptureId: String): Result<Unit> {
        return Result.success(Unit)
    }

    override suspend fun removeFavorite(userId: String, sculptureId: String): Result<Unit> {
        return Result.success(Unit)
    }

    override fun getFavoriteSculptureIds(userId: String): Flow<List<String>> = flow {
        emit(emptyList())
    }

    override suspend fun updateSculpture(sculpture: Sculpture): Result<Unit> {
        val index = dummySculptures.indexOfFirst { it.id == sculpture.id }
        if (index >= 0) dummySculptures[index] = sculpture
        return Result.success(Unit)
    }

    override suspend fun deleteSculpture(id: String): Result<Unit> {
        dummySculptures.removeAll { it.id == id }
        return Result.success(Unit)
    }

    override suspend fun deleteSculptureWithImages(id: String, imageUrls: List<String>): Result<Unit> {
        dummySculptures.removeAll { it.id == id }
        return Result.success(Unit)
    }

    override suspend fun updateArtist(artist: Artist): Result<Unit> {
        val index = dummyArtists.indexOfFirst { it.id == artist.id }
        if (index >= 0) dummyArtists[index] = artist
        return Result.success(Unit)
    }

    override suspend fun deleteArtist(id: String): Result<Unit> {
        dummyArtists.removeAll { it.id == id }
        return Result.success(Unit)
    }

    override suspend fun deleteImage(imageUrl: String): Result<Unit> {
        return Result.success(Unit)
    }

    override suspend fun trackInquiry(sculptureId: String, artistId: String, buyerId: String): Result<Unit> {
        return Result.success(Unit)
    }

    override suspend fun recordView(sculptureId: String): Result<Unit> {
        return Result.success(Unit)
    }

    override fun getInquiriesForArtist(artistId: String): Flow<List<Inquiry>> = flowOf(emptyList())

    override suspend fun addHeritageStory(story: HeritageStory): Result<Unit> {
        return Result.success(Unit)
    }

    override fun getAllCollections(): Flow<List<com.shilpakala.showcase.domain.model.HeritageCollection>> = flowOf(emptyList())

    override fun getTrendingCollections(): Flow<List<com.shilpakala.showcase.domain.model.HeritageCollection>> = flowOf(emptyList())

    override suspend fun addCollection(collection: com.shilpakala.showcase.domain.model.HeritageCollection): Result<Unit> {
        return Result.success(Unit)
    }

    override fun getInquiriesForUser(userId: String): Flow<List<Inquiry>> = flowOf(emptyList())

    override suspend fun verifyArtist(artistId: String, verified: Boolean): Result<Unit> = Result.success(Unit)

    override suspend fun toggleFeatureSculpture(sculptureId: String, isFeatured: Boolean): Result<Unit> = Result.success(Unit)

    override suspend fun clearAllData(): Result<Unit> {
        dummyArtists.clear()
        dummySculptures.clear()
        return Result.success(Unit)
    }
}
