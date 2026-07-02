package com.grupo.biblioteca.ui.biblioteca

import android.app.Application
import androidx.lifecycle.*
import com.grupo.biblioteca.data.local.entity.LibroEntity
import com.grupo.biblioteca.data.repository.LibroRepository
import kotlinx.coroutines.launch

class BibliotecaViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = LibroRepository(application)

    fun getLibros(uid: String, estado: String): LiveData<List<LibroEntity>> =
        repository.getPorEstado(uid, estado)

    fun actualizarEstado(libro: LibroEntity, nuevoEstado: String) = viewModelScope.launch {
        repository.actualizar(libro.copy(estado = nuevoEstado))
    }

    fun actualizarCalificacion(libro: LibroEntity, calificacion: Float) = viewModelScope.launch {
        repository.actualizar(libro.copy(calificacion = calificacion))
    }

    fun actualizarPaginas(libro: LibroEntity, paginas: Int) = viewModelScope.launch {
        repository.actualizar(libro.copy(paginasLeidas = paginas))
    }

    fun eliminar(libro: LibroEntity) = viewModelScope.launch {
        repository.eliminar(libro)
    }
}
