package com.example.musicaapp.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey

enum class TopLevelDestination (
    val route: NavKey,
    val icon: ImageVector,
    val label: String

){
    HOME(HomeKey, Icons.Default.Home, "Inicio"),
    CATEGORIAS(CategoriasListKey, Icons.Default.List, "Categorias"),
    PLATILLOS(PlatillosListKey, Icons.Default.Restaurant, "Platillos")
}