package com.grupo.biblioteca.ui.detalle

import android.content.Context
import android.net.Uri
import androidx.lifecycle.*
import com.grupo.biblioteca.data.repository.ResenaRepository
import com.grupo.biblioteca.domain.model.Resena
import com.grupo.biblioteca.utils.ImageUtils
import kotlinx.coroutines.launch

class DetalleLibroViewModel : ViewModel() {

    private val repository = ResenaRepository()

    private val _resenas = MutableLiveData<List<Resena>>()
    val resenas: LiveData<List<Resena>> = _resenas

    private val _promedio = MutableLiveData<Float>()
    val promedio: LiveData<Float> = _promedio

    private val _total = MutableLiveData<Int>()
    val total: LiveData<Int> = _total

    private val _mensaje = MutableLiveData<String>()
    val mensaje: LiveData<String> = _mensaje

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    fun cargarResenas(libroApiId: Int) {
        viewModelScope.launch {
            _loading.value = true
            _resenas.value = repository.getResenas(libroApiId)
            val (prom, tot) = repository.getPromedioYTotal(libroApiId)
            _promedio.value = prom
            _total.value = tot
            _loading.value = false
        }
    }

    fun publicarResena(
        context: Context,
        libroApiId: Int,
        calificacion: Float,
        comentario: String,
        imagenUri: Uri?
    ) {
        if (calificacion <= 0f) {
            _mensaje.value = "Selecciona una calificación"
            return
        }
        viewModelScope.launch {
            _loading.value = true
            val imagenBase64 = if (imagenUri != null) {
                ImageUtils.uriToBase64Comprimido(context, imagenUri)
            } else ""

            repository.publicarResena(libroApiId, calificacion, comentario, imagenBase64)
            _mensaje.value = "Reseña publicada"
            cargarResenas(libroApiId)
        }
    }
}