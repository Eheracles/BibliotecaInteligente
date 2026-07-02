package com.grupo.biblioteca.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "libros")
data class LibroEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val libroApiId: Int = 0,
    val titulo: String,
    val autor: String,
    val isbn: String,
    val coverUrl: String = "",
    val categoria: String = "",
    val estado: String, // POR_LEER, LEYENDO, TERMINADO
    val calificacion: Float = 0f,
    val paginasLeidas: Int = 0,
    val totalPaginas: Int = 0,
    val notas: String = "",
    val fechaAgregado: String,
    val userId: String = ""
)
