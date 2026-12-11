package com.example.musicaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.musicaapp.ui.navigation.AppNavGraph
import com.example.musicaapp.ui.theme.MusicaAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val appContainer = (application as MusicaApp).container

        setContent {
            MusicaAppTheme {
                AppNavGraph(container = appContainer)
            }
        }
    }
}

