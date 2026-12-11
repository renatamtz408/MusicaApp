package com.example.musicaapp.ui.screens.platillo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.musicaapp.MusicaApp
import com.example.musicaapp.data.ApiResult
import com.example.musicaapp.data.remote.dto.PlatilloDto
import com.example.musicaapp.data.repository.PlatilloRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PlatilloListUiState(
    val platillos: List<PlatilloDto> = emptyList(),
    val isLoading: Boolean = false,
    val isDeleting: Boolean = false,
    val errorMessage: String? = null,
    val deleteErrorMessage: String? = null,
)

class PlatilloListViewModel(
    private val platilloRepository: PlatilloRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlatilloListUiState())
    val uiState: StateFlow<PlatilloListUiState> = _uiState.asStateFlow()

    init {
        observePlatilloChanges()
        loadPlatillos()
    }

    private fun observePlatilloChanges() {
        viewModelScope.launch {
            platilloRepository.changes.collect {
                loadPlatillos()
            }
        }
    }

    fun loadPlatillos() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null,
                )
            }

            when (val result = platilloRepository.getPlatillos()) {
                is ApiResult.Success -> {
                    _uiState.update {
                        it.copy(
                            platillos = result.data,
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

    fun deletePlatillo(id: Int) {
        if (_uiState.value.isDeleting) return

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isDeleting = true,
                    deleteErrorMessage = null,
                )
            }

            when (val result = platilloRepository.deletePlatillo(id)) {
                is ApiResult.Success -> {
                    _uiState.update {
                        it.copy(
                            platillos = it.platillos.filterNot { platillo ->
                                platillo.id == id
                            },
                            isDeleting = false,
                        )
                    }
                }

                is ApiResult.Error -> {
                    _uiState.update {
                        it.copy(
                            isDeleting = false,
                            deleteErrorMessage = result.message,
                        )
                    }
                }
            }
        }
    }

    fun clearDeleteError() {
        _uiState.update {
            it.copy(deleteErrorMessage = null)
        }
    }

    fun retryLoad() {
        loadPlatillos()
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[
                    ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY
                ] as MusicaApp

                PlatilloListViewModel(
                    app.container.platilloRepository
                )
            }
        }
    }
}