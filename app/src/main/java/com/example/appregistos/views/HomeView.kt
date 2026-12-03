package com.example.appregistos.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.appregistos.components.DashboardCard
import com.example.appregistos.components.FloatButton
import com.example.appregistos.components.MainTitle
import com.example.appregistos.ui.theme.Ambicion
import com.example.appregistos.ui.theme.TextoSobreAmbicion
import com.example.appregistos.viewModel.SaludViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(navController: NavController, saludVM: SaludViewModel) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { MainTitle(title = "app salud") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Ambicion,
                    titleContentColor = TextoSobreAmbicion,
                    navigationIconContentColor = TextoSobreAmbicion
                )
            )
        },
        floatingActionButton = {
            FloatButton(
                icon = Icons.Default.ArrowForward,
                contentDescription = "Ver historial"
            ) {
                navController.navigate("all")
            }
        }
    ) { paddingValues ->
        ContentHomeView(paddingValues, saludVM)
    }
}

@Composable
fun ContentHomeView(paddingValues: PaddingValues, saludVM: SaludViewModel) {
    val state = saludVM.state

    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DashboardCard(
            title = "Promedio Azúcar",
            value = state.promedioAzucar,
            unit = "mg/dL"
        )
        DashboardCard(
            title = "Promedio Presión",
            value = state.promedioPresion,
            unit = "mmHg"
        )
        DashboardCard(
            title = "Oxígeno en Sangre %",
            value = state.promedioOxigenacion
        )
    }
}