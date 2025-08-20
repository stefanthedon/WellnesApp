package com.yourname.wellnessapp.data.repository

import com.yourname.wellnessapp.domain.model.User
import kotlinx.coroutines.delay

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<User>
    suspend fun register(email: String, password: String, name: String): Result<User>
    suspend fun logout(): Result<Unit>
    suspend fun getCurrentUser(): User?
}

class AuthRepositoryImpl : AuthRepository {
    override suspend fun login(email: String, password: String): Result<User> {
        return try {
            delay(2000) // Simulate network call
            if (email.isNotBlank() && password.length >= 6) {
                Result.success(User(id = "1", name = "John Doe", email = email))
            } else {
                Result.failure(Exception("Invalid credentials"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun register(email: String, password: String, name: String): Result<User> {
        return try {
            delay(2000)
            Result.success(User(id = "1", name = name, email = email))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun logout(): Result<Unit> {
        return Result.success(Unit)
    }

    override suspend fun getCurrentUser(): User? {
        // Mock check - in real app, check stored token/session
        return null // Return null to show login screen
    }
}