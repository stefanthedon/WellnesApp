package com.yourname.wellnessapp.domain.model

data class Appointment(
    val id: String = java.util.UUID.randomUUID().toString(),
    val date: String,
    val time: String,
    val therapistName: String,
    val type: String,
    val status: String = "Scheduled"
)