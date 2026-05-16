package com.shilpakala.showcase.ui.screens.artist

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shilpakala.showcase.domain.model.Artist
import com.shilpakala.showcase.domain.repository.AuthRepository
import com.shilpakala.showcase.domain.repository.GalleryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProfileEditUiState(
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null,
    val artist: Artist? = null
)

@HiltViewModel
class ArtistProfileEditViewModel @Inject constructor(
    private val galleryRepository: GalleryRepository,
    private val authRepository: AuthRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileEditUiState(isLoading = true))
    val uiState: StateFlow<ProfileEditUiState> = _uiState.asStateFlow()

    init {
        loadArtistProfile()
    }

    private fun loadArtistProfile() {
        viewModelScope.launch {
            val userId = authRepository.getSignedInUser()?.id ?: run {
                _uiState.update { it.copy(isLoading = false, error = "Not signed in") }
                return@launch
            }
            galleryRepository.getArtistByUserId(userId)
                .catch { e -> _uiState.update { it.copy(isLoading = false, error = e.message) } }
                .collect { artist ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            artist = artist ?: Artist(userId = userId)
                        )
                    }
                }
        }
    }

    fun saveProfile(
        name: String,
        biography: String,
        workshopLocation: String,
        yearsOfExperience: Int,
        specialtyStyles: List<String>,
        contactNumber: String,
        socialLinks: Map<String, String>,
        profileImageUri: Uri?
    ) {
        val current = _uiState.value.artist ?: return
        val userId = authRepository.getSignedInUser()?.id ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, error = null) }
            try {
                var photoUrl = current.photoUrl
                // Upload new profile image if selected
                profileImageUri?.let { uri ->
                    val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                    if (bytes != null) {
                        val result = galleryRepository.uploadImage(bytes, "profile_${userId}.jpg")
                        result.onSuccess { url -> photoUrl = url }
                            .onFailure { throw it }
                    }
                }

                val updatedArtist = current.copy(
                    userId = userId,
                    name = name.trim(),
                    biography = biography.trim(),
                    workshopLocation = workshopLocation.trim(),
                    yearsOfExperience = yearsOfExperience,
                    specialtyStyles = specialtyStyles,
                    contactNumber = contactNumber.trim(),
                    socialLinks = socialLinks,
                    photoUrl = photoUrl
                )

                val result = if (current.id.isEmpty()) {
                    galleryRepository.addArtist(updatedArtist)
                } else {
                    galleryRepository.updateArtist(updatedArtist)
                }

                if (result.isSuccess) {
                    _uiState.update { it.copy(isSaving = false, isSuccess = true) }
                } else {
                    _uiState.update { it.copy(isSaving = false, error = result.exceptionOrNull()?.message ?: "Save failed") }
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(isSaving = false, error = e.message ?: "An error occurred") }
            }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}
