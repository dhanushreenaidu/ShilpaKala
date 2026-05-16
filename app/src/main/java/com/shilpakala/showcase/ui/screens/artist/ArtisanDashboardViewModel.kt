package com.shilpakala.showcase.ui.screens.artist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shilpakala.showcase.domain.model.Artist
import com.shilpakala.showcase.domain.model.Sculpture
import com.shilpakala.showcase.domain.model.Inquiry
import com.shilpakala.showcase.domain.repository.AuthRepository
import com.shilpakala.showcase.domain.repository.GalleryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ArtisanDashboardUiState(
    val isLoading: Boolean = true,
    val artistProfile: Artist? = null,
    val mySculptures: List<Sculpture> = emptyList(),
    val recentInquiries: List<Inquiry> = emptyList(),
    val totalViews: Int = 0,
    val totalInquiries: Int = 0,
    val mostViewedSculpture: Sculpture? = null,
    val error: String? = null
)

@HiltViewModel
class ArtisanDashboardViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val galleryRepository: GalleryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ArtisanDashboardUiState())
    val uiState: StateFlow<ArtisanDashboardUiState> = _uiState.asStateFlow()

    init {
        loadDashboardData()
    }

    fun loadDashboardData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            authRepository.currentUser.collectLatest { user ->
                if (user != null) {
                    // 1. Get Artist Profile
                    galleryRepository.getArtistByUserId(user.id)
                        .onEach { artist ->
                            if (artist != null) {
                                _uiState.update { it.copy(artistProfile = artist) }
                                
                                // 2. Get Sculptures and Inquiries
                                val sculpturesFlow = galleryRepository.getSculpturesByArtist(artist.id)
                                val inquiriesFlow = galleryRepository.getInquiriesForArtist(artist.id)
                                
                                combine(sculpturesFlow, inquiriesFlow) { sculptures, inquiries ->
                                    val totalViews = sculptures.sumOf { it.viewCount }
                                    val mostViewed = sculptures.maxByOrNull { it.viewCount }
                                    
                                    _uiState.update { state ->
                                        state.copy(
                                            mySculptures = sculptures.sortedByDescending { it.createdAt },
                                            recentInquiries = inquiries.sortedByDescending { it.timestamp }.take(5),
                                            totalViews = totalViews,
                                            totalInquiries = inquiries.size,
                                            mostViewedSculpture = mostViewed,
                                            isLoading = false
                                        )
                                    }
                                }
                                .catch { e -> 
                                    _uiState.update { it.copy(isLoading = false, error = e.message) }
                                }
                                .collect()
                            } else {
                                _uiState.update { it.copy(isLoading = false, error = "No artist profile found") }
                            }
                        }
                        .catch { e -> 
                            _uiState.update { it.copy(isLoading = false, error = e.message) }
                        }
                        .collect()
                } else {
                    _uiState.update { it.copy(isLoading = false, error = "User not logged in") }
                }
            }
        }
    }

    fun deleteSculpture(sculpture: Sculpture) {
        viewModelScope.launch {
            galleryRepository.deleteSculptureWithImages(sculpture.id, sculpture.images)
        }
    }
}
