package com.example.appregistos.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.appregistos.data.DataStoreM
import com.example.appregistos.onBoardViews.LoaderData
import kotlinx.coroutines.delay
import com.example.appregistos.R

@Composable
fun SplashView(navController: NavController) {
    val context = LocalContext.current
    val dataStore = remember { DataStoreM(context) }
    val isBoardingCompleted by dataStore.isBoardingCompleted.collectAsState(initial = null)

    LaunchedEffect(isBoardingCompleted) {
        if (isBoardingCompleted != null) {
            delay(2000L)
            val destino = if (isBoardingCompleted == true) "home" else "onboarding"
            navController.navigate(destino) {
                popUpTo("splash") { inclusive = true }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LoaderData(
            modifier = Modifier.size(220.dp),
            image = R.raw.health
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "App Salud",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
    }
}