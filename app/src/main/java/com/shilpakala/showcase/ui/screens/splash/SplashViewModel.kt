package com.shilpakala.showcase.ui.screens.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shilpakala.showcase.util.DataSeeder
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val dataSeeder: DataSeeder
) : ViewModel() {

    private val _isSeedingCompleted = kotlinx.coroutines.flow.MutableStateFlow(false)
    val isSeedingCompleted = _isSeedingCompleted.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                dataSeeder.seedAll()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isSeedingCompleted.value = true
            }
        }
    }
}
