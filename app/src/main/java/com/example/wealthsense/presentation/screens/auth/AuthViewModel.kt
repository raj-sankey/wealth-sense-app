package com.example.wealthsense.presentation.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wealthsense.domain.model.User
import com.example.wealthsense.domain.repository.IAuthRepository
import com.example.wealthsense.domain.usecase.auth.LoginUseCase
import com.example.wealthsense.domain.usecase.auth.RegisterUseCase
import com.example.wealthsense.domain.usecase.auth.ResetPasswordUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


// Auth State
sealed class AuthState{
    object Loading : AuthState()
    object Unauthenticate: AuthState()
    data class Authenticate(val user: User): AuthState()
}

// ── UI State (form feedback) ─────────────────────────
data class AuthUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null,
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: IAuthRepository,
    private val loginUseCase: LoginUseCase,
    private val registerUseCase: RegisterUseCase,
    private val resetPasswordUseCase: ResetPasswordUseCase,
): ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Loading)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    private  val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    init {
        observeAuthState()
    }

    private fun observeAuthState() {
        viewModelScope.launch {
            authRepository.observeAuthState().collect { user ->
                _authState.value = if (user != null)
                    AuthState.Authenticate(user)
                else
                    AuthState.Unauthenticate
            }
        }
    }

    fun login (email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)
            loginUseCase(email, password)
                .onSuccess {
                    _uiState.value = AuthUiState()
                }
                .onFailure {e ->
                    _uiState.value = AuthUiState(errorMessage = e.message)
                }

        }
    }

    fun register (name: String, email: String, password: String){
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)
            registerUseCase(name, email, password)
                .onSuccess {
                    _uiState.value = AuthUiState()
                }
                .onFailure {e ->
                    _uiState.value = AuthUiState(errorMessage = e.message)
                }
        }

    }

    fun resetPassword(email: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)
            resetPasswordUseCase(email)
                .onSuccess {
                    _uiState.value = AuthUiState(
                        successMessage = "Reset link sent! Check your inbox."
                    )
                }
                .onFailure { e ->
                    _uiState.value = AuthUiState(errorMessage = e.message)
                }
        }
    }

    fun logout() {
        viewModelScope.launch { authRepository.logout() }
    }

    fun clearMessages() {
        _uiState.value = AuthUiState()
    }
}











