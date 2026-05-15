package com.example.gimnasio.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Rutina")
data class Rutina(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "usuario_id")
    val usuarioId: Int,

    @ColumnInfo(name = "nombre_ejercicio")
    val nombreEjercicio: String,

    val series: Int,

    val repeticiones: Int,

    @ColumnInfo(name = "peso_kg")
    val pesoKg: Double
)