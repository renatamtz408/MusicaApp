package com.example.musicaapp.data.repository

import MusicaAppService
import com.example.musicaapp.data.ApiResult
import com.example.musicaapp.data.remote.dto.CancionDto
import com.example.musicaapp.data.remote.dto.CancionRequest
import com.example.musicaapp.data.remote.dto.CancionResponse
import com.example.musicaapp.data.remote.dto.MessageResponse
import com.example.musicaapp.data.remote.dto.UpdateCancionRequest
import com.example.musicaapp.data.safeApiCall

class CancionRepository(
    private val api: MusicaAppService,
) {
    suspend fun getCanciones(): ApiResult<List<CancionDto>> {
        return safeApiCall { api.getCanciones() }
    }

    suspend fun getCancion(id: Int): ApiResult<CancionDto> {
        val result = safeApiCall { api.getCancion(id) }
        return when (result) {
            is ApiResult.Success -> result
            is ApiResult.Error -> result
        }
    }

    suspend fun createCancion(nombre: String, cantanteId: Int, duracion: Int, activo: Boolean? = null,
    ): ApiResult<CancionResponse> {
        val result = safeApiCall { api.createCancion(CancionRequest(
                    nombre = nombre,
                    cantante_id = cantanteId,
                    duracion = duracion,
                    activo = activo,
                ),
            )
        }
        return when (result) {
            is ApiResult.Success -> result
            is ApiResult.Error -> result
        }
    }

    suspend fun updateCancion(
        id: Int,
        nombre: String,
        cantante_id: Int,
        duracion: Int,
        activo: Boolean,
    ): ApiResult<CancionResponse> {
        val result = safeApiCall {
            api.updateCancion(
                id = id,
                request = UpdateCancionRequest(
                    nombre = nombre,
                    cantante_id = cantante_id,
                    duracion = duracion,
                    activo = activo,
                ),
            )
        }
        return when (result) {
            is ApiResult.Success -> result
            is ApiResult.Error -> result
        }
    }

    suspend fun deleteCancion(id: Int): ApiResult<MessageResponse> {
        val result = safeApiCall { api.deleteCancion(id) }
        return when (result) {
            is ApiResult.Success -> result
            is ApiResult.Error -> result
        }
    }
}