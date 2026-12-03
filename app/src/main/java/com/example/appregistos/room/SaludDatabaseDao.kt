package com.example.appregistos.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.appregistos.model.RegistroSalud
import kotlinx.coroutines.flow.Flow

@Dao
interface SaludDatabaseDao {

    @Query("SELECT * FROM registros_salud ORDER BY id DESC")
    fun getRegistros(): Flow<List<RegistroSalud>>

    @Query("SELECT * FROM registros_salud WHERE id = :id")
    fun getRegistroById(id: Long): Flow<RegistroSalud?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(registro: RegistroSalud)

    @Update(onConflict = OnConflictStrategy.REPLACE)
    suspend fun update(registro: RegistroSalud)

    @Delete
    suspend fun delete(registro: RegistroSalud)
}