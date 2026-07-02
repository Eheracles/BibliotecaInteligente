package com.grupo.biblioteca.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.grupo.biblioteca.domain.model.Resena
import kotlinx.coroutines.tasks.await

class ResenaRepository {

    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    suspend fun publicarResena(libroApiId: Int, calificacion: Float, comentario: String, imagenBase64: String) {
        val uid = auth.currentUser?.uid ?: return
        val nombre = auth.currentUser?.email?.substringBefore("@") ?: "Anónimo"
        val fecha = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())

        val data = hashMapOf(
            "libroApiId" to libroApiId,
            "uid" to uid,
            "nombreUsuario" to nombre,
            "calificacion" to calificacion,
            "comentario" to comentario,
            "imagenBase64" to imagenBase64,
            "fecha" to fecha
        )

        firestore.collection("resenas")
            .document(libroApiId.toString())
            .collection("comentarios")
            .document(uid)
            .set(data)
            .await()
    }

    suspend fun getResenas(libroApiId: Int): List<Resena> {
        return try {
            val snapshot = firestore.collection("resenas")
                .document(libroApiId.toString())
                .collection("comentarios")
                .get()
                .await()

            snapshot.documents.map { doc ->
                Resena(
                    id = doc.id,
                    libroApiId = libroApiId,
                    uid = doc.getString("uid") ?: "",
                    nombreUsuario = doc.getString("nombreUsuario") ?: "",
                    calificacion = doc.getDouble("calificacion")?.toFloat() ?: 0f,
                    comentario = doc.getString("comentario") ?: "",
                    imagenBase64 = doc.getString("imagenBase64") ?: "",
                    fecha = doc.getString("fecha") ?: ""
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getPromedioYTotal(libroApiId: Int): Pair<Float, Int> {
        val resenas = getResenas(libroApiId)
        if (resenas.isEmpty()) return Pair(0f, 0)
        val promedio = resenas.map { it.calificacion }.average().toFloat()
        return Pair(promedio, resenas.size)
    }
}