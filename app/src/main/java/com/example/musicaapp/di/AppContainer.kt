package com.example.musicaapp.di

import MusicaAppService
import com.example.musicaapp.data.local.TokenManager
import com.example.musicaapp.data.repository.CancionRepository
import com.example.musicaapp.data.repository.CantanteRepository

class AppContainer(
    apiService: MusicaAppService,
    tokenManager: TokenManager
) {
    //repositorios
    val authRepository: AuthRepository = AuthRepository(apiService, tokenManager)
    val cantanteRepository: CantanteRepository = CantanteRepository(apiService)
    val cancionRepository: CancionRepository = CancionRepository(apiService)
}