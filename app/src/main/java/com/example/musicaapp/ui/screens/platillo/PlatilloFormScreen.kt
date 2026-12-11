package com.example.musicaapp.ui.screens.platillo

import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.musicaapp.ui.components.ErrorView
import com.example.musicaapp.ui.components.Loading
import com.example.musicaapp.ui.components.TopBar

@Composable
fun PlatilloFormRoute(
    viewModel: PlatilloFormViewModel,
    platilloId: Int?,
    onBack: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(platilloId) {
        viewModel.loadForm(platilloId)
    }

    LaunchedEffect(uiState.isSaved) {
        if (uiState.isSaved) {
            viewModel.resetSavedState()
            onBack()
        }
    }

    PlatilloFormScreen(
        uiState = uiState,
        onNombreChange = viewModel::onNombreChange,
        onDescripcionChange = viewModel::onDescripcionChange,
        onPrecioChange = viewModel::onPrecioChange,
        onCategoriaChange = viewModel::onCategoriaChange,
        onSaveClick = viewModel::savePlatillo,
        onBack = onBack,
        onRetry = viewModel::retryLoad,
    )
}

@Composable
fun PlatilloFormScreen(
    uiState: PlatilloFormUiState,
    onNombreChange: (String) -> Unit,
    onDescripcionChange: (String) -> Unit,
    onPrecioChange: (String) -> Unit,
    onCategoriaChange: (Int) -> Unit,
    onSaveClick: () -> Unit,
    onBack: () -> Unit,
    onRetry: () -> Unit,
) {
    var expanded by remember {
        mutableStateOf(false)
    }

    val selectedCategoria = uiState.categorias.find {
        it.id == uiState.categoriaId
    }

    Scaffold(
        topBar = {
            TopBar(
                title = if (uiState.isEditing) {
                    "Editar platillo"
                } else {
                    "Nuevo platillo"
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
                        message = "Cargando información...",
                    )
                }

                uiState.errorMessage != null &&
                        (uiState.categorias.isEmpty() ||
                                (uiState.isEditing && uiState.nombre.isEmpty())) -> {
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
                                "Modificar platillo"
                            } else {
                                "Registrar platillo"
                            },
                            style = MaterialTheme.typography.headlineSmall,
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        OutlinedTextField(
                            value = uiState.nombre,
                            onValueChange = onNombreChange,
                            modifier = Modifier.fillMaxWidth(),
                            label = {
                                Text("Nombre del platillo")
                            },
                            placeholder = {
                                Text("Ej. Hamburguesa clásica")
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

                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedTextField(
                            value = uiState.precio,
                            onValueChange = onPrecioChange,
                            modifier = Modifier.fillMaxWidth(),
                            label = {
                                Text("Precio")
                            },
                            placeholder = {
                                Text("Ej. 125.50")
                            },
                            singleLine = true,
                            enabled = !uiState.isSaving,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Decimal,
                            ),
                            isError = uiState.precioError != null,
                            supportingText = {
                                uiState.precioError?.let {
                                    Text(it)
                                }
                            },
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Box(
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            OutlinedTextField(
                                value = selectedCategoria?.nombre
                                    ?: "",
                                onValueChange = {},
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        if (!uiState.isSaving) {
                                            expanded = true
                                        }
                                    },
                                readOnly = true,
                                enabled = !uiState.isSaving,
                                label = {
                                    Text("Categoría")
                                },
                                placeholder = {
                                    Text("Selecciona una categoría")
                                },
                                trailingIcon = {
                                    IconButton(
                                        onClick = { expanded = true },
                                        enabled = !uiState.isSaving,
                                    ) {
                                        androidx.compose.material3.Icon(
                                            imageVector = Icons.Default.ArrowDropDown,
                                            contentDescription = "Seleccionar categoría",
                                        )
                                    }
                                },
                                isError = uiState.categoriaError != null,
                                supportingText = {
                                    uiState.categoriaError?.let {
                                        Text(it)
                                    }
                                },
                            )

                            DropdownMenu(
                                expanded = expanded,
                                onDismissRequest = {
                                    expanded = false
                                },
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                uiState.categorias.forEach { categoria ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(categoria.nombre)
                                        },
                                        onClick = {
                                            onCategoriaChange(categoria.id)
                                            expanded = false
                                        },
                                    )
                                }
                            }
                        }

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
                                        "Crear platillo"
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
