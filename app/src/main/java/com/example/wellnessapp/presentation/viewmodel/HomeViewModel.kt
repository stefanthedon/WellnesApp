package com.example.wellnessapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wellnessapp.domain.model.MentalHealthTip
import com.example.wellnessapp.domain.usecase.GetMentalHealthTipsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getMentalHealthTipsUseCase: GetMentalHealthTipsUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        loadMentalHealthTips()
    }

    private fun loadMentalHealthTips() {
        viewModelScope.launch {
            val tips = getMentalHealthTipsUseCase()
            _uiState.value = _uiState.value.copy(mentalHealthTips = tips)
        }
    }
}

data class HomeUiState(
    val mentalHealthTips: List<MentalHealthTip> = emptyList()
)