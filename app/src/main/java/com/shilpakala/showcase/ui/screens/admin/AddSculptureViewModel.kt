package com.shilpakala.showcase.ui.screens.admin

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shilpakala.showcase.domain.model.Artist
import com.shilpakala.showcase.domain.model.Sculpture
import com.shilpakala.showcase.domain.repository.GalleryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class AddSculptureUiState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class AddSculptureViewModel @Inject constructor(
    private val repository: GalleryRepository,
    private val authRepository: com.shilpakala.showcase.domain.repository.AuthRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddSculptureUiState())
    val uiState: StateFlow<AddSculptureUiState> = _uiState.asStateFlow()

    private var currentArtistId: String? = null

    init {
        viewModelScope.launch {
            authRepository.currentUser.collect { user ->
                if (user != null) {
                    repository.getArtistByUserId(user.id).collect { artist ->
                        currentArtistId = artist?.id
                    }
                }
            }
        }
    }

    fun getCurrentArtistId(): String? = currentArtistId

    fun submitSculpture(
        title: String,
        description: String,
        material: String,
        dimensions: String,
        weight: String,
        priceText: String,
        passedArtistId: String,
        category: String,
        heritageStyle: String,
        tags: List<String>,
        imageUris: List<Uri>,
        timelineStages: List<com.shilpakala.showcase.domain.model.TimelineStage>,
        story: String = ""
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            try {
                // Ensure we have an artist ID
                val artistId = if (passedArtistId.isEmpty()) {
                    val user = authRepository.getSignedInUser() ?: throw Exception("User not logged in")
                    val artist = repository.getArtistByUserId(user.id).first()
                    
                    if (artist == null) {
                        // Auto-create artist profile to allow publishing
                        val newArtistId = "ART_${UUID.randomUUID().toString().substring(0, 8).uppercase()}"
                        val newArtist = Artist(
                            id = newArtistId,
                            userId = user.id,
                            name = user.name,
                            biography = "Artisan at Shilpa-Kala Showcase."
                        )
                        repository.addArtist(newArtist).getOrThrow()
                        newArtistId
                    } else {
                        artist.id
                    }
                } else passedArtistId
                // Clean price text (remove currency symbols, commas, etc)
                val cleanPrice = priceText.replace(Regex("[^\\d.]"), "")
                val price = cleanPrice.toDoubleOrNull() ?: 0.0
                val uploadedImageUrls = mutableListOf<String>()
                
                // Upload main images to Storage first
                for (uri in imageUris) {
                    if (uri.toString().startsWith("http")) {
                        uploadedImageUrls.add(uri.toString())
                        continue
                    }
                    val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                    if (bytes != null) {
                        val result = repository.uploadImage(bytes, "sculptures/${UUID.randomUUID()}.jpg")
                        result.onSuccess { url -> uploadedImageUrls.add(url) }
                              .onFailure { throw it }
                    }
                }

                // Process timeline images
                val processedTimeline = timelineStages.map { stage ->
                    if (stage.imageUrl.isNotEmpty() && !stage.imageUrl.startsWith("http")) {
                        val uri = Uri.parse(stage.imageUrl)
                        val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                        val url = if (bytes != null) {
                            repository.uploadImage(bytes, "timelines/${UUID.randomUUID()}.jpg").getOrThrow()
                        } else stage.imageUrl
                        stage.copy(imageUrl = url)
                    } else stage
                }
                
                // Create the Sculpture object
                val sculpture = Sculpture(
                    id = "SK_${UUID.randomUUID().toString().substring(0, 8).uppercase()}",
                    title = title,
                    artistId = artistId,
                    images = uploadedImageUrls,
                    category = category,
                    material = material,
                    description = description,
                    dimensions = dimensions,
                    weight = weight,
                    price = price,
                    heritageStyle = heritageStyle,
                    story = story,
                    timelineStages = processedTimeline,
                    tags = tags,
                    createdAt = System.currentTimeMillis(),
                    updatedAt = System.currentTimeMillis()
                )
                
                // Save to Firestore
                val result = repository.addSculpture(sculpture)
                if (result.isSuccess) {
                    _uiState.update { it.copy(isLoading = false, isSuccess = true) }
                } else {
                    _uiState.update { it.copy(isLoading = false, error = result.exceptionOrNull()?.message) }
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message ?: "An unexpected error occurred") }
            }
        }
    }
}
