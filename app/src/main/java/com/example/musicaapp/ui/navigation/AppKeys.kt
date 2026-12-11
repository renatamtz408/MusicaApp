package com.example.musicaapp.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable data object SplashKey: NavKey
@Serializable data object LoginKey: NavKey
@Serializable data object RegisterKey: NavKey
@Serializable data object HomeKey: NavKey
@Serializable data object CategoriasListKey: NavKey
@Serializable data object PlatillosListKey: NavKey

@Serializable data class PlatilloFormKey(val id: Int? = null) : NavKey
@Serializable data class CategoriaFormKey(val id: Int? = null) : NavKey
