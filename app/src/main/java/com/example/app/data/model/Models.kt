package com.example.app.data.model

/**
 * Modelo de datos para representar una comida/receta
 */
data class Meal(
    val idMeal: String,
    val strMeal: String,
    val strDrinkAlternate: String?,
    val strCategory: String?,
    val strArea: String?,
    val strInstructions: String?,
    val strMealThumb: String?,
    val strTags: String?,
    val strYoutube: String?
)

/**
 * Respuesta de la API para múltiples comidas
 */
data class MealsResponse(
    val meals: List<Meal>?
)

/**
 * Modelo de datos para representar una categoría de comida
 */
data class Category(
    val idCategory: String,
    val strCategory: String,
    val strCategoryThumb: String,
    val strCategoryDescription: String
)

/**
 * Respuesta de la API para categorías
 */
data class CategoriesResponse(
    val categories: List<Category>?
)

/**
 * Modelo de datos para representar las credenciales de inicio de sesión
 */
data class LoginCredentials(
    val username: String,
    val password: String
)

/**
 * Modelo de datos para representar el estado de autenticación
 */
data class AuthState(
    val isAuthenticated: Boolean = false,
    val username: String? = null,
    val error: String? = null
)