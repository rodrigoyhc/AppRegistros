package com.example.appregistos.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.appregistos.onBoardViews.MainOnBoarding
import com.example.appregistos.viewModel.SaludViewModel
import com.example.appregistos.views.AddView
import com.example.appregistos.views.AllView
import com.example.appregistos.views.EditView
import com.example.appregistos.views.HomeView
import com.example.appregistos.views.SplashView

@Composable
fun NavManager(saludVM: SaludViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {
            SplashView(navController = navController)
        }
        composable("onboarding") {
            MainOnBoarding(navController = navController)
        }
        composable("home") {
            HomeView(navController = navController, saludVM = saludVM)
        }
        composable("all") {
            AllView(navController = navController, saludVM = saludVM)
        }
        composable("add") {
            AddView(navController = navController, saludVM = saludVM)
        }
        composable(
            route = "edit/{id}",
            arguments = listOf(
                navArgument("id") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getLong("id") ?: 0L
            EditView(navController = navController, saludVM = saludVM, id = id)
        }
    }
}