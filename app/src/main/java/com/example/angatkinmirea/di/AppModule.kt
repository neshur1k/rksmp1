package com.example.angatkinmirea.di

import com.example.angatkinmirea.data.remote.api.RetrofitInstance
import com.example.angatkinmirea.data.repository.AuthRepository

object AppModule {

    private val authApi = RetrofitInstance.authApi

    val authRepository = AuthRepository(authApi)
}