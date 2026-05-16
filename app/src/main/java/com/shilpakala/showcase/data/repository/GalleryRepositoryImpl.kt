package com.shilpakala.showcase.data.repository

import android.net.Uri
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.storage.FirebaseStorage
import com.shilpakala.showcase.domain.model.Artist
import com.shilpakala.showcase.domain.model.Favorite
import com.shilpakala.showcase.domain.model.HeritageStory
import com.shilpakala.showcase.domain.model.Sculpture
import com.shilpakala.showcase.domain.model.Inquiry
import com.shilpakala.showcase.domain.repository.GalleryRepository
import com.shilpakala.showcase.data.local.dao.ArtistDao
import com.shilpakala.showcase.data.local.dao.SculptureDao
import com.shilpakala.showcase.data.local.entity.ArtistEntity
import com.shilpakala.showcase.data.local.entity.SculptureEntity
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GalleryRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val storage: FirebaseStorage,
    private val sculptureDao: SculptureDao,
    private val artistDao: ArtistDao
) : GalleryRepository {

    override fun getFeaturedSculptures(): Flow<List<Sculpture>> = callbackFlow {
        // 1. Start Room listener
        val roomJob = launch {
            sculptureDao.getFeaturedSculptures().collect { entities ->
                trySend(entities.map { it.toDomainModel() })
            }
        }
        
        // 2. Sync from Firestore with real-time listener
        val listener = firestore.collection("sculptures")
            .whereEqualTo("is_featured", true)
            .addSnapshotListener { snapshot, error ->
                if (error != null) return@addSnapshotListener
                if (snapshot != null) {
                    val sculptures = try { snapshot.toObjects(Sculpture::class.java) } catch(e: Exception) { emptyList<Sculpture>() }
                    launch(Dispatchers.IO) {
                        sculptureDao.insertSculptures(sculptures.map { SculptureEntity.fromDomainModel(it) })
                    }
                }
            }
            
        awaitClose { 
            roomJob.cancel()
            listener.remove()
        }
    }

    override fun getAllSculptures(): Flow<List<Sculpture>> = callbackFlow {
        // 1. Start Room listener to provide immediate and updated data
        val roomJob = launch {
            sculptureDao.getAllSculptures().collect { entities ->
                trySend(entities.map { it.toDomainModel() })
            }
        }
        
        // 2. Start Firestore Sync in background
        val listener = firestore.collection("sculptures")
            .orderBy("created_at", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) return@addSnapshotListener
                if (snapshot != null) {
                    val sculptures = try { snapshot.toObjects(Sculpture::class.java) } catch(e: Exception) { emptyList<Sculpture>() }
                    launch(Dispatchers.IO) {
                        sculptureDao.insertSculptures(sculptures.map { SculptureEntity.fromDomainModel(it) })
                    }
                }
            }

        awaitClose { 
            roomJob.cancel()
            listener.remove() 
        }
    }

    override fun getSculptureById(id: String): Flow<Sculpture?> = callbackFlow {
        val listener = firestore.collection("sculptures").document(id)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null && snapshot.exists()) {
                    trySend(snapshot.toObject(Sculpture::class.java))
                } else {
                    trySend(null)
                }
            }
        awaitClose { listener.remove() }
    }

    override fun getSculpturesByArtist(artistId: String): Flow<List<Sculpture>> = callbackFlow {
        val listener = firestore.collection("sculptures")
            .whereEqualTo("artist_id", artistId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    trySend(snapshot.toObjects(Sculpture::class.java))
                }
            }
        awaitClose { listener.remove() }
    }

    override fun getFeaturedArtists(): Flow<List<Artist>> = callbackFlow {
        val listener = firestore.collection("artists")
            .whereEqualTo("is_featured", true)
            .limit(10)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    trySend(snapshot.toObjects(Artist::class.java))
                }
            }
        awaitClose { listener.remove() }
    }

    override fun getAllArtists(): Flow<List<Artist>> = callbackFlow {
        val listener = firestore.collection("artists")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    trySend(snapshot.toObjects(Artist::class.java))
                }
            }
        awaitClose { listener.remove() }
    }

    override fun getArtistById(id: String): Flow<Artist?> = callbackFlow {
        val listener = firestore.collection("artists").document(id)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null && snapshot.exists()) {
                    trySend(snapshot.toObject(Artist::class.java))
                } else {
                    trySend(null)
                }
            }
        awaitClose { listener.remove() }
    }

    override fun getArtistByUserId(userId: String): Flow<Artist?> = callbackFlow {
        val listener = firestore.collection("artists")
            .whereEqualTo("user_id", userId)
            .limit(1)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null && !snapshot.isEmpty) {
                    trySend(snapshot.toObjects(Artist::class.java).firstOrNull())
                } else {
                    trySend(null)
                }
            }
        awaitClose { listener.remove() }
    }

    override fun getHeritageStories(): Flow<List<HeritageStory>> = callbackFlow {
        val listener = firestore.collection("heritageStories")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    trySend(snapshot.toObjects(HeritageStory::class.java))
                }
            }
        awaitClose { listener.remove() }
    }

    override suspend fun addHeritageStory(story: HeritageStory): Result<Unit> {
        return try {
            val id = story.id.ifEmpty { UUID.randomUUID().toString() }
            firestore.collection("heritageStories").document(id).set(story.copy(id = id)).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getAllCollections(): Flow<List<com.shilpakala.showcase.domain.model.HeritageCollection>> = callbackFlow {
        val listener = firestore.collection("collections")
            .orderBy("created_at", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    trySend(snapshot.toObjects(com.shilpakala.showcase.domain.model.HeritageCollection::class.java))
                }
            }
        awaitClose { listener.remove() }
    }

    override fun getTrendingCollections(): Flow<List<com.shilpakala.showcase.domain.model.HeritageCollection>> = callbackFlow {
        val listener = firestore.collection("collections")
            .whereEqualTo("is_trending", true)
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    trySend(snapshot.toObjects(com.shilpakala.showcase.domain.model.HeritageCollection::class.java))
                }
            }
        awaitClose { listener.remove() }
    }

    override suspend fun addCollection(collection: com.shilpakala.showcase.domain.model.HeritageCollection): Result<Unit> {
        return try {
            val id = collection.id.ifEmpty { UUID.randomUUID().toString() }
            firestore.collection("collections").document(id).set(collection.copy(id = id)).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun searchSculptures(query: String): Flow<List<Sculpture>> = callbackFlow {
        val listener = firestore.collection("sculptures")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    val list = snapshot.toObjects(Sculpture::class.java)
                        .filter {
                            it.title.contains(query, ignoreCase = true) ||
                            it.description.contains(query, ignoreCase = true) ||
                            it.tags.any { tag -> tag.contains(query, ignoreCase = true) } ||
                            it.material.contains(query, ignoreCase = true) ||
                            it.category.contains(query, ignoreCase = true)
                        }
                    trySend(list)
                }
            }
        awaitClose { listener.remove() }
    }

    override fun getSculpturesByCategory(category: String): Flow<List<Sculpture>> = callbackFlow {
        val listener = firestore.collection("sculptures")
            .whereEqualTo("category", category)
            .orderBy("created_at", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    trySend(snapshot.toObjects(Sculpture::class.java))
                }
            }
        awaitClose { listener.remove() }
    }

    // ─── Favorites ────────────────────────────────────────────────────────────

    override fun isFavorite(userId: String, sculptureId: String): Flow<Boolean> = callbackFlow {
        val favoriteId = "${userId}_${sculptureId}"
        val listener = firestore.collection("favorites").document(favoriteId)
            .addSnapshotListener { snapshot, _ ->
                trySend(snapshot?.exists() == true)
            }
        awaitClose { listener.remove() }
    }

    override suspend fun addFavorite(userId: String, sculptureId: String): Result<Unit> {
        return try {
            val favoriteId = "${userId}_${sculptureId}"
            val favorite = Favorite(
                favoriteId = favoriteId,
                userId = userId,
                sculptureId = sculptureId
            )
            firestore.collection("favorites").document(favoriteId).set(favorite).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun removeFavorite(userId: String, sculptureId: String): Result<Unit> {
        return try {
            val favoriteId = "${userId}_${sculptureId}"
            firestore.collection("favorites").document(favoriteId).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getFavoriteSculptureIds(userId: String): Flow<List<String>> = callbackFlow {
        val listener = firestore.collection("favorites")
            .whereEqualTo("user_id", userId)
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    val ids = snapshot.toObjects(Favorite::class.java).map { it.sculptureId }
                    trySend(ids)
                }
            }
        awaitClose { listener.remove() }
    }

    // ─── Sculpture CRUD ───────────────────────────────────────────────────────

    override suspend fun addSculpture(sculpture: Sculpture): Result<Unit> {
        return try {
            val id = sculpture.id.ifEmpty { UUID.randomUUID().toString() }
            val now = System.currentTimeMillis()
            firestore.collection("sculptures").document(id)
                .set(sculpture.copy(id = id, createdAt = now, updatedAt = now)).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateSculpture(sculpture: Sculpture): Result<Unit> {
        return try {
            val updated = sculpture.copy(updatedAt = System.currentTimeMillis())
            firestore.collection("sculptures").document(sculpture.id).set(updated).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteSculpture(id: String): Result<Unit> {
        return try {
            firestore.collection("sculptures").document(id).delete().await()
            sculptureDao.deleteById(id)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteSculptureWithImages(id: String, imageUrls: List<String>): Result<Unit> {
        return try {
            // Delete all associated images from Firebase Storage
            for (imageUrl in imageUrls) {
                try {
                    deleteImage(imageUrl)
                } catch (e: Exception) {
                    // Continue even if individual image deletion fails
                }
            }
            // Then delete the Firestore document
            firestore.collection("sculptures").document(id).delete().await()
            sculptureDao.deleteById(id)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ─── Artist CRUD ──────────────────────────────────────────────────────────

    override suspend fun addArtist(artist: Artist): Result<Unit> {
        return try {
            val id = artist.id.ifEmpty { UUID.randomUUID().toString() }
            firestore.collection("artists").document(id).set(artist.copy(id = id)).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateArtist(artist: Artist): Result<Unit> {
        return try {
            firestore.collection("artists").document(artist.id).set(artist).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteArtist(id: String): Result<Unit> {
        return try {
            firestore.collection("artists").document(id).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ─── Image Management ─────────────────────────────────────────────────────

    override suspend fun uploadImage(imageBytes: ByteArray, fileName: String): Result<String> {
        return try {
            if (imageBytes.isEmpty()) return Result.failure(Exception("Image data is empty"))
            
            val storageRef = storage.reference.child("sculptures/${UUID.randomUUID()}_$fileName")
            storageRef.putBytes(imageBytes).await()
            val downloadUrl = storageRef.downloadUrl.await()
            
            Result.success(downloadUrl.toString())
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(e)
        }
    }

    override suspend fun deleteImage(imageUrl: String): Result<Unit> {
        return try {
            if (imageUrl.isEmpty()) return Result.success(Unit)
            
            // Safety check: only attempt to get reference if it looks like a Firebase URL
            if (imageUrl.startsWith("https://firebasestorage.googleapis.com")) {
                val storageRef = storage.getReferenceFromUrl(imageUrl)
                storageRef.delete().await()
            }
            Result.success(Unit)
        } catch (e: Exception) {
            // We log but don't fail the operation if an image cleanup fails
            e.printStackTrace()
            Result.success(Unit) 
        }
    }

    override suspend fun trackInquiry(sculptureId: String, artistId: String, buyerId: String): Result<Unit> {
        return try {
            val id = UUID.randomUUID().toString()
            val inquiry = Inquiry(
                id = id,
                sculptureId = sculptureId,
                artistId = artistId,
                buyerId = buyerId,
                timestamp = System.currentTimeMillis()
            )
            firestore.collection("inquiries").document(id).set(inquiry).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun recordView(sculptureId: String): Result<Unit> {
        return try {
            firestore.collection("sculptures").document(sculptureId)
                .update("view_count", com.google.firebase.firestore.FieldValue.increment(1))
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun verifyArtist(artistId: String, verified: Boolean): Result<Unit> {
        return try {
            firestore.collection("artists").document(artistId)
                .update("is_verified", verified)
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun toggleFeatureSculpture(sculptureId: String, isFeatured: Boolean): Result<Unit> {
        return try {
            firestore.collection("sculptures").document(sculptureId)
                .update("is_featured", isFeatured)
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getInquiriesForArtist(artistId: String): Flow<List<Inquiry>> = callbackFlow {
        val listener = firestore.collection("inquiries")
            .whereEqualTo("artist_id", artistId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    trySend(snapshot.toObjects(Inquiry::class.java))
                }
            }
        awaitClose { listener.remove() }
    }

    override fun getInquiriesForUser(userId: String): Flow<List<Inquiry>> = callbackFlow {
        val listener = firestore.collection("inquiries")
            .whereEqualTo("buyer_id", userId)
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    trySend(snapshot.toObjects(Inquiry::class.java))
                }
            }
        awaitClose { listener.remove() }
    }

    override suspend fun clearAllData(): Result<Unit> {
        return try {
            val collections = listOf("sculptures", "artists", "heritageStories", "collections", "inquiries", "favorites")
            for (collection in collections) {
                val snapshot = firestore.collection(collection).get().await()
                for (doc in snapshot.documents) {
                    doc.reference.delete().await()
                }
            }
            sculptureDao.clearAll()
            artistDao.clearAll()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
