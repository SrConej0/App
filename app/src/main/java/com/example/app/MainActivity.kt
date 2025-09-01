package com.example.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.app.navigation.AppNavigation
import com.example.app.ui.theme.AppTheme

/**
 * Actividad principal de la aplicación
 * Punto de entrada de la aplicación que configura la navegación
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Aplicamos el tema de la aplicación
            AppTheme {
                // Contenedor principal con el color de fondo del tema
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Controlador de navegación
                    val navController = rememberNavController()
                    
                    // Configuración de la navegación entre las tres pantallas:
                    // 1. Login
                    // 2. Inicio (lista de posts)
                    // 3. Detalles (información detallada de un post)
                    AppNavigation(navController = navController)
                }
            }
        }
    }
}