package com.example.angatkinmirea.data.repository

import com.example.angatkinmirea.data.remote.api.AuthApi
import com.example.angatkinmirea.data.remote.dto.LoginRequest

class AuthRepository(
    private val api: AuthApi
) {

    suspend fun login(email: String, password: String): String {
        val response = api.login(
            LoginRequest(email, password)
        )
        return response.token
    }
}