package com.example.appregistos.repository

import com.example.appregistos.model.RegistroSalud
import com.example.appregistos.room.SaludDatabaseDao
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn

class SaludRepository @Inject constructor(
    private val saludDatabaseDao: SaludDatabaseDao
) {
    suspend fun addRegistro(registro: RegistroSalud) = saludDatabaseDao.insert(registro)
    suspend fun updateRegistro(registro: RegistroSalud) = saludDatabaseDao.update(registro)
    suspend fun deleteRegistro(registro: RegistroSalud) = saludDatabaseDao.delete(registro)

    fun getAllRegistros(): Flow<List<RegistroSalud>> =
        saludDatabaseDao.getRegistros().flowOn(Dispatchers.IO)

    fun getRegistroById(id: Long): Flow<RegistroSalud?> =
        saludDatabaseDao.getRegistroById(id).flowOn(Dispatchers.IO)
}
