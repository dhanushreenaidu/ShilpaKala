package com.shilpakala.showcase.ui.screens.admin

import android.content.Context
import android.net.Uri
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shilpakala.showcase.domain.model.Sculpture
import com.shilpakala.showcase.domain.repository.GalleryRepository
import com.shilpakala.showcase.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

data class EditSculptureUiState(
    val isLoading: Boolean = true,
    val isSaving: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null,
    val sculpture: Sculpture? = null
)

@HiltViewModel
class EditSculptureViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: GalleryRepository,
    private val authRepository: AuthRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val sculptureId: String? = savedStateHandle["id"]
    private val _uiState = MutableStateFlow(EditSculptureUiState())
    val uiState: StateFlow<EditSculptureUiState> = _uiState.asStateFlow()

    init {
        loadSculpture()
    }

    private fun loadSculpture() {
        val id = sculptureId ?: return
        viewModelScope.launch {
            repository.getSculptureById(id)
                .catch { e -> _uiState.update { it.copy(isLoading = false, error = e.message) } }
                .first()
                .let { sculpture ->
                    _uiState.update { it.copy(isLoading = false, sculpture = sculpture) }
                }
        }
    }

    fun saveSculpture(
        title: String,
        description: String,
        material: String,
        dimensions: String,
        weight: String,
        priceText: String,
        category: String,
        heritageStyle: String,
        story: String,
        tags: List<String>,
        existingImages: List<String>,
        newImageUris: List<Uri>,
        timelineStages: List<com.shilpakala.showcase.domain.model.TimelineStage>
    ) {
        val original = _uiState.value.sculpture ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, error = null) }
            try {
                // Upload any new images
                val uploadedUrls = mutableListOf<String>()
                for (uri in newImageUris) {
                    val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                    if (bytes != null) {
                        val result = repository.uploadImage(bytes, "sculptures/${java.util.UUID.randomUUID()}.jpg")
                        result.onSuccess { url -> uploadedUrls.add(url) }
                            .onFailure { throw it }
                    }
                }

                // Process timeline images
                val processedTimeline = timelineStages.map { stage ->
                    if (stage.imageUrl.isNotEmpty() && !stage.imageUrl.startsWith("http")) {
                        val uri = Uri.parse(stage.imageUrl)
                        val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                        val url = if (bytes != null) {
                            repository.uploadImage(bytes, "timelines/${java.util.UUID.randomUUID()}.jpg").getOrThrow()
                        } else stage.imageUrl
                        stage.copy(imageUrl = url)
                    } else stage
                }

                // Ensure artistId is set if missing
                val currentUserId = authRepository.getSignedInUser()?.id ?: original.artistId
                val currentArtist = repository.getArtistByUserId(currentUserId).firstOrNull()
                val finalArtistId = if (original.artistId.isEmpty()) (currentArtist?.id ?: "") else original.artistId

                val allImages = existingImages + uploadedUrls
                val updated = original.copy(
                    title = title.trim(),
                    description = description.trim(),
                    material = material.trim(),
                    dimensions = dimensions.trim(),
                    weight = weight.trim(),
                    price = priceText.replace(Regex("[^\\d.]"), "").toDoubleOrNull() ?: original.price,
                    category = category.trim(),
                    heritageStyle = heritageStyle.trim(),
                    story = story.trim(),
                    tags = tags,
                    images = allImages,
                    timelineStages = processedTimeline,
                    artistId = finalArtistId,
                    updatedAt = System.currentTimeMillis()
                )

                val result = repository.updateSculpture(updated)
                if (result.isSuccess) {
                    _uiState.update { it.copy(isSaving = false, isSuccess = true) }
                } else {
                    _uiState.update { it.copy(isSaving = false, error = result.exceptionOrNull()?.message ?: "Update failed") }
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(isSaving = false, error = e.message ?: "An error occurred") }
            }
        }
    }

    fun removeExistingImage(url: String) {
        val current = _uiState.value.sculpture ?: return
        val updated = current.copy(images = current.images.filter { it != url })
        _uiState.update { it.copy(sculpture = updated) }
        // Optionally delete from Storage
        viewModelScope.launch {
            if (url.contains("firebasestorage.googleapis.com")) {
                repository.deleteImage(url)
            }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}
