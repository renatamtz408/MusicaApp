package com.example.musicaapp.data.remote.dto

data class LoginRequest(
    val email: String,
    val password: String,
)

data class RegisterRequest(
    val nombre: String,
    val email: String,
    val password: String,
)

data class CantanteRequest(
    val nombre_artistico: String,
    val fecha_nacimiento: String,
    val activo: Boolean? = null,
)

data class CancionRequest(
    val nombre: String,
    val cantante_id: Int,
    val duracion: Int,
    val activo: Boolean? = null,
)