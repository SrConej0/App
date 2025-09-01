package com.example.app.ui.screens.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app.data.model.LoginCredentials
import com.example.app.data.repository.Repository
import com.example.app.di.AppModule
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Estado de la UI para la pantalla de login
 */
data class LoginUiState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val error: String? = null
)

/**
 * ViewModel para la pantalla de login
 * Maneja la lógica de autenticación
 */
class LoginViewModel(
    private val repository: Repository = AppModule.repository
) : ViewModel() {
    
    // Estado de la UI
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState
    
    /**
     * Función para iniciar sesión
     */
    fun login(username: String, password: String) {
        // Validación básica
        if (username.isBlank() || password.isBlank()) {
            _uiState.update { it.copy(error = "Usuario y contraseña son requeridos") }
            return
        }
        
        // Actualizar estado a cargando
        _uiState.update { it.copy(isLoading = true, error = null) }
        
        // Llamar al repositorio para autenticar
        viewModelScope.launch {
            try {
                val credentials = LoginCredentials(username, password)
                val result = repository.login(credentials)
                
                if (result.isAuthenticated) {
                    _uiState.update { it.copy(isLoading = false, isAuthenticated = true, error = null) }
                } else {
                    _uiState.update { it.copy(isLoading = false, error = result.error) }
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = "Error: ${e.message}") }
            }
        }
    }
}