package com.example.musicaapp.di

import android.content.Context
import com.example.musicaapp.data.local.TokenManager
import com.example.musicaapp.data.remote.MusicaAppService
import com.example.musicaapp.data.remote.NetworkModule
import com.example.musicaapp.data.repository.AuthRepository
import com.example.musicaapp.data.repository.PlatilloRepository
import com.example.musicaapp.data.repository.CategoriaRepository

class AppContainer(context: Context) {
    val tokenManager = TokenManager(context)
    private val api: MusicaAppService = NetworkModule.createApi(tokenManager)

    val authRepository = AuthRepository(api, tokenManager)
    val categoriaRepository = CategoriaRepository(api)
    val platilloRepository = PlatilloRepository(api)
}