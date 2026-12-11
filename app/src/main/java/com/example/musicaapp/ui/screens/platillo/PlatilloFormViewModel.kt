package com.example.musicaapp.ui.screens.platillo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.musicaapp.MusicaApp
import com.example.musicaapp.data.ApiResult
import com.example.musicaapp.data.remote.dto.CategoriaDto
import com.example.musicaapp.data.repository.CategoriaRepository
import com.example.musicaapp.data.repository.PlatilloRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PlatilloFormUiState(
    val nombre: String = "",
    val descripcion: String = "",
    val precio: String = "",
    val categorias: List<CategoriaDto> = emptyList(),
    val categoriaId: Int? = null,
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val errorMessage: String? = null,
    val nombreError: String? = null,
    val precioError: String? = null,
    val categoriaError: String? = null,
    val isSaved: Boolean = false,
    val isEditing: Boolean = false,
)

class PlatilloFormViewModel(
    private val platilloRepository: PlatilloRepository,
    private val categoriaRepository: CategoriaRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlatilloFormUiState())
    val uiState: StateFlow<PlatilloFormUiState> = _uiState.asStateFlow()

    private var platilloId: Int? = null
    private var hasLoadedForm = false

    fun loadForm(id: Int? = null, force: Boolean = false) {
        if (hasLoadedForm && platilloId == id && !force) return

        val isNewForm = !hasLoadedForm || platilloId != id
        platilloId = id
        hasLoadedForm = true

        viewModelScope.launch {
            _uiState.update {
                if (isNewForm) {
                    PlatilloFormUiState(isLoading = true, isEditing = id != null)
                } else {
                    it.copy(
                        isLoading = true,
                        isEditing = id != null,
                        errorMessage = null,
                    )
                }
            }

            when (val result = categoriaRepository.getCategorias()) {
                is ApiResult.Success -> {
                    _uiState.update {
                        it.copy(
                            categorias = result.data,
                            isLoading = false,
                        )
                    }

                    if (id != null) {
                        loadPlatillo(id)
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

    private suspend fun loadPlatillo(id: Int) {
        _uiState.update {
            it.copy(
                isLoading = true,
                errorMessage = null,
            )
        }

        when (val result = platilloRepository.getPlatillo(id)) {
            is ApiResult.Success -> {
                _uiState.update {
                    it.copy(
                        nombre = result.data.nombre,
                        descripcion = result.data.descripcion.orEmpty(),
                        precio = result.data.precio,
                        categoriaId = result.data.categoria_id,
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

    fun onPrecioChange(value: String) {
        _uiState.update {
            it.copy(
                precio = value,
                precioError = null,
                errorMessage = null,
            )
        }
    }

    fun onCategoriaChange(value: Int) {
        _uiState.update {
            it.copy(
                categoriaId = value,
                categoriaError = null,
                errorMessage = null,
            )
        }
    }

    fun savePlatillo() {
        val current = _uiState.value

        if (current.isLoading || current.isSaving) return

        val nombre = current.nombre.trim()
        val descripcion = current.descripcion.trim()
            .takeIf { it.isNotEmpty() }
        val precio = current.precio.trim().toDoubleOrNull()
        val categoriaId = current.categoriaId

        var hasError = false

        if (nombre.isBlank()) {
            _uiState.update {
                it.copy(
                    nombreError = "El nombre del platillo es obligatorio.",
                )
            }
            hasError = true
        }

        if (precio == null || precio <= 0.0) {
            _uiState.update {
                it.copy(
                    precioError = "Ingresa un precio válido mayor a cero.",
                )
            }
            hasError = true
        }

        if (categoriaId == null) {
            _uiState.update {
                it.copy(
                    categoriaError = "Selecciona una categoría.",
                )
            }
            hasError = true
        }

        if (hasError) return

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isSaving = true,
                    errorMessage = null,
                )
            }

            val result = if (platilloId == null) {
                platilloRepository.createPlatillo(
                    categoriaId = categoriaId!!,
                    nombre = nombre,
                    descripcion = descripcion,
                    precio = precio!!,
                )
            } else {
                platilloRepository.updatePlatillo(
                    id = platilloId!!,
                    categoriaId = categoriaId!!,
                    nombre = nombre,
                    descripcion = descripcion,
                    precio = precio!!,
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
        loadForm(platilloId, force = true)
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

                PlatilloFormViewModel(
                    platilloRepository = app.container.platilloRepository,
                    categoriaRepository = app.container.categoriaRepository,
                )
            }
        }
    }
}
