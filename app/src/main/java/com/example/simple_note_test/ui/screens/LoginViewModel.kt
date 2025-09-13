package com.example.simple_note_test.ui.screens

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.simple_note_test.data.local.TokenStorage
import com.example.simple_note_test.data.models.LoginRequest
import com.example.simple_note_test.data.repos.AuthRepository
import com.example.simple_note_test.util.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val tokenStorage: TokenStorage
) : ViewModel() {
    init {
        Log.d("LoginViewModel", "LoginViewModel created")
    }

    private val _loginState = MutableStateFlow<NetworkResult<Boolean>>(NetworkResult.Idle)
    val loginState: StateFlow<NetworkResult<Boolean>> = _loginState

    fun login(email: String, password: String) {
        // Input validation
        if (email.isBlank() || password.isBlank()) {
            _loginState.value = NetworkResult.Error("Email and password must not be empty")
            return
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _loginState.value = NetworkResult.Error("Invalid email address")
            return
        }
        viewModelScope.launch {
            _loginState.value = NetworkResult.Loading
            try {
                val response = authRepository.login(LoginRequest(email, password))
                tokenStorage.saveTokens(response.access, response.refresh)
                _loginState.value = NetworkResult.Success(true)
            } catch (e: Exception) {
                _loginState.value = NetworkResult.Error(e.message ?: "Unknown error")
            }
        }
    }
}
