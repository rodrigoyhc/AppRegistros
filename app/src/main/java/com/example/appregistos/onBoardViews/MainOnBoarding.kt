package com.example.appregistos.onBoardViews

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import com.example.appregistos.R
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.example.appregistos.data.PageData
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.rememberPagerState

@OptIn(ExperimentalPagerApi::class)
@Composable
fun MainOnBoarding(navController: NavController) {
    val items = ArrayList<PageData>()

    items.add(
        PageData(
            image = R.raw.health,
            title = "Control de Salud Diario",
            description = "Registra cada día tu presión arterial, nivel de azúcar y oxigenación en sangre."
        )
    )

    items.add(
        PageData(
            image = R.raw.healthinsurance,
            title = "Historial y Promedios",
            description = "Consulta tus promedios en el panel principal y administra tus registros fácilmente."
        )
    )

    val pagerState = rememberPagerState(
        pageCount = items.size,
        initialOffscreenLimit = 1,
        infiniteLoop = false,
        initialPage = 0
    )

    OnBoardingPager(
        item = items,
        pagerState = pagerState,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        onClick = {
            navController.navigate("home") {
                popUpTo("onboarding") { inclusive = true }
            }
        }
    )
}