package com.example.wealthsense.domain.usecase.auth

import com.example.wealthsense.domain.repository.IAuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: IAuthRepository
) {
    suspend operator fun invoke(name: String, email: String, password: String) =
        repository.register(name.trim(), email.trim(), password)
}