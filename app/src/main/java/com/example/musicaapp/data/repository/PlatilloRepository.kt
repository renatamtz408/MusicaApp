package com.example.musicaapp.data.repository

import com.example.musicaapp.data.ApiResult
import com.example.musicaapp.data.remote.MusicaAppService
import com.example.musicaapp.data.remote.dto.CreatePlatilloRequest
import com.example.musicaapp.data.remote.dto.MessageResponse
import com.example.musicaapp.data.remote.dto.PlatilloDto
import com.example.musicaapp.data.remote.dto.UpdatePlatilloRequest
import com.example.musicaapp.data.safeApiCall
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

sealed interface PlatilloChange {
    data class Created(val categoriaId: Int) : PlatilloChange
    data class Updated(val id: Int, val categoriaId: Int?) : PlatilloChange
    data class Deleted(val id: Int) : PlatilloChange
}

class PlatilloRepository(
    private val api: MusicaAppService,
) {
    private val _changes = MutableSharedFlow<PlatilloChange>(extraBufferCapacity = 1)
    val changes: SharedFlow<PlatilloChange> = _changes.asSharedFlow()

    suspend fun getPlatillos(categoriaId: Int? = null): ApiResult<List<PlatilloDto>> =
        safeApiCall { api.getPlatillos(categoriaId).data }

    suspend fun getPlatillo(id: Int): ApiResult<PlatilloDto> =
        safeApiCall { api.getPlatillo(id).data }

    suspend fun createPlatillo(
        categoriaId: Int,
        nombre: String,
        descripcion: String?,
        precio: Double,
    ): ApiResult<PlatilloDto> {
        val result = safeApiCall {
            api.createPlatillo(
                CreatePlatilloRequest(
                    categoria_id = categoriaId,
                    nombre = nombre,
                    descripcion = descripcion?.takeIf { it.isNotBlank() },
                    precio = precio,
                )
            ).data
        }
        if (result is ApiResult.Success) {
            _changes.tryEmit(PlatilloChange.Created(categoriaId))
        }
        return result
    }

    suspend fun updatePlatillo(
        id: Int,
        categoriaId: Int? = null,
        nombre: String? = null,
        descripcion: String? = null,
        precio: Double? = null,
    ): ApiResult<PlatilloDto> {
        val result = safeApiCall {
            api.updatePlatillo(
                id = id,
                request = UpdatePlatilloRequest(
                    categoria_id = categoriaId,
                    nombre = nombre,
                    descripcion = descripcion,
                    precio = precio,
                ),
            ).data
        }
        if (result is ApiResult.Success) {
            _changes.tryEmit(PlatilloChange.Updated(id, categoriaId))
        }
        return result
    }

    suspend fun deletePlatillo(id: Int): ApiResult<MessageResponse> {
        val result = safeApiCall { api.deletePlatillo(id) }
        if (result is ApiResult.Success) {
            _changes.tryEmit(PlatilloChange.Deleted(id))
        }
        return result
    }
}