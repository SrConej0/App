package com.example.app.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app.data.model.Meal
import com.example.app.data.repository.Repository
import com.example.app.di.AppModule
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Estado de la UI para la pantalla de inicio
 */
data class HomeUiState(
    val isLoading: Boolean = true,
    val meals: List<Meal> = emptyList(),
    val error: String? = null
)

/**
 * ViewModel para la pantalla de inicio
 * Maneja la obtención de datos de la API
 */
class HomeViewModel(
    private val repository: Repository = AppModule.repository
) : ViewModel() {
    
    // Estado de la UI
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState
    
    init {
        // Cargar comidas al iniciar
        loadMeals()
    }
    
    /**
     * Función para cargar las comidas desde la API
     */
    private fun loadMeals() {
        viewModelScope.launch {
            try {
                val meals = repository.getMeals()
                _uiState.update { it.copy(isLoading = false, meals = meals, error = null) }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = "Error al cargar las comidas: ${e.message}") }
            }
        }
    }
}