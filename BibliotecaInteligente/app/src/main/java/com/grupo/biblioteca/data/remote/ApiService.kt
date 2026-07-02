package com.grupo.biblioteca.data.remote

import com.grupo.biblioteca.data.remote.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @GET("books")
    suspend fun getLibros(
        @Query("page") page: Int = 1,
        @Query("per_page") perPage: Int = 20,
        @Query("search") search: String? = null
    ): Response<LibrosResponse>

    @GET("books/{id}")
    suspend fun getLibroPorId(@Path("id") id: Int): Response<LibroApi>

    @POST("auth/login")
    suspend fun loginApi(@Body request: LoginRequest): Response<LoginResponse>

    @POST("books")
    suspend fun crearLibro(
        @Header("Authorization") token: String,
        @Body libro: CrearLibroRequest
    ): Response<LibroApi>

    @GET("categories")
    suspend fun getCategorias(): Response<List<CategoriaApi>>


}
