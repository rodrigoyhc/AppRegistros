package com.example.appregistos.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appregistos.model.RegistroSalud
import com.example.appregistos.repository.SaludRepository
import com.example.appregistos.state.SaludState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class SaludViewModel @Inject constructor(
    private val repository: SaludRepository
) : ViewModel() {

    private val _registrosList = MutableStateFlow<List<RegistroSalud>>(emptyList())
    val registrosList = _registrosList.asStateFlow()

    var state by mutableStateOf(SaludState())
        private set

    init {
        viewModelScope.launch {
            repository.getAllRegistros().collect { lista ->
                _registrosList.value = lista
                withContext(Dispatchers.Main) {
                    calcularPromedios(lista)
                }
            }
        }
    }

    private fun calcularPromedios(lista: List<RegistroSalud>) {
        if (lista.isEmpty()) {
            state = state.copy(
                promedioAzucar = "0.0",
                promedioPresion = "0/0",
                promedioOxigenacion = "0%"
            )
        } else {
            val promAzucar = lista.map { it.azucar }.average()
            val promSistolica = lista.map { it.presionSistolica }.average().toInt()
            val promDiastolica = lista.map { it.presionDiastolica }.average().toInt()
            val promOxigeno = lista.map { it.oxigenacion }.average().toInt()

            state = state.copy(
                promedioAzucar = String.format(Locale.getDefault(), "%.1f", promAzucar),
                promedioPresion = "$promSistolica/$promDiastolica",
                promedioOxigenacion = "$promOxigeno%"
            )
        }
    }

    fun onFechaChange(value: String) {
        state = state.copy(fecha = value)
    }

    fun onAzucarChange(value: String) {
        state = state.copy(azucar = value)
    }

    fun onPresionSistolicaChange(value: String) {
        state = state.copy(presionSistolica = value)
    }

    fun onPresionDiastolicaChange(value: String) {
        state = state.copy(presionDiastolica = value)
    }

    fun onOxigenacionChange(value: String) {
        state = state.copy(oxigenacion = value)
    }

    fun limpiarFormulario() {
        val fechaHoy = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
        state = state.copy(
            fecha = fechaHoy,
            azucar = "",
            presionSistolica = "",
            presionDiastolica = "",
            oxigenacion = ""
        )
    }

    fun getRegistroById(id: Long) {
        viewModelScope.launch {
            repository.getRegistroById(id).collect { item ->
                if (item != null) {
                    withContext(Dispatchers.Main) {
                        state = state.copy(
                            fecha = item.fecha,
                            azucar = item.azucar.toString(),
                            presionSistolica = item.presionSistolica.toString(),
                            presionDiastolica = item.presionDiastolica.toString(),
                            oxigenacion = item.oxigenacion.toString()
                        )
                    }
                }
            }
        }
    }

    // --- Operaciones CRUD con Room ---

    fun addRegistro() = viewModelScope.launch(Dispatchers.IO) {
        val nuevo = RegistroSalud(
            fecha = state.fecha.ifBlank {
                SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
            },
            azucar = state.azucar.replace(',', '.').toDoubleOrNull() ?: 0.0,
            presionSistolica = state.presionSistolica.toIntOrNull() ?: 0,
            presionDiastolica = state.presionDiastolica.toIntOrNull() ?: 0,
            oxigenacion = state.oxigenacion.toIntOrNull() ?: 0
        )
        repository.addRegistro(nuevo)
    }

    fun updateRegistro(id: Long) = viewModelScope.launch(Dispatchers.IO) {
        val actualizado = RegistroSalud(
            id = id,
            fecha = state.fecha,
            azucar = state.azucar.replace(',', '.').toDoubleOrNull() ?: 0.0,
            presionSistolica = state.presionSistolica.toIntOrNull() ?: 0,
            presionDiastolica = state.presionDiastolica.toIntOrNull() ?: 0,
            oxigenacion = state.oxigenacion.toIntOrNull() ?: 0
        )
        repository.updateRegistro(actualizado)
    }

    fun deleteRegistro(registro: RegistroSalud) = viewModelScope.launch(Dispatchers.IO) {
        repository.deleteRegistro(registro)
    }
}