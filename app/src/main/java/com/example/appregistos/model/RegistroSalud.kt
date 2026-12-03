package com.example.appregistos.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "registros_salud")
data class RegistroSalud(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "fecha")
    val fecha: String,
    @ColumnInfo(name = "azucar")
    val azucar: Double,
    @ColumnInfo(name = "presion_sistolica")
    val presionSistolica: Int,
    @ColumnInfo(name = "presion_diastolica")
    val presionDiastolica: Int,
    @ColumnInfo(name = "oxigenacion")
    val oxigenacion: Int
)
