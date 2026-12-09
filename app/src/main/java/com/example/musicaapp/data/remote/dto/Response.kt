package com.example.musicaapp.data.remote.dto


data class UserDto(
    val id: Int = 0,
    val nombre: String = "",
    val email: String = "",
)

data class CantanteDto(
    val id: Int = 0,
    val nombre_artistico: String = "",
    val fecha_nacimiento: String = "",
    val activo: Boolean = true,
    val canciones: List<CancionDto> = emptyList(),
)

data class CancionDto(
    val id: Int = 0,
    val nombre: String = "",
    val cantante_id: Int = 0,
    val duracion: Int = 0,
    val activo: Boolean = true,
    val cantante: CantanteDto? = null,
)

data class AuthResponse(
    val mensaje: String = "",
    val user: UserDto? = null,
    val token: String? = null,
)

data class MessageResponse(
    val mensaje: String = "",
)

data class CantanteResponse(
    val mensaje: String = "",
    val data: CantanteDto? = null,
)

data class CancionResponse(
    val mensaje: String = "",
    val data: CancionDto? = null,
)

data class ApiErrorResponse(
    val mensaje: String? = null,
    val message: String? = null,
    val errors: Map<String, List<String>>? = null,
)