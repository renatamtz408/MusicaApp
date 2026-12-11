package com.example.musicaapp.ui.screens.platillo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.musicaapp.data.remote.dto.PlatilloDto
import com.example.musicaapp.ui.components.ConfirmDeleteDialog
import com.example.musicaapp.ui.components.ErrorView
import com.example.musicaapp.ui.components.Loading
import com.example.musicaapp.ui.components.TopBar

@Composable
fun PlatilloListRoute(
    viewModel: PlatilloListViewModel,
    onBack: () -> Unit,
    onCreateClick: () -> Unit,
    onEditClick: (Int) -> Unit,
) {
    val uiState by viewModel.uiState.collectAsState()

    PlatilloListScreen(
        uiState = uiState,
        onBack = onBack,
        onCreateClick = onCreateClick,
        onEditClick = onEditClick,
        onDeleteClick = viewModel::deletePlatillo,
        onRetry = viewModel::retryLoad,
        onClearDeleteError = viewModel::clearDeleteError,
    )
}

@Composable
fun PlatilloListScreen(
    uiState: PlatilloListUiState,
    onBack: () -> Unit,
    onCreateClick: () -> Unit,
    onEditClick: (Int) -> Unit,
    onDeleteClick: (Int) -> Unit,
    onRetry: () -> Unit,
    onClearDeleteError: () -> Unit,
) {
    var selectedPlatillo by remember {
        mutableStateOf<PlatilloDto?>(null)
    }

    Scaffold(
        topBar = {
            TopBar(
                title = "Platillos",
                navigationIcon = Icons.AutoMirrored.Filled.ArrowBack,
                onNavigationClick = onBack,
                actionIcon = Icons.Default.Add,
                onActionClick = onCreateClick,
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
        ) {
            when {
                uiState.isLoading && uiState.platillos.isEmpty() -> {
                    Loading(
                        modifier = Modifier.fillMaxSize(),
                        message = "Cargando platillos...",
                    )
                }

                uiState.errorMessage != null &&
                        uiState.platillos.isEmpty() -> {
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
                            .padding(16.dp),
                    ) {
                        Text(
                            text = "Administrar platillos",
                            style = MaterialTheme.typography.headlineSmall,
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        if (uiState.deleteErrorMessage != null) {
                            Text(
                                text = uiState.deleteErrorMessage,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodyMedium,
                            )

                            TextButton(
                                onClick = onClearDeleteError,
                            ) {
                                Text("Cerrar")
                            }
                        }

                        if (uiState.isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier
                                    .align(Alignment.CenterHorizontally)
                                    .padding(8.dp),
                            )
                        }

                        if (uiState.platillos.isEmpty()) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text("No hay platillos registrados.")
                            }
                        } else {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                items(
                                    items = uiState.platillos,
                                    key = { it.id },
                                ) { platillo ->

                                    PlatilloItem(
                                        platillo = platillo,
                                        onEditClick = {
                                            onEditClick(platillo.id)
                                        },
                                        onDeleteClick = {
                                            selectedPlatillo = platillo
                                        },
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    selectedPlatillo?.let { platillo ->
        ConfirmDeleteDialog(
            itemName = platillo.nombre,
            onConfirm = {
                onDeleteClick(platillo.id)
                selectedPlatillo = null
            },
            onDismiss = {
                selectedPlatillo = null
            },
        )
    }
}

@Composable
private fun PlatilloItem(
    platillo: PlatilloDto,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier.weight(1f),
            ) {
                Text(
                    text = platillo.nombre,
                    style = MaterialTheme.typography.titleMedium,
                )

                Text(
                    text = platillo.categoria?.nombre
                        ?: "Sin categoría",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary,
                )

                if (!platillo.descripcion.isNullOrBlank()) {
                    Text(
                        text = platillo.descripcion,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "$${platillo.precio}",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary,
                )
            }

            IconButton(
                onClick = onEditClick,
            ) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Editar platillo",
                )
            }

            IconButton(
                onClick = onDeleteClick,
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar platillo",
                    tint = MaterialTheme.colorScheme.error,
                )
            }
        }
    }
}