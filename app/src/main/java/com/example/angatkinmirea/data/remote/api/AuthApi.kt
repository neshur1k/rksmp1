package com.example.angatkinmirea.data.remote.api

import com.example.angatkinmirea.data.remote.dto.AuthResponse
import com.example.angatkinmirea.data.remote.dto.LoginRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): AuthResponse
}