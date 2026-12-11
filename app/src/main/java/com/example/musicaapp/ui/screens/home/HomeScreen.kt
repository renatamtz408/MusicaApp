package com.example.musicaapp.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


@Composable
fun HomeScreen(
    onLogout: () -> Unit,
    onNavigateToCategorias: () -> Unit,
    onNavigateToPlatillos: () -> Unit
) {
    val warmCream = Color(0xFFFBE9DC)
    val terracotta = Color(0xFFC85A32)
    val deepCocoa = Color(0xFF3E2318)
    val softIvory = Color(0xFFFFFBF7)

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = warmCream
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Bienvenido",
                style = MaterialTheme.typography.headlineMedium,
                color = deepCocoa
            )
            Spacer(modifier = Modifier.height(32.dp))

            Button(onClick = onNavigateToCategorias, modifier = Modifier.fillMaxWidth()) {
                Text("Ver Categorías")
            }
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onNavigateToPlatillos,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = terracotta)
            ) {
                Text("Ver Platillos")
            }
            Spacer(modifier = Modifier.height(32.dp))

            OutlinedButton(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = deepCocoa)
            ) {
                Text("Cerrar Sesión", color = MaterialTheme.colorScheme.error)
            }
        }
    }
}