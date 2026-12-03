package com.example.appregistos.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.appregistos.components.FloatButton
import com.example.appregistos.components.MainIconButton
import com.example.appregistos.components.MainTitle
import com.example.appregistos.components.RegistroCard
import com.example.appregistos.ui.theme.Ambicion
import com.example.appregistos.ui.theme.TextoSobreAmbicion
import com.example.appregistos.viewModel.SaludViewModel
import me.saket.swipe.SwipeAction
import me.saket.swipe.SwipeableActionsBox

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllView(navController: NavController, saludVM: SaludViewModel) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { MainTitle(title = "Registros") },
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
        },
        floatingActionButton = {
            FloatButton(
                icon = Icons.Default.Add,
                contentDescription = "Agregar registro"
            ) {
                navController.navigate("add")
            }
        }
    ) { paddingValues ->
        ContentAllView(paddingValues, navController, saludVM)
    }
}

@Composable
fun ContentAllView(
    paddingValues: PaddingValues,
    navController: NavController,
    saludVM: SaludViewModel
) {
    val registrosList by saludVM.registrosList.collectAsState()

    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
    ) {
        LazyColumn {
            items(registrosList, key = { it.id }) { item ->
                val delete = SwipeAction(
                    icon = rememberVectorPainter(Icons.Default.Delete),
                    background = Color.Red,
                    onSwipe = { saludVM.deleteRegistro(item) }
                )
                SwipeableActionsBox(
                    endActions = listOf(delete),
                    swipeThreshold = 200.dp
                ) {
                    RegistroCard(
                        fecha = item.fecha,
                        azucar = item.azucar.toString(),
                        presion = "${item.presionSistolica}/${item.presionDiastolica}",
                        oxigenacion = item.oxigenacion.toString()
                    ) {
                        navController.navigate("edit/${item.id}")
                    }
                }
            }
        }
    }
}