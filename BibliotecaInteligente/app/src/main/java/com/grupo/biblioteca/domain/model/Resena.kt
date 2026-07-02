package com.grupo.biblioteca.domain.model

data class Resena(
    val id: String = "",
    val libroApiId: Int = 0,
    val uid: String = "",
    val nombreUsuario: String = "",
    val calificacion: Float = 0f,
    val comentario: String = "",
    val imagenBase64: String = "",
    val fecha: String = ""
)