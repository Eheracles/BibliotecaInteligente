package com.grupo.biblioteca.data.remote.model

data class LibrosResponse(
    val items: List<LibroApi>,
    val pagination: Pagination
)

data class LibroApi(
    val id: Int,
    val title: String,
    val author: String,
    val isbn: String,
    val stock: Int,
    val coverUrl: String?,
    val category: CategoriaApi?
)

data class CategoriaApi(
    val id: Int,
    val name: String
)

data class Pagination(
    val total: Int,
    val pages: Int,
    val page: Int,
    val per_page: Int
)

data class LoginRequest(val email: String, val password: String)
data class LoginResponse(val access_token: String, val refresh_token: String)
data class RegisterRequest(val name: String, val email: String, val password: String)
data class CrearLibroRequest(
    val title: String,
    val author: String,
    val isbn: String,
    val stock: Int,
    val category_id: Int
)