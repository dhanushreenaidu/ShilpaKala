package com.shilpakala.showcase.ui.screens.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shilpakala.showcase.domain.model.Artist
import com.shilpakala.showcase.domain.model.Sculpture
import com.shilpakala.showcase.domain.repository.GalleryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AdminDashboardUiState(
    val isLoading: Boolean = true,
    val pendingArtists: List<Artist> = emptyList(),
    val totalSculptures: Int = 0,
    val totalArtists: Int = 0,
    val recentSculptures: List<Sculpture> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class AdminDashboardViewModel @Inject constructor(
    private val repository: GalleryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AdminDashboardUiState())
    val uiState: StateFlow<AdminDashboardUiState> = _uiState.asStateFlow()

    init {
        loadAdminData()
    }

    fun loadAdminData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            val sculpturesFlow = repository.getAllSculptures()
            val artistsFlow = repository.getAllArtists()
            
            combine(sculpturesFlow, artistsFlow) { sculptures, artists ->
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        totalSculptures = sculptures.size,
                        totalArtists = artists.size,
                        recentSculptures = sculptures.take(5),
                        pendingArtists = artists.filter { !it.isVerified } // Assuming isVerified exists or adding it
                    )
                }
            }.collect()
        }
    }

    fun verifyArtist(artistId: String) {
        viewModelScope.launch {
            repository.verifyArtist(artistId, true)
        }
    }

    fun featureSculpture(sculptureId: String, feature: Boolean) {
        viewModelScope.launch {
            repository.toggleFeatureSculpture(sculptureId, feature)
        }
    }
}
