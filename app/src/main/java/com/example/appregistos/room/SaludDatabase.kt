package com.example.appregistos.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.appregistos.model.RegistroSalud

@Database(entities = [RegistroSalud::class], version = 1, exportSchema = false)
abstract class SaludDatabase : RoomDatabase() {
    abstract fun saludDao(): SaludDatabaseDao
}
