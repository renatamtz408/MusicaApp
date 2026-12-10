package com.example.musicaapp.data.remote.dto

data class ApiErrorResponse(
    val mensaje: String? = null,
    val message: String? = null,
    val errors: Map<String, List<String>>? = null,
)

data class AuthResponse(
    val mensaje: String = "",
    val user: UserDto? = null,
    val token: String? = null,
)

data class UserDto(
    val id: Int = 0,
    val nombre: String = "",
    val email: String = "",
)

data class MessageResponse(
    val mensaje: String = "",
    val message: String? = null,
)

data class CategoriaDto(
    val id: Int,
    val nombre: String,
    val descripcion: String? = null,
    val created_at: String? = null,
    val updated_at: String? = null,
)

data class CategoriaListResponse(
    val data: List<CategoriaDto>,
)

data class CategoriaSingleResponse(
    val mensaje: String? = null,
    val message: String? = null,
    val data: CategoriaDto,
)

data class PlatilloDto(
    val id: Int,
    val categoria_id: Int,
    val nombre: String,
    val descripcion: String? = null,
    val precio: String,
    val created_at: String? = null,
    val updated_at: String? = null,
    val categoria: CategoriaDto? = null,
)

data class PlatilloListResponse(
    val data: List<PlatilloDto>,
)

data class PlatilloSingleResponse(
    val mensaje: String? = null,
    val message: String? = null,
    val data: PlatilloDto,
)