package com.example.musicaapp.data.repository

import com.example.musicaapp.data.ApiResult
import com.example.musicaapp.data.local.TokenManager
import com.example.musicaapp.data.remote.MusicaAppService
import com.example.musicaapp.data.remote.dto.AuthResponse
import com.example.musicaapp.data.remote.dto.LoginRequest
import com.example.musicaapp.data.remote.dto.MessageResponse
import com.example.musicaapp.data.remote.dto.RegisterRequest
import com.example.musicaapp.data.safeApiCall

class AuthRepository(
    private val api: MusicaAppService,
    private val tokenManager: TokenManager,
) {
    suspend fun login(email: String, password: String): ApiResult<AuthResponse> {
        val result = safeApiCall {
            api.login(LoginRequest(email = email, password = password))
        }
        return when (result) {
            is ApiResult.Success -> {
                result.data.token?.let { tokenManager.saveToken(it) }
                result
            }
            is ApiResult.Error -> result
        }
    }

    suspend fun register(nombre: String, email: String, password: String): ApiResult<AuthResponse> {
        val result = safeApiCall {
            api.register(RegisterRequest(nombre = nombre, email = email, password = password))
        }
        return when (result) {
            is ApiResult.Success -> {
                result.data.token?.let { tokenManager.saveToken(it) }
                result
            }
            is ApiResult.Error -> result
        }
    }

    suspend fun logout() {
        safeApiCall { api.logout() }
        tokenManager.clearToken()
    }
}