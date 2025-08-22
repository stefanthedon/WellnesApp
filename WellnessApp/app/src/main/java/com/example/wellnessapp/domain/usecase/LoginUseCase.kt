package com.example.wellnessapp.domain.usecase

import com.example.wellnessapp.data.repository.AuthRepository
import com.example.wellnessapp.domain.model.User

class LoginUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String): Result<User> {
        return authRepository.login(email, password)
    }
}