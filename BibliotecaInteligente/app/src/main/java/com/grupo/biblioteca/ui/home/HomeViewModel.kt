package com.grupo.biblioteca.ui.home

import android.app.Application
import androidx.lifecycle.*
import com.grupo.biblioteca.data.repository.LibroRepository

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = LibroRepository(application)

    fun contarPorLeer(uid: String) = repository.contarPorEstado(uid, "POR_LEER")
    fun contarLeyendo(uid: String) = repository.contarPorEstado(uid, "LEYENDO")
    fun contarTerminados(uid: String) = repository.contarPorEstado(uid, "TERMINADO")
    fun promedio(uid: String) = repository.promedioCalificacion(uid)

    fun estadisticas(uid: String): LiveData<List<Int>> {
        return MediatorLiveData<List<Int>>().apply {
            val porLeer = repository.contarPorEstado(uid, "POR_LEER")
            val leyendo = repository.contarPorEstado(uid, "LEYENDO")
            val terminados = repository.contarPorEstado(uid, "TERMINADO")
            var a = 0; var b = 0; var c = 0
            addSource(porLeer) { a = it ?: 0; value = listOf(a, b, c) }
            addSource(leyendo) { b = it ?: 0; value = listOf(a, b, c) }
            addSource(terminados) { c = it ?: 0; value = listOf(a, b, c) }
        }
    }
}
