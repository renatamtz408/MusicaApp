package com.example.musicaapp.ui.screens.categoria

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.musicaapp.MusicaApp
import com.example.musicaapp.data.ApiResult
import com.example.musicaapp.data.repository.CategoriaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CategoriaFormUiState(
    val nombre: String = "",
    val descripcion: String = "",
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val errorMessage: String? = null,
    val nombreError: String? = null,
    val isSaved: Boolean = false,
    val isEditing: Boolean = false,
)

class CategoriaFormViewModel(
    private val categoriaRepository: CategoriaRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(CategoriaFormUiState())
    val uiState: StateFlow<CategoriaFormUiState> = _uiState.asStateFlow()

    private var categoriaId: Int? = null

    fun loadCategoria(id: Int, force: Boolean = false) {
        if (categoriaId == id && _uiState.value.isEditing && !force) return

        categoriaId = id

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    isEditing = true,
                    errorMessage = null,
                )
            }

            when (val result = categoriaRepository.getCategoria(id)) {
                is ApiResult.Success -> {
                    _uiState.update {
                        it.copy(
                            nombre = result.data.nombre,
                            descripcion = result.data.descripcion.orEmpty(),
                            isLoading = false,
                            errorMessage = null,
                        )
                    }
                }

                is ApiResult.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = result.message,
                        )
                    }
                }
            }
        }
    }

    fun onNombreChange(value: String) {
        _uiState.update {
            it.copy(
                nombre = value,
                nombreError = null,
                errorMessage = null,
            )
        }
    }

    fun onDescripcionChange(value: String) {
        _uiState.update {
            it.copy(
                descripcion = value,
                errorMessage = null,
            )
        }
    }

    fun saveCategoria() {
        val current = _uiState.value

        if (current.isLoading || current.isSaving) return

        val nombre = current.nombre.trim()
        val descripcion = current.descripcion.trim()
            .takeIf { it.isNotEmpty() }

        if (nombre.isBlank()) {
            _uiState.update {
                it.copy(
                    nombreError = "El nombre de la categoría es obligatorio.",
                    errorMessage = null,
                )
            }
            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isSaving = true,
                    errorMessage = null,
                    nombreError = null,
                )
            }

            val result = if (categoriaId == null) {
                categoriaRepository.createCategoria(nombre, descripcion)
            } else {
                categoriaRepository.updateCategoria(
                    id = categoriaId!!,
                    nombre = nombre,
                    descripcion = descripcion,
                )
            }

            when (result) {
                is ApiResult.Success -> {
                    _uiState.update {
                        it.copy(
                            isSaving = false,
                            isSaved = true,
                        )
                    }
                }

                is ApiResult.Error -> {
                    _uiState.update {
                        it.copy(
                            isSaving = false,
                            errorMessage = result.message,
                        )
                    }
                }
            }
        }
    }

    fun retryLoad() {
        categoriaId?.let {
            loadCategoria(it, force = true)
        }
    }

    fun resetSavedState() {
        _uiState.update {
            it.copy(isSaved = false)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[
                    ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY
                ] as MusicaApp

                CategoriaFormViewModel(
                    app.container.categoriaRepository
                )
            }
        }
    }
}