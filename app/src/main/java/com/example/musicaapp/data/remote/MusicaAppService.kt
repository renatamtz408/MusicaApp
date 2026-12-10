package com.example.musicaapp.data.remote

import com.example.musicaapp.data.remote.dto.AuthResponse
import com.example.musicaapp.data.remote.dto.CategoriaListResponse
import com.example.musicaapp.data.remote.dto.CategoriaSingleResponse
import com.example.musicaapp.data.remote.dto.CreateCategoriaRequest
import com.example.musicaapp.data.remote.dto.CreatePlatilloRequest
import com.example.musicaapp.data.remote.dto.LoginRequest
import com.example.musicaapp.data.remote.dto.MessageResponse
import com.example.musicaapp.data.remote.dto.PlatilloListResponse
import com.example.musicaapp.data.remote.dto.PlatilloSingleResponse
import com.example.musicaapp.data.remote.dto.RegisterRequest
import com.example.musicaapp.data.remote.dto.UpdateCategoriaRequest
import com.example.musicaapp.data.remote.dto.UpdatePlatilloRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface MusicaAppService {

    @POST("register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse

    @POST("login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("logout")
    suspend fun logout(): MessageResponse

    //CAT
    @GET("categorias")
    suspend fun getCategorias(): CategoriaListResponse

    @GET("categorias/{id}")
    suspend fun getCategoria(@Path("id") id: Int): CategoriaSingleResponse

    @POST("categorias")
    suspend fun createCategoria(@Body request: CreateCategoriaRequest): CategoriaSingleResponse

    @PUT("categorias/{id}")
    suspend fun updateCategoria(
        @Path("id") id: Int,
        @Body request: UpdateCategoriaRequest,
    ): CategoriaSingleResponse

    @DELETE("categorias/{id}")
    suspend fun deleteCategoria(@Path("id") id: Int): MessageResponse

    // PLATILLOS
    @GET("platillos")
    suspend fun getPlatillos(
        @Query("categoria_id") categoriaId: Int? = null,
    ): PlatilloListResponse

    @GET("platillos/{id}")
    suspend fun getPlatillo(@Path("id") id: Int): PlatilloSingleResponse

    @POST("platillos")
    suspend fun createPlatillo(@Body request: CreatePlatilloRequest): PlatilloSingleResponse

    @PUT("platillos/{id}")
    suspend fun updatePlatillo(
        @Path("id") id: Int,
        @Body request: UpdatePlatilloRequest,
    ): PlatilloSingleResponse

    @DELETE("platillos/{id}")
    suspend fun deletePlatillo(@Path("id") id: Int): MessageResponse
}