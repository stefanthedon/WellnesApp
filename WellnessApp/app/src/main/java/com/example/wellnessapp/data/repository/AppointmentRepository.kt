package com.yourname.wellnessapp.data.repository

import com.yourname.wellnessapp.domain.model.Appointment
import com.yourname.wellnessapp.domain.model.TimeSlot
import kotlinx.coroutines.delay

interface AppointmentRepository {
    suspend fun getAvailableSlots(date: String): List<TimeSlot>
    suspend fun bookAppointment(appointment: Appointment): Result<Appointment>
    suspend fun getUserAppointments(): List<Appointment>
}

class AppointmentRepositoryImpl : AppointmentRepository {
    private val appointments = mutableListOf<Appointment>()

    override suspend fun getAvailableSlots(date: String): List<TimeSlot> {
        delay(1000)
        return listOf(
            TimeSlot("09:00", true),
            TimeSlot("10:00", false),
            TimeSlot("11:00", true),
            TimeSlot("14:00", true),
            TimeSlot("15:00", false),
            TimeSlot("16:00", true)
        )
    }

    override suspend fun bookAppointment(appointment: Appointment): Result<Appointment> {
        return try {
            delay(1500)
            appointments.add(appointment)
            Result.success(appointment)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getUserAppointments(): List<Appointment> {
        delay(1000)
        return appointments
    }
}