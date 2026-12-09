package com.example.musicaapp

import android.app.Application
import com.example.musicaapp.data.local.TokenManager
import com.example.musicaapp.data.remote.NetworkModule
import com.example.musicaapp.di.AppContainer

class MusicaApp: Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()

        val tokenManager = TokenManager(this)

        val apiService = NetworkModule.createApi(tokenManager)

        container = AppContainer(apiService, tokenManager)
    }
}