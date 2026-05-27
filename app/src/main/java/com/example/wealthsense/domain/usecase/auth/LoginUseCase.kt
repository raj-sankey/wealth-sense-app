package com.example.wealthsense.domain.usecase.auth

import com.example.wealthsense.domain.repository.IAuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: IAuthRepository
){
    suspend operator fun invoke(email: String, password: String) =
        repository.login(email.trim(), password)
}