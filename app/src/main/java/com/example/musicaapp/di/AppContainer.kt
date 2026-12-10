package com.example.musicaapp.di

import MusicaAppService
import android.content.Context
import com.example.musicaapp.data.local.TokenManager
import com.example.musicaapp.data.remote.NetworkModule
import com.example.musicaapp.data.repository.AuthRepository
import com.example.musicaapp.data.repository.CancionRepository
import com.example.musicaapp.data.repository.CantanteRepository

class AppContainer(context: Context) {
    val tokenManager = TokenManager(context)
    private val api: MusicaAppService = NetworkModule.createApi(tokenManager)

    val authRepository = AuthRepository(api, tokenManager)
    val cantanteRepository = CantanteRepository(api)
    val cancionRepository = CancionRepository(api)
}