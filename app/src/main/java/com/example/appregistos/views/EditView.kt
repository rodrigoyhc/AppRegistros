package com.example.appregistos.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.appregistos.components.MainIconButton
import com.example.appregistos.components.MainTextField
import com.example.appregistos.components.MainTitle
import com.example.appregistos.ui.theme.Ambicion
import com.example.appregistos.ui.theme.Emocion
import com.example.appregistos.ui.theme.TextoSobreAmbicion
import com.example.appregistos.ui.theme.TextoSobreEmocion
import com.example.appregistos.viewModel.SaludViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditView(navController: NavController, saludVM: SaludViewModel, id: Long) {
    LaunchedEffect(id) {
        saludVM.getRegistroById(id)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { MainTitle(title = "Editar") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Ambicion,
                    titleContentColor = TextoSobreAmbicion,
                    navigationIconContentColor = TextoSobreAmbicion
                ),
                navigationIcon = {
                    MainIconButton(icon = Icons.Default.ArrowBack) {
                        navController.popBackStack()
                    }
                }
            )
        }
    ) { paddingValues ->
        ContentEditView(paddingValues, navController, saludVM, id)
    }
}

@Composable
fun ContentEditView(
    paddingValues: PaddingValues,
    navController: NavController,
    saludVM: SaludViewModel,
    id: Long
) {
    val state = saludVM.state

    Column(
        modifier = Modifier
            .padding(paddingValues)
            .padding(top = 30.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        MainTextField(
            value = state.fecha,
            onValueChange = { saludVM.onFechaChange(it) },
            label = "Fecha (dd/MM/yyyy)",
            keyboardType = KeyboardType.Text
        )
        MainTextField(
            value = state.azucar,
            onValueChange = { saludVM.onAzucarChange(it) },
            label = "Azúcar en sangre (mg/dL)",
            keyboardType = KeyboardType.Decimal
        )
        MainTextField(
            value = state.presionSistolica,
            onValueChange = { saludVM.onPresionSistolicaChange(it) },
            label = "Presión Sistólica (ej. 120)",
            keyboardType = KeyboardType.Number
        )
        MainTextField(
            value = state.presionDiastolica,
            onValueChange = { saludVM.onPresionDiastolicaChange(it) },
            label = "Presión Diastólica (ej. 80)",
            keyboardType = KeyboardType.Number
        )
        MainTextField(
            value = state.oxigenacion,
            onValueChange = { saludVM.onOxigenacionChange(it) },
            label = "Oxigenación en sangre (%)",
            keyboardType = KeyboardType.Number
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                saludVM.updateRegistro(id)
                navController.popBackStack()
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Emocion,
                contentColor = TextoSobreEmocion
            )
        ) {
            Text(text = "Guardar")
        }
    }
}