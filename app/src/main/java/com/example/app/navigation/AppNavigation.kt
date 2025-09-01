package com.example.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.app.ui.screens.home.HomeScreen
import com.example.app.ui.screens.login.LoginScreen
import com.example.app.ui.screens.details.DetailsScreen

/**
 * Rutas de navegación de la aplicación
 */
object AppDestinations {
    const val LOGIN_ROUTE = "login"
    const val HOME_ROUTE = "home"
    const val DETAILS_ROUTE = "details"
}

/**
 * Componente principal de navegación
 * Configura las rutas y las pantallas correspondientes
 */
@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = AppDestinations.LOGIN_ROUTE
    ) {
        // Pantalla de login
        composable(AppDestinations.LOGIN_ROUTE) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(AppDestinations.HOME_ROUTE) {
                        popUpTo(AppDestinations.LOGIN_ROUTE) { inclusive = true }
                    }
                }
            )
        }
        
        // Pantalla de inicio
        composable(AppDestinations.HOME_ROUTE) {
            HomeScreen(
                onItemClick = { mealId ->
                    navController.navigate("${AppDestinations.DETAILS_ROUTE}/$mealId")
                },
                onLogout = {
                    navController.navigate(AppDestinations.LOGIN_ROUTE) {
                        popUpTo(AppDestinations.HOME_ROUTE) { inclusive = true }
                    }
                }
            )
        }
        
        // Pantalla de detalles
        composable("${AppDestinations.DETAILS_ROUTE}/{mealId}") { backStackEntry ->
            val mealId = backStackEntry.arguments?.getString("mealId") ?: ""
            DetailsScreen(
                mealId = mealId,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}