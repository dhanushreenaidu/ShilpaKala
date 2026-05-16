package com.shilpakala.showcase.ui.screens.admin

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shilpakala.showcase.domain.model.Artist
import com.shilpakala.showcase.domain.repository.GalleryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class AddArtistUiState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class AddArtistViewModel @Inject constructor(
    private val repository: GalleryRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddArtistUiState())
    val uiState: StateFlow<AddArtistUiState> = _uiState.asStateFlow()

    fun submitArtist(
        name: String,
        biography: String,
        yearsOfExperienceText: String,
        specialtyStyles: List<String>,
        workshopLocation: String,
        contactNumber: String,
        imageUri: Uri?
    ) {
        viewModelScope.launch {
            _uiState.value = AddArtistUiState(isLoading = true)
            
            try {
                val yearsOfExperience = yearsOfExperienceText.toIntOrNull() ?: 0
                var photoUrl = ""
                
                // Upload image if selected
                if (imageUri != null) {
                    val bytes = context.contentResolver.openInputStream(imageUri)?.use { it.readBytes() }
                    if (bytes != null) {
                        val result = repository.uploadImage(bytes, "artist_${System.currentTimeMillis()}.jpg")
                        result.onSuccess { url -> photoUrl = url }
                              .onFailure { throw it }
                    }
                }
                
                // Create the Artist object
                val artist = Artist(
                    id = "AR_${UUID.randomUUID().toString().substring(0, 8)}",
                    name = name,
                    photoUrl = photoUrl,
                    biography = biography,
                    yearsOfExperience = yearsOfExperience,
                    specialtyStyles = specialtyStyles,
                    workshopLocation = workshopLocation,
                    contactNumber = contactNumber,
                    portfolioStats = emptyMap()
                )
                
                // Save to database
                val result = repository.addArtist(artist)
                if (result.isSuccess) {
                    _uiState.value = AddArtistUiState(isSuccess = true)
                } else {
                    _uiState.value = AddArtistUiState(error = result.exceptionOrNull()?.message)
                }
            } catch (e: Exception) {
                _uiState.value = AddArtistUiState(error = e.message ?: "An unexpected error occurred")
            }
        }
    }
}
