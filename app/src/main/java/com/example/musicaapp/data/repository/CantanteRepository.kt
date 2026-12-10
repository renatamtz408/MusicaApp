package com.example.musicaapp.data.repository

import MusicaAppService
import com.example.musicaapp.data.ApiResult
import com.example.musicaapp.data.remote.dto.CantanteDto
import com.example.musicaapp.data.remote.dto.CantanteRequest
import com.example.musicaapp.data.remote.dto.CantanteResponse
import com.example.musicaapp.data.remote.dto.MessageResponse
import com.example.musicaapp.data.remote.dto.UpdateCantanteRequest
import com.example.musicaapp.data.safeApiCall

class CantanteRepository(
    private val api: MusicaAppService,
) {
    suspend fun getCantantes(): ApiResult<List<CantanteDto>> {
        return safeApiCall { api.getCantantes() }
    }

    suspend fun getCantante(id: Int): ApiResult<CantanteDto> {
        val result = safeApiCall { api.getCantante(id) }
        return when (result) {
            is ApiResult.Success -> result
            is ApiResult.Error -> result
        }
    }

    suspend fun createCantante(
        nombre_artistico: String,
        fecha_nacimiento: String,
        activo: Boolean? = null,
    ): ApiResult<CantanteResponse> {
        val result = safeApiCall {
            api.createCantante(
                CantanteRequest(
                    nombre_artistico = nombre_artistico,
                    fecha_nacimiento = fecha_nacimiento,
                    activo = activo,
                ),
            )
        }
        return when (result) {
            is ApiResult.Success -> result
            is ApiResult.Error -> result
        }
    }

    suspend fun updateCantante(
        id: Int,
        nombre_artistico: String? = null,
        fecha_nacimiento: String? = null,
        activo: Boolean? = null,
    ): ApiResult<CantanteResponse> {
        val result = safeApiCall {
            api.updateCantante(
                id = id,
                request = UpdateCantanteRequest(
                    nombre_artistico = nombre_artistico,
                    fecha_nacimiento = fecha_nacimiento,
                    activo = activo,
                ),
            )
        }
        return when (result) {
            is ApiResult.Success -> result
            is ApiResult.Error -> result
        }
    }

    suspend fun deleteCantante(id: Int): ApiResult<MessageResponse> {
        val result = safeApiCall { api.deleteCantante(id) }
        return when (result) {
            is ApiResult.Success -> result
            is ApiResult.Error -> result
        }
    }
}