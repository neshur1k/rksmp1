package com.example.angatkinmirea.presentation.auth

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.State
import androidx.lifecycle.viewModelScope
import com.example.angatkinmirea.di.AppModule
import kotlinx.coroutines.launch


class AuthViewModel : ViewModel() {

    private val repository = AppModule.authRepository

    private val _state = mutableStateOf(AuthState())
    val state: State<AuthState> = _state

    fun onEmailChange(value: String) {
        _state.value = _state.value.copy(email = value)
    }

    fun onPasswordChange(value: String) {
        _state.value = _state.value.copy(password = value)
    }

    fun login(onSuccess: () -> Unit) {

        viewModelScope.launch {

            try {
                val token = repository.login(
                    _state.value.email,
                    _state.value.password
                )

                println("TOKEN = $token")

                onSuccess()

            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    error = "Login failed: ${e.message}"
                )
            }
        }
    }
}