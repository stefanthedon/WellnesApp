package com.example.wellnessapp.domain.usecase

import com.example.wellnessapp.data.repository.AppointmentRepository
import com.example.wellnessapp.domain.model.Appointment

class BookAppointmentUseCase(private val appointmentRepository: AppointmentRepository) {
    suspend operator fun invoke(appointment: Appointment): Result<Appointment> {
        return appointmentRepository.bookAppointment(appointment)
    }
}
