package com.grupo.biblioteca.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.grupo.biblioteca.data.local.entity.LibroEntity

@Dao
interface LibroDao {

    @Query("SELECT * FROM libros WHERE userId = :userId ORDER BY fechaAgregado DESC")
    fun getTodos(userId: String): LiveData<List<LibroEntity>>

    @Query("SELECT * FROM libros WHERE userId = :userId AND estado = :estado ORDER BY fechaAgregado DESC")
    fun getPorEstado(userId: String, estado: String): LiveData<List<LibroEntity>>

    @Query("SELECT COUNT(*) FROM libros WHERE userId = :userId AND estado = :estado")
    fun contarPorEstado(userId: String, estado: String): LiveData<Int>

    @Query("SELECT AVG(calificacion) FROM libros WHERE userId = :userId AND calificacion > 0")
    fun promedioCalificacion(userId: String): LiveData<Float?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(libro: LibroEntity)

    @Update
    suspend fun actualizar(libro: LibroEntity)

    @Delete
    suspend fun eliminar(libro: LibroEntity)

    @Query("SELECT * FROM libros WHERE userId = :userId AND libroApiId = :apiId LIMIT 1")
    suspend fun buscarPorApiId(userId: String, apiId: Int): LibroEntity?
}
