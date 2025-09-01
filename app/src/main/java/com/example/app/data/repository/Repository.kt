package com.example.app.data.repository

import com.example.app.data.api.ApiService
import com.example.app.data.model.Meal
import com.example.app.data.model.MealsResponse
import com.example.app.data.model.Category
import com.example.app.data.model.CategoriesResponse
import com.example.app.data.model.LoginCredentials
import com.example.app.data.model.AuthState

/**
 * Repositorio que maneja la comunicación con la API y la lógica de autenticación
 */
class Repository(private val apiService: ApiService) {
    
    // Usuarios de prueba para simular autenticación
    private val validUsers = listOf(
        LoginCredentials("usuario1", "password1"),
        LoginCredentials("usuario2", "password2")
    )
    
    /**
     * Función para iniciar sesión (simulada)
     */
    suspend fun login(credentials: LoginCredentials): AuthState {
        // Simulamos un delay para imitar una llamada a la red
        kotlinx.coroutines.delay(1000)
        
        return if (validUsers.any { it.username == credentials.username && it.password == credentials.password }) {
            AuthState(isAuthenticated = true, username = credentials.username)
        } else {
            AuthState(isAuthenticated = false, error = "Credenciales inválidas")
        }
    }
    
    /**
     * Obtiene la lista de comidas desde la API de TheMealDB
     */
    suspend fun getMeals(): List<Meal> {
        return try {
            val response = apiService.searchMealsByName("chicken")
            response.meals ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Obtiene información detallada de una comida específica
     */
    suspend fun getMealById(mealId: String): Meal? {
        return try {
            val response = apiService.getMealById(mealId)
            response.meals?.firstOrNull()
        } catch (e: Exception) {
            null
        }
    }

    /**
     * Obtiene las categorías de comida disponibles
     */
    suspend fun getCategories(): List<Category> {
        return try {
            val response = apiService.getCategories()
            response.categories ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }
}