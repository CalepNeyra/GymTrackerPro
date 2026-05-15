package com.example.gimnasio.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.gimnasio.data.entities.Rutina

@Dao
interface RutinaDao {

    @Insert
    suspend fun insertar(rutina: Rutina)

    @Query("SELECT * FROM Rutina WHERE usuario_id = :usuarioId")
    suspend fun listarPorUsuario(usuarioId: Int): List<Rutina>

    @Query("SELECT * FROM Rutina WHERE id = :id LIMIT 1")
    suspend fun buscarPorId(id: Int): Rutina?

    @Update
    suspend fun actualizar(rutina: Rutina)

    @Delete
    suspend fun eliminar(rutina: Rutina)

    @Query("SELECT COUNT(*) FROM Rutina WHERE usuario_id = :usuarioId")
    suspend fun contarRutinas(usuarioId: Int): Int

    @Query("SELECT SUM(peso_kg * series * repeticiones) FROM Rutina WHERE usuario_id = :usuarioId")
    suspend fun calcularPesoTotal(usuarioId: Int): Double?
}