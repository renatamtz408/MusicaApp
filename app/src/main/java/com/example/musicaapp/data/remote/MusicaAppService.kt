import com.example.musicaapp.data.remote.dto.AuthResponse
import com.example.musicaapp.data.remote.dto.CancionDto
import com.example.musicaapp.data.remote.dto.CancionRequest
import com.example.musicaapp.data.remote.dto.CancionResponse
import com.example.musicaapp.data.remote.dto.CantanteDto
import com.example.musicaapp.data.remote.dto.CantanteRequest
import com.example.musicaapp.data.remote.dto.CantanteResponse
import com.example.musicaapp.data.remote.dto.LoginRequest
import com.example.musicaapp.data.remote.dto.MessageResponse
import com.example.musicaapp.data.remote.dto.RegisterRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface MusicaAppService {

    // Auth
    @POST("register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse

    @POST("login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("logout")
    suspend fun logout(): MessageResponse

    // Cantantes
    @GET("cantantes")
    suspend fun getCantantes(): List<CantanteDto>

    @GET("cantantes/{id}")
    suspend fun getCantante(@Path("id") id: Int): CantanteDto

    @POST("cantantes")
    suspend fun createCantante(@Body request: CantanteRequest): CantanteResponse

    @PUT("cantantes/{id}")
    suspend fun updateCantante(
        @Path("id") id: Int,
        @Body request: CantanteRequest,
    ): CantanteResponse

    @DELETE("cantantes/{id}")
    suspend fun deleteCantante(@Path("id") id: Int): MessageResponse

    // Canciones
    @GET("canciones")
    suspend fun getCanciones(): List<CancionDto>

    @GET("canciones/obtener-duracion/{direccion}")
    suspend fun getCancionesPorDuracion(@Path("direccion") direccion: String): List<CancionDto>

    @GET("canciones/{id}")
    suspend fun getCancion(@Path("id") id: Int): CancionDto

    @POST("canciones")
    suspend fun createCancion(@Body request: CancionRequest): CancionResponse

    @PUT("canciones/{id}")
    suspend fun updateCancion(
        @Path("id") id: Int,
        @Body request: CancionRequest,
    ): CancionResponse

    @DELETE("canciones/{id}")
    suspend fun deleteCancion(@Path("id") id: Int): MessageResponse
}