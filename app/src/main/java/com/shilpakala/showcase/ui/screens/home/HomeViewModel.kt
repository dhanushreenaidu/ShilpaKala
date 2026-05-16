package com.shilpakala.showcase.ui.screens.home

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
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val isLoading: Boolean = true,
    val featuredSculptures: List<Sculpture> = emptyList(),
    val recentSculptures: List<Sculpture> = emptyList(),
    val featuredArtists: List<Artist> = emptyList(),
    val categories: List<String> = listOf(
        "All", "Stone", "Wood", "Bronze", "Terracotta", "Marble", "Granite"
    ),
    val selectedCategory: String = "All",
    val filteredSculptures: List<Sculpture> = emptyList(),
    val currentUser: User? = null,
    val artistProfile: Artist? = null,
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val galleryRepository: GalleryRepository,
    private val authRepository: AuthRepository,
    private val dataSeeder: com.shilpakala.showcase.util.DataSeeder
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadData()
        observeUser()
    }

    private fun observeUser() {
        viewModelScope.launch {
            authRepository.currentUser
                .catch { e -> _uiState.update { it.copy(error = e.message) } }
                .collect { user ->
                    _uiState.update { it.copy(currentUser = user) }
                    if (user?.role == Role.ARTIST) {
                        observeArtistProfile(user.id)
                    }
                }
        }
    }

    private fun observeArtistProfile(userId: String) {
        viewModelScope.launch {
            galleryRepository.getArtistByUserId(userId).collect { profile ->
                _uiState.update { it.copy(artistProfile = profile) }
            }
        }
    }

    private fun loadData() {
        viewModelScope.launch {
            // Load featured sculptures
            galleryRepository.getFeaturedSculptures()
                .catch { e -> _uiState.update { it.copy(error = e.message) } }
                .collect { sculptures ->
                    _uiState.update { state ->
                        state.copy(
                            featuredSculptures = sculptures,
                            isLoading = false
                        )
                    }
                }
        }
        viewModelScope.launch {
            // Load all sculptures for recent/filtered
            galleryRepository.getAllSculptures()
                .catch { }
                .collect { sculptures ->
                    allLoadedSculptures = sculptures
                    _uiState.update { state ->
                        state.copy(
                            recentSculptures = sculptures.take(10),
                            filteredSculptures = applyFilter(sculptures, state.selectedCategory)
                        )
                    }
                }
        }
        viewModelScope.launch {
            galleryRepository.getFeaturedArtists()
                .catch { }
                .collect { artists ->
                    _uiState.update { it.copy(featuredArtists = artists) }
                }
        }
    }

    private var allLoadedSculptures: List<Sculpture> = emptyList()

    fun selectCategory(category: String) {
        _uiState.update { state ->
            state.copy(
                selectedCategory = category,
                filteredSculptures = applyFilter(allLoadedSculptures, category)
            )
        }
    }

    private fun applyFilter(sculptures: List<Sculpture>, category: String): List<Sculpture> {
        return if (category == "All") sculptures
        else sculptures.filter { it.category.equals(category, ignoreCase = true) }
    }

    fun refresh() {
        _uiState.update { it.copy(isLoading = true) }
        loadData()
    }

    fun isArtist(): Boolean = _uiState.value.currentUser?.role == Role.ARTIST
    fun isAdmin(): Boolean = _uiState.value.currentUser?.role == Role.ADMIN
}
