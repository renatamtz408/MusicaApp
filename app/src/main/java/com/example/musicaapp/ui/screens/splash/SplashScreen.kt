package com.example.musicaapp.ui.screens.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.RestaurantMenu
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.musicaapp.data.local.TokenManager
import kotlinx.coroutines.flow.firstOrNull

@Composable
fun SplashScreen(
    tokenManager: TokenManager,
    onNavigateToHome: () -> Unit,
    onNavigateToLogin: () -> Unit,
) {
    val warmCream = Color(0xFFFBE9DC)
    val softIvory = Color(0xFFFFFBF7)
    val terracotta = Color(0xFFC85A32)
    val deepCocoa = Color(0xFF3E2318)

    LaunchedEffect(Unit) {
        val token = tokenManager.token.firstOrNull()
        if (!token.isNullOrBlank()) {
            onNavigateToHome()
        } else {
            onNavigateToLogin()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().background(brush = Brush.verticalGradient(
            colors = listOf(softIvory, warmCream),
        )),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ){
        Icon(
            imageVector = Icons.Rounded.RestaurantMenu,
            contentDescription = null,
            tint = terracotta,
            modifier = Modifier.size(52.dp)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Restaurante",
            color = deepCocoa,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))
        LinearProgressIndicator(color = terracotta, trackColor = terracotta.copy(alpha = 0.2f))
    }
}