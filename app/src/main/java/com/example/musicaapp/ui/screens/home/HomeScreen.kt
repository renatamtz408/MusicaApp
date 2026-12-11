package com.example.musicaapp.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onLogout: () -> Unit,
    onNavigateToCategorias: () -> Unit,
    onNavigateToPlatillos: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Bienvenido", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = onNavigateToCategorias, modifier = Modifier.fillMaxWidth()) {
            Text("Ver Categorías")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onNavigateToPlatillos, modifier = Modifier.fillMaxWidth()) {
            Text("Ver Platillos")
        }
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedButton(onClick = onLogout, modifier = Modifier.fillMaxWidth()) {
            Text("Cerrar Sesión", color = MaterialTheme.colorScheme.error)
        }
    }
}