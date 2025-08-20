package com.example.wellnessapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wellnessapp.data.repository.AuthRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SplashViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(SplashUiState())
    val uiState: StateFlow<SplashUiState> = _uiState

    init {
        checkAuthStatus()
    }

    private fun checkAuthStatus() {
        viewModelScope.launch {
            delay(3000) // Show splash for 3 seconds
            val currentUser = authRepository.getCurrentUser()
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                isAuthenticated = currentUser != null
            )
        }
    }
}

data class SplashUiState(
    val isLoading: Boolean = true,
    val isAuthenticated: Boolean = false
)