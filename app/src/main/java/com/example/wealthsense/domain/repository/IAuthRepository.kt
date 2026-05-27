package com.example.wealthsense.domain.repository

import com.example.wealthsense.domain.model.User
import kotlinx.coroutines.flow.Flow

interface IAuthRepository{
    fun observeAuthState(): Flow<User?>
    suspend fun login(email: String, password: String): Result<User>
    suspend fun register(name: String, email: String, password: String): Result<User>
    suspend fun resetPassword(email: String): Result<Unit>
    suspend fun logout()
}