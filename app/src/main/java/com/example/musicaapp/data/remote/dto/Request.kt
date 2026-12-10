package com.example.musicaapp.data.remote.dto

data class CreateCategoriaRequest(
    val nombre: String,
    val descripcion: String? = null,
)

data class UpdateCategoriaRequest(
    val nombre: String? = null,
    val descripcion: String? = null,
)

data class CreatePlatilloRequest(
    val categoria_id: Int,
    val nombre: String,
    val descripcion: String? = null,
    val precio: Double,
)

data class UpdatePlatilloRequest(
    val categoria_id: Int? = null,
    val nombre: String? = null,
    val descripcion: String? = null,
    val precio: Double? = null,
)
data class LoginRequest(
    val email: String,
    val password: String,
)

data class RegisterRequest(
    val nombre: String,
    val email: String,
    val password: String,
)