package com.yourname.wellnessapp.domain.usecase

import com.yourname.wellnessapp.data.repository.AuthRepository
import com.yourname.wellnessapp.domain.model.User

class RegisterUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String, name: String): Result<User> {
        return authRepository.register(email, password, name)
    }
}