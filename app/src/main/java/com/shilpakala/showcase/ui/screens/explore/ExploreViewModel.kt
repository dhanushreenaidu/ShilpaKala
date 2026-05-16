package com.shilpakala.showcase.ui.screens.explore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shilpakala.showcase.domain.model.Sculpture
import com.shilpakala.showcase.domain.repository.GalleryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ExploreUiState(
    val sculptures: List<Sculpture> = emptyList(),
    val filteredSculptures: List<Sculpture> = emptyList(),
    val isLoading: Boolean = false,
    val searchQuery: String = "",
    val selectedCategory: String = "All",
    val error: String? = null
)

@HiltViewModel
class ExploreViewModel @Inject constructor(
    private val repository: GalleryRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(ExploreUiState())
    val uiState: StateFlow<ExploreUiState> = _uiState.asStateFlow()

    init {
        loadSculptures()
    }

    fun loadSculptures() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            repository.getAllSculptures().collect { list ->
                _uiState.update { 
                    it.copy(
                        sculptures = list, 
                        filteredSculptures = filterList(list, it.searchQuery, it.selectedCategory),
                        isLoading = false 
                    ) 
                }
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { 
            it.copy(
                searchQuery = query,
                filteredSculptures = filterList(it.sculptures, query, it.selectedCategory)
            ) 
        }
    }

    fun onCategoryChange(category: String) {
        _uiState.update { 
            it.copy(
                selectedCategory = category,
                filteredSculptures = filterList(it.sculptures, it.searchQuery, category)
            ) 
        }
    }

    private fun filterList(list: List<Sculpture>, query: String, category: String): List<Sculpture> {
        return list.filter {
            (category == "All" || it.category == category) &&
            (it.title.contains(query, ignoreCase = true) || it.material.contains(query, ignoreCase = true))
        }
    }
}
