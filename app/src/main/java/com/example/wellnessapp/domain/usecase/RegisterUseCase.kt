package com.example.wellnessapp.domain.usecase

import com.example.wellnessapp.data.repository.AuthRepository
import com.example.wellnessapp.domain.model.User

class RegisterUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String, name: String): Result<User> {
        return authRepository.register(email, password, name)
    }
}