package com.yourname.wellnessapp.domain.usecase

import com.yourname.wellnessapp.data.repository.AuthRepository
import com.yourname.wellnessapp.domain.model.User

class LoginUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String): Result<User> {
        return authRepository.login(email, password)
    }
}