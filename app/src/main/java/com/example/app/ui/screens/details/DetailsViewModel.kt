package com.example.app.ui.screens.details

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
 * Estado de la UI para la pantalla de detalles
 */
data class DetailsUiState(
    val isLoading: Boolean = true,
    val meal: Meal? = null,
    val error: String? = null
)

/**
 * ViewModel para la pantalla de detalles
 * Maneja la obtención de datos detallados de una comida
 */
class DetailsViewModel(
    private val repository: Repository = AppModule.repository
) : ViewModel() {
    
    // Estado de la UI
    private val _uiState = MutableStateFlow(DetailsUiState())
    val uiState: StateFlow<DetailsUiState> = _uiState
    
    /**
     * Función para cargar los detalles de una comida específica
     */
    fun loadMealDetails(mealId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            try {
                val meal = repository.getMealById(mealId)
                _uiState.update { it.copy(isLoading = false, meal = meal, error = null) }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = "Error al cargar los detalles de la comida: ${e.message}") }
            }
        }
    }
}