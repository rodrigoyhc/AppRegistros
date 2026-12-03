package com.example.appregistos.state

data class SaludState(
    val fecha: String = "",
    val azucar: String = "",
    val presionSistolica: String = "",
    val presionDiastolica: String = "",
    val oxigenacion: String = "",
    // Promedios para el Dashboard (HomeView)
    val promedioAzucar: String = "0.0",
    val promedioPresion: String = "0/0",
    val promedioOxigenacion: String = "0%"
)
