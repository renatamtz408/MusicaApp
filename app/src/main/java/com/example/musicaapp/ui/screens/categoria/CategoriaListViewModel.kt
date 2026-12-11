package com.example.musicaapp.ui.screens.categoria

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.musicaapp.data.ApiResult
import com.example.musicaapp.data.remote.dto.CategoriaDto
import com.example.musicaapp.data.repository.CategoriaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

data class CategoriaListUiState(
    val categorias: List<CategoriaDto> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class CategoriaListViewModel(
    private val repository: CategoriaRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CategoriaListUiState())
    val uiState: StateFlow<CategoriaListUiState> = _uiState

    init {
        viewModelScope.launch {
            repository.changes.collect {
                loadCategorias()
            }
        }
    }

    fun loadCategorias() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)

            when (val result = repository.getCategorias()) {
                is ApiResult.Success -> {
                    _uiState.value = _uiState.value.copy(
                        categorias = result.data,
                        isLoading = false
                    )
                }
                is ApiResult.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = result.message
                    )
                }
            }
        }
    }

    fun deleteCategoria(id: Int) {
        viewModelScope.launch {
            when (repository.deleteCategoria(id)) {
                is ApiResult.Success -> Unit
                is ApiResult.Error -> {
                    _uiState.value = _uiState.value.copy(errorMessage = "No se pudo eliminar")
                }
            }
        }
    }
}
