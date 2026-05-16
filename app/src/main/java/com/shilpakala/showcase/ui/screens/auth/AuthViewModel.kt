package com.shilpakala.showcase.ui.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shilpakala.showcase.domain.model.User
import com.shilpakala.showcase.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthUiState(
    val isLoading: Boolean = true, // Start as true to wait for initial session check
    val user: User? = null,
    val error: String? = null,
    val isSuccess: Boolean = false,
    val successMessage: String? = null,
    val favoriteCount: Int = 0,
    val collectionCount: Int = 0,
    val inquiryCount: Int = 0
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val galleryRepository: com.shilpakala.showcase.domain.repository.GalleryRepository,
    private val dataSeeder: com.shilpakala.showcase.util.DataSeeder
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            authRepository.currentUser
                .catch { e -> _uiState.update { it.copy(error = e.message, isLoading = false) } }
                .collect { user ->
                    _uiState.update { it.copy(user = user, isLoading = false) }
                    if (user != null) {
                        fetchUserStats(user.id)
                    }
                }
        }
    }

    private fun fetchUserStats(userId: String) {
        viewModelScope.launch {
            galleryRepository.getFavoriteSculptureIds(userId).collect { ids ->
                _uiState.update { it.copy(favoriteCount = ids.size) }
            }
        }
        viewModelScope.launch {
            galleryRepository.getAllCollections().collect { collections ->
                _uiState.update { it.copy(collectionCount = collections.size) }
            }
        }
        viewModelScope.launch {
            galleryRepository.getInquiriesForUser(userId).collect { inquiries ->
                _uiState.update { it.copy(inquiryCount = inquiries.size) }
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val result = kotlinx.coroutines.withTimeout(30000) {
                    authRepository.login(email, password)
                }
                _uiState.value = if (result.isSuccess) {
                    _uiState.value.copy(isLoading = false, isSuccess = true, user = result.getOrNull())
                } else {
                    _uiState.value.copy(isLoading = false, error = friendlyError(result.exceptionOrNull()?.message))
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(isLoading = false, error = friendlyError(e.message))
            }
        }
    }

    fun signup(name: String, email: String, password: String, isArtist: Boolean) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val result = kotlinx.coroutines.withTimeout(30000) {
                    authRepository.signup(name, email, password, isArtist)
                }
                _uiState.value = if (result.isSuccess) {
                    _uiState.value.copy(isLoading = false, isSuccess = true, user = result.getOrNull())
                } else {
                    _uiState.value.copy(isLoading = false, error = friendlyError(result.exceptionOrNull()?.message))
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(isLoading = false, error = friendlyError(e.message))
            }
        }
    }

    fun forgotPassword(email: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val result = kotlinx.coroutines.withTimeout(20000) {
                    authRepository.resetPassword(email)
                }
                _uiState.value = if (result.isSuccess) {
                    _uiState.value.copy(isLoading = false, isSuccess = true, successMessage = "Reset email sent! Check your inbox.")
                } else {
                    _uiState.value.copy(isLoading = false, error = friendlyError(result.exceptionOrNull()?.message))
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(isLoading = false, error = friendlyError(e.message))
            }
        }
    }

    fun signInWithGoogle(idToken: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val result = kotlinx.coroutines.withTimeout(30000) {
                    authRepository.signInWithGoogle(idToken)
                }
                _uiState.value = if (result.isSuccess) {
                    _uiState.value.copy(isLoading = false, isSuccess = true, user = result.getOrNull())
                } else {
                    _uiState.value.copy(isLoading = false, error = friendlyError(result.exceptionOrNull()?.message))
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(isLoading = false, error = friendlyError(e.message))
            }
        }
    }

    fun continueAsGuest() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val result = kotlinx.coroutines.withTimeout(20000) {
                    authRepository.continueAsGuest()
                }
                _uiState.value = if (result.isSuccess) {
                    _uiState.value.copy(isLoading = false, isSuccess = true, user = result.getOrNull())
                } else {
                    _uiState.value.copy(isLoading = false, error = friendlyError(result.exceptionOrNull()?.message))
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(isLoading = false, error = friendlyError(e.message))
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
            _uiState.value = AuthUiState(isLoading = false) // Reset to initial state
        }
    }

    fun seedDemoData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                dataSeeder.clearAndSeed()
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    successMessage = "Heritage Gallery Populated Successfully!"
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Seeding failed: ${e.message}"
                )
            }
        }
    }

    fun factoryReset() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                galleryRepository.clearAllData()
                authRepository.clearAllUsers()
                logout()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Reset failed: ${e.message}"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    private fun friendlyError(message: String?): String {
        return when {
            message == null -> "Something went wrong. Please try again."
            message.contains("timed out", ignoreCase = true) -> "Request timed out. Please check your internet connection."
            message.contains("password", ignoreCase = true) -> "Incorrect password. Please try again."
            message.contains("no user record", ignoreCase = true) -> "No account found with this email."
            message.contains("email address is already in use", ignoreCase = true) -> "An account already exists with this email."
            message.contains("badly formatted", ignoreCase = true) -> "Please enter a valid email address."
            message.contains("network", ignoreCase = true) -> "Network error. Check your connection."
            else -> message
        }
    }
}
