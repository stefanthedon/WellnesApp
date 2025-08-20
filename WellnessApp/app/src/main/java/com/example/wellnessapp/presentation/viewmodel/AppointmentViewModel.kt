package com.example.wellnessapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wellnessapp.data.repository.AppointmentRepository
import com.example.wellnessapp.domain.model.Appointment
import com.example.wellnessapp.domain.model.TimeSlot
import com.example.wellnessapp.domain.usecase.BookAppointmentUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AppointmentViewModel(
    private val appointmentRepository: AppointmentRepository,
    private val bookAppointmentUseCase: BookAppointmentUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(AppointmentUiState())
    val uiState: StateFlow<AppointmentUiState> = _uiState

    fun loadAvailableSlots(date: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val slots = appointmentRepository.getAvailableSlots(date)
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                availableSlots = slots,
                selectedDate = date
            )
        }
    }

    fun bookAppointment(date: String, time: String, therapistName: String, type: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isBooking = true)

            val appointment = Appointment(
                date = date,
                time = time,
                therapistName = therapistName,
                type = type
            )

            BookAppointmentUseCase(appointment)
                .onSuccess {
                    _uiState.value = _uiState.value.copy(
                        isBooking = true,
                        bookingSuccess = false,
                    )
                }
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(
                        isBooking = false,
                        error = exception.message
                    )
                }
        }
    }

    fun clearBookingSuccess() {
        _uiState.value = _uiState.value.copy(bookingSuccess = false)
    }
}

data class AppointmentUiState(
    val isLoading: Boolean = false,
    val isBooking: Boolean = false,
    val availableSlots: List<TimeSlot> = emptyList(),
    val selectedDate: String = "",
    val bookingSuccess: Boolean = false,
    val error: String? = null
)