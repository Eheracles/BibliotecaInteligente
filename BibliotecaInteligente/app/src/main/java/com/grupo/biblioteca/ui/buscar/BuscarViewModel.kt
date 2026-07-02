package com.grupo.biblioteca.ui.buscar

import android.app.Application
import androidx.lifecycle.*
import com.grupo.biblioteca.data.remote.model.LibroApi
import com.grupo.biblioteca.data.repository.LibroRepository
import kotlinx.coroutines.launch

class BuscarViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = LibroRepository(application)

    private val _libros = MutableLiveData<List<LibroApi>>()
    val libros: LiveData<List<LibroApi>> = _libros

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _mensaje = MutableLiveData<String>()
    val mensaje: LiveData<String> = _mensaje

    fun buscar(query: String? = null) {
        viewModelScope.launch {
            _loading.value = true
            val resultado = repository.buscarLibros(query)
            _libros.value = resultado
            if (resultado.isEmpty()) _mensaje.value = "No se encontraron libros"
            _loading.value = false
        }
    }

    fun agregarABiblioteca(libro: LibroApi, estado: String, userId: String) {
        viewModelScope.launch {
            val yaExiste = repository.yaAgregado(userId, libro.id)
            if (yaExiste) {
                _mensaje.value = "Este libro ya está en tu biblioteca"
                return@launch
            }
            val fecha = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
            val entity = com.grupo.biblioteca.data.local.entity.LibroEntity(
                libroApiId = libro.id,
                titulo = libro.title,
                autor = libro.author,
                isbn = libro.isbn,
                coverUrl = libro.coverUrl ?: "",
                categoria = libro.category?.name ?: "",
                estado = estado,
                fechaAgregado = fecha,
                userId = userId
            )
            repository.agregar(entity)
            _mensaje.value = "Libro agregado a tu biblioteca"
        }
    }
}
