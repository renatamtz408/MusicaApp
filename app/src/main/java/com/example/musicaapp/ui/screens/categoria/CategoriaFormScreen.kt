package com.example.musicaapp.ui.screens.categoria

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.musicaapp.ui.components.ErrorView
import com.example.musicaapp.ui.components.Loading
import com.example.musicaapp.ui.components.TopBar

@Composable
fun CategoriaFormRoute(
    viewModel: CategoriaFormViewModel,
    categoriaId: Int?,
    onBack: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(categoriaId) {
        if (categoriaId != null) {
            viewModel.loadCategoria(categoriaId)
        }
    }

    LaunchedEffect(uiState.isSaved) {
        if (uiState.isSaved) {
            viewModel.resetSavedState()
            onBack()
        }
    }

    CategoriaFormScreen(
        uiState = uiState,
        onNombreChange = viewModel::onNombreChange,
        onDescripcionChange = viewModel::onDescripcionChange,
        onSaveClick = viewModel::saveCategoria,
        onBack = onBack,
        onRetry = viewModel::retryLoad,
    )
}

@Composable
fun CategoriaFormScreen(
    uiState: CategoriaFormUiState,
    onNombreChange: (String) -> Unit,
    onDescripcionChange: (String) -> Unit,
    onSaveClick: () -> Unit,
    onBack: () -> Unit,
    onRetry: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopBar(
                title = if (uiState.isEditing) {
                    "Editar categoría"
                } else {
                    "Nueva categoría"
                },
                navigationIcon = Icons.AutoMirrored.Filled.ArrowBack,
                onNavigationClick = onBack,
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center,
        ) {
            when {
                uiState.isLoading -> {
                    Loading(
                        modifier = Modifier.fillMaxSize(),
                        message = "Cargando categoría...",
                    )
                }

                uiState.isEditing &&
                        uiState.nombre.isEmpty() &&
                        uiState.errorMessage != null -> {
                    ErrorView(
                        message = uiState.errorMessage,
                        onRetry = onRetry,
                        modifier = Modifier.fillMaxSize(),
                    )
                }

                else -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(20.dp),
                        verticalArrangement = Arrangement.Top,
                    ) {
                        Text(
                            text = if (uiState.isEditing) {
                                "Modificar categoría"
                            } else {
                                "Registrar categoría"
                            },
                            style = MaterialTheme.typography.headlineSmall,
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        OutlinedTextField(
                            value = uiState.nombre,
                            onValueChange = onNombreChange,
                            modifier = Modifier.fillMaxWidth(),
                            label = {
                                Text("Nombre de la categoría")
                            },
                            placeholder = {
                                Text("Ej. Bebidas")
                            },
                            singleLine = true,
                            enabled = !uiState.isSaving,
                            isError = uiState.nombreError != null,
                            supportingText = {
                                uiState.nombreError?.let {
                                    Text(it)
                                }
                            },
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedTextField(
                            value = uiState.descripcion,
                            onValueChange = onDescripcionChange,
                            modifier = Modifier.fillMaxWidth(),
                            label = {
                                Text("Descripción")
                            },
                            placeholder = {
                                Text("Descripción opcional")
                            },
                            minLines = 3,
                            enabled = !uiState.isSaving,
                        )

                        if (uiState.errorMessage != null) {
                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = uiState.errorMessage,
                                color = MaterialTheme.colorScheme.error,
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = onSaveClick,
                            modifier = Modifier.fillMaxWidth(),
                            enabled = !uiState.isSaving,
                        ) {
                            if (uiState.isSaving) {
                                CircularProgressIndicator(
                                    modifier = Modifier.height(20.dp),
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    strokeWidth = 2.dp,
                                )
                            } else {
                                Text(
                                    if (uiState.isEditing) {
                                        "Guardar cambios"
                                    } else {
                                        "Crear categoría"
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}