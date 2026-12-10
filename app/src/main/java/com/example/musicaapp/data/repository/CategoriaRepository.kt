package com.example.musicaapp.data.repository

import com.example.musicaapp.data.ApiResult
import com.example.musicaapp.data.remote.MusicaAppService
import com.example.musicaapp.data.remote.dto.CategoriaDto
import com.example.musicaapp.data.remote.dto.CreateCategoriaRequest
import com.example.musicaapp.data.remote.dto.MessageResponse
import com.example.musicaapp.data.remote.dto.UpdateCategoriaRequest
import com.example.musicaapp.data.safeApiCall
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

sealed interface CategoriaChange {
    data object Created : CategoriaChange
    data class Updated(val id: Int) : CategoriaChange
    data class Deleted(val id: Int) : CategoriaChange
}

class CategoriaRepository(
    private val api: MusicaAppService,
) {
    private val _changes = MutableSharedFlow<CategoriaChange>(extraBufferCapacity = 1)
    val changes: SharedFlow<CategoriaChange> = _changes.asSharedFlow()

    suspend fun getCategorias(): ApiResult<List<CategoriaDto>> =
        safeApiCall { api.getCategorias().data }

    suspend fun getCategoria(id: Int): ApiResult<CategoriaDto> =
        safeApiCall { api.getCategoria(id).data }

    suspend fun createCategoria(nombre: String, descripcion: String?): ApiResult<CategoriaDto> {
        val result = safeApiCall {
            api.createCategoria(
                CreateCategoriaRequest(
                    nombre = nombre,
                    descripcion = descripcion?.takeIf { it.isNotBlank() },
                )
            ).data
        }
        if (result is ApiResult.Success) {
            _changes.tryEmit(CategoriaChange.Created)
        }
        return result
    }

    suspend fun updateCategoria(
        id: Int,
        nombre: String? = null,
        descripcion: String? = null,
    ): ApiResult<CategoriaDto> {
        val result = safeApiCall {
            api.updateCategoria(
                id = id,
                request = UpdateCategoriaRequest(
                    nombre = nombre,
                    descripcion = descripcion,
                ),
            ).data
        }
        if (result is ApiResult.Success) {
            _changes.tryEmit(CategoriaChange.Updated(id))
        }
        return result
    }

    suspend fun deleteCategoria(id: Int): ApiResult<MessageResponse> {
        val result = safeApiCall { api.deleteCategoria(id) }
        if (result is ApiResult.Success) {
            _changes.tryEmit(CategoriaChange.Deleted(id))
        }
        return result
    }
}