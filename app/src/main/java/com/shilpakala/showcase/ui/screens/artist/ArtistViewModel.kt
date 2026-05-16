package com.shilpakala.showcase.ui.screens.artist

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

data class ArtistUiState(
    val artist: Artist? = null,
    val sculptures: List<Sculpture> = emptyList(),
    val currentUser: User? = null,
    val isLoading: Boolean = true,
    val isDeleting: Boolean = false,
    val deleteSuccess: Boolean = false,
    val error: String? = null
) {
    val canEdit: Boolean get() = currentUser != null &&
        (currentUser.role == Role.ADMIN || currentUser.role == Role.ARTIST)
}

@HiltViewModel
class ArtistViewModel @Inject constructor(
    private val repository: GalleryRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ArtistUiState())
    val uiState: StateFlow<ArtistUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            authRepository.currentUser.collect { user ->
                _uiState.update { it.copy(currentUser = user) }
            }
        }
    }

    fun loadArtist(id: String) {
        if (id.isEmpty()) {
            _uiState.update { it.copy(isLoading = false, error = "Invalid Artist ID") }
            return
        }

        // ── Artist observation with error handling ────────────────────────
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            repository.getArtistById(id)
                .catch { e -> 
                    _uiState.update { it.copy(isLoading = false, error = e.message) } 
                }
                .collect { artist ->
                    _uiState.update { it.copy(artist = artist, isLoading = false) }
                }
        }
        
        // ── Sculptures observation with error handling ────────────────────
        viewModelScope.launch {
            _uiState
                .map { it.artist?.id }
                .distinctUntilChanged()
                .collectLatest { artistId ->
                    if (!artistId.isNullOrEmpty()) {
                        repository.getSculpturesByArtist(artistId)
                            .catch { /* Silently handle or log */ }
                            .collect { sculptures ->
                                _uiState.update { it.copy(sculptures = sculptures) }
                            }
                    }
                }
        }
    }

    fun deleteArtist() {
        val id = _uiState.value.artist?.id ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(isDeleting = true) }
            val result = repository.deleteArtist(id)
            if (result.isSuccess) {
                _uiState.update { it.copy(isDeleting = false, deleteSuccess = true) }
            } else {
                _uiState.update { it.copy(isDeleting = false, error = result.exceptionOrNull()?.message) }
            }
        }
    }
}
