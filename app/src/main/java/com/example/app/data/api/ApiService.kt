package com.example.app.data.api

import com.example.app.data.model.MealsResponse
import com.example.app.data.model.CategoriesResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Interfaz que define los endpoints de la API
 * Utilizamos TheMealDB como API pública para obtener información de comidas
 */
interface ApiService {
    // Buscar comidas por nombre
    @GET("search.php")
    suspend fun searchMealsByName(@Query("s") mealName: String): MealsResponse
    
    // Obtener comida por ID
    @GET("lookup.php")
    suspend fun getMealById(@Query("i") mealId: String): MealsResponse
    
    // Obtener todas las categorías
    @GET("categories.php")
    suspend fun getCategories(): CategoriesResponse
    
    // Buscar comidas por categoría
    @GET("filter.php")
    suspend fun getMealsByCategory(@Query("c") category: String): MealsResponse
}