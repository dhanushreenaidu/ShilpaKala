package com.shilpakala.showcase.ui.screens.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shilpakala.showcase.domain.model.Artist
import com.shilpakala.showcase.domain.model.Role
import com.shilpakala.showcase.domain.model.Sculpture
import com.shilpakala.showcase.domain.model.User
import com.shilpakala.showcase.domain.repository.AuthRepository
import com.shilpakala.showcase.domain.repository.GalleryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DetailUiState(
    val isLoading: Boolean = true,
    val sculpture: Sculpture? = null,
    val artist: Artist? = null,
    val currentUser: User? = null,
    val currentUserArtist: Artist? = null, // Added to track current user's artisan profile
    val isFavorite: Boolean = false,
    val isDeleting: Boolean = false,
    val deleteSuccess: Boolean = false,
    val error: String? = null,
    val snackbarMessage: String? = null
) {
    val canEdit: Boolean get() = currentUser?.role == Role.ADMIN || 
        (currentUser?.role == Role.ARTIST && (currentUserArtist?.id == sculpture?.artistId || sculpture?.artistId.isNullOrEmpty()))
}

@HiltViewModel
class DetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val galleryRepository: GalleryRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val sculptureId: String? = savedStateHandle["id"]

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    // Keep backward compat
    val sculpture: StateFlow<Sculpture?> = _uiState.map { it.sculpture }.stateIn(
        viewModelScope, SharingStarted.Lazily, null
    )

    init {
        loadData()
    }

    private fun loadData() {
        val id = sculptureId ?: return

        // ── User observation (separate coroutine, no nesting) ──────────────
        viewModelScope.launch {
            authRepository.currentUser.collect { user ->
                _uiState.update { it.copy(currentUser = user) }
                // Also fetch their artist profile if they are an artist
                if (user != null) {
                    galleryRepository.getArtistByUserId(user.id).collect { artistProfile ->
                        _uiState.update { it.copy(currentUserArtist = artistProfile) }
                    }
                }
            }
        }

        // ── Favorite observation (separate coroutine, uses getSignedInUser snapshot) ──
        viewModelScope.launch {
            // Re-check the user each time it changes and observe favorites independently
            authRepository.currentUser
                .distinctUntilChangedBy { it?.id }
                .collectLatest { user ->
                    if (user != null) {
                        galleryRepository.isFavorite(user.id, id).collect { fav ->
                            _uiState.update { it.copy(isFavorite = fav) }
                        }
                    } else {
                        _uiState.update { it.copy(isFavorite = false) }
                    }
                }
        }

        // ── Sculpture observation (separate coroutine, no nesting) ─────────
        viewModelScope.launch {
            galleryRepository.getSculptureById(id).collect { sculpture ->
                _uiState.update { it.copy(sculpture = sculpture, isLoading = false) }
                if (sculpture != null) {
                    galleryRepository.recordView(id)
                }
            }
        }

        // ── Artist observation — driven by sculptureId's artistId ──────────
        viewModelScope.launch {
            _uiState
                .map { it.sculpture?.artistId }
                .distinctUntilChanged()
                .collectLatest { artistId ->
                    if (!artistId.isNullOrEmpty()) {
                        galleryRepository.getArtistById(artistId).collect { artist ->
                            _uiState.update { it.copy(artist = artist) }
                        }
                    }
                }
        }
    }

    fun deleteSculpture() {
        val id = sculptureId ?: return
        val imageUrls = _uiState.value.sculpture?.images ?: emptyList()
        viewModelScope.launch {
            _uiState.update { it.copy(isDeleting = true) }
            val result = galleryRepository.deleteSculptureWithImages(id, imageUrls)
            _uiState.update {
                if (result.isSuccess) {
                    it.copy(isDeleting = false, deleteSuccess = true, snackbarMessage = "Sculpture deleted successfully")
                } else {
                    it.copy(isDeleting = false, error = result.exceptionOrNull()?.message ?: "Delete failed")
                }
            }
        }
    }

    fun toggleFavorite() {
        val userId = _uiState.value.currentUser?.id ?: return
        val id = sculptureId ?: return
        val isFav = _uiState.value.isFavorite
        viewModelScope.launch {
            if (isFav) {
                galleryRepository.removeFavorite(userId, id)
                _uiState.update { it.copy(snackbarMessage = "Removed from favorites") }
            } else {
                galleryRepository.addFavorite(userId, id)
                _uiState.update { it.copy(snackbarMessage = "Added to favorites ❤") }
            }
        }
    }

    fun trackInquiry() {
        val sculpture = _uiState.value.sculpture ?: return
        val user = _uiState.value.currentUser ?: return
        viewModelScope.launch {
            galleryRepository.trackInquiry(sculpture.id, sculpture.artistId, user.id)
        }
    }

    fun clearSnackbar() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}
