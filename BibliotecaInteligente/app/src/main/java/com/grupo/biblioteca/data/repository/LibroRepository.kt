package com.grupo.biblioteca.data.repository

import android.content.Context
import androidx.lifecycle.LiveData
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.grupo.biblioteca.data.local.AppDatabase
import com.grupo.biblioteca.data.local.entity.LibroEntity
import com.grupo.biblioteca.data.remote.RetrofitClient
import com.grupo.biblioteca.data.remote.model.LibroApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import android.util.Log

class LibroRepository(context: Context) {

    private val dao = AppDatabase.getDatabase(context).libroDao()
    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    // --- API ---


    suspend fun buscarLibros(query: String? = null): List<LibroApi> {
        return withContext(Dispatchers.IO) {
            try {
                val response = RetrofitClient.instance.getLibros(search = query)

                Log.d("API", "Código: ${response.code()}")

                if (response.isSuccessful) {
                    response.body()?.items ?: emptyList()
                } else {
                    Log.e("API", "Error HTTP: ${response.code()} ${response.message()}")
                    emptyList()
                }

            } catch (e: Exception) {
                Log.e("API", "Excepción", e)
                emptyList()
            }
        }
    }

    // --- Local (Room) ---
    fun getTodos(userId: String): LiveData<List<LibroEntity>> = dao.getTodos(userId)
    fun getPorEstado(userId: String, estado: String): LiveData<List<LibroEntity>> = dao.getPorEstado(userId, estado)
    fun contarPorEstado(userId: String, estado: String): LiveData<Int> = dao.contarPorEstado(userId, estado)
    fun promedioCalificacion(userId: String): LiveData<Float?> = dao.promedioCalificacion(userId)

    suspend fun agregar(libro: LibroEntity) {
        withContext(Dispatchers.IO) {
            dao.insertar(libro)
            subirAFirestore(libro)
        }
    }

    suspend fun actualizar(libro: LibroEntity) {
        withContext(Dispatchers.IO) {
            dao.actualizar(libro)
            subirAFirestore(libro)
        }
    }

    suspend fun eliminar(libro: LibroEntity) {
        withContext(Dispatchers.IO) {
            dao.eliminar(libro)
            eliminarDeFirestore(libro)
        }
    }

    suspend fun yaAgregado(userId: String, apiId: Int): Boolean {
        return withContext(Dispatchers.IO) {
            dao.buscarPorApiId(userId, apiId) != null
        }
    }

    // --- Firestore ---
    private fun subirAFirestore(libro: LibroEntity) {
        val uid = auth.currentUser?.uid ?: return
        val data = mapOf(
            "titulo" to libro.titulo,
            "autor" to libro.autor,
            "isbn" to libro.isbn,
            "estado" to libro.estado,
            "calificacion" to libro.calificacion,
            "paginasLeidas" to libro.paginasLeidas,
            "notas" to libro.notas,
            "fechaAgregado" to libro.fechaAgregado
        )
        firestore.collection("usuarios").document(uid)
            .collection("libros").document("libro_${libro.id}")
            .set(data)
    }

    private fun eliminarDeFirestore(libro: LibroEntity) {
        val uid = auth.currentUser?.uid ?: return
        firestore.collection("usuarios").document(uid)
            .collection("libros").document("libro_${libro.id}")
            .delete()
    }
}
