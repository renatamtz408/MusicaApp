package com.example.musicaapp

import android.app.Application
import com.example.musicaapp.di.AppContainer

class MusicaApp : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}