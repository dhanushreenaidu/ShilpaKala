package com.shilpakala.showcase.ui.screens.artisans

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shilpakala.showcase.domain.model.Artist
import com.shilpakala.showcase.domain.repository.GalleryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ArtisansUiState(
    val artists: List<Artist> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class ArtisansViewModel @Inject constructor(
    private val repository: GalleryRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(ArtisansUiState())
    val uiState: StateFlow<ArtisansUiState> = _uiState.asStateFlow()

    init {
        loadArtisans()
    }

    fun loadArtisans() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            repository.getAllArtists().collect { list ->
                _uiState.value = _uiState.value.copy(artists = list, isLoading = false)
            }
        }
    }
}
