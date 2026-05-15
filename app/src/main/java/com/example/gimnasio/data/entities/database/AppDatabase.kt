package com.example.gimnasio.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.gimnasio.data.dao.RutinaDao
import com.example.gimnasio.data.dao.UsuarioDao
import com.example.gimnasio.data.entities.Rutina
import com.example.gimnasio.data.entities.Usuario

@Database(
    entities = [Usuario::class, Rutina::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun usuarioDao(): UsuarioDao
    abstract fun rutinaDao(): RutinaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun obtenerBaseDatos(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instancia = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "gymtracker_db"
                ).build()

                INSTANCE = instancia
                instancia
            }
        }
    }
}