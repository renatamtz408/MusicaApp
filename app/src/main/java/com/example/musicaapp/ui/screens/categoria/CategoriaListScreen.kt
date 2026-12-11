package com.example.musicaapp.ui.screens.categoria

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.musicaapp.ui.components.TopBar
import com.example.musicaapp.ui.components.ConfirmDeleteDialog
import com.example.musicaapp.ui.components.ErrorView
import com.example.musicaapp.ui.components.Loading

@Composable
fun CategoriaListScreen(
    viewModel: CategoriaListViewModel,
    onBack: () -> Unit,
    onNavigateToForm: (Int?) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }
    var categoriaIdToDelete by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(Unit) {
        viewModel.loadCategorias()
    }

    Scaffold(
        topBar = {
            TopBar(
                title = "Categorías",
                navigationIcon = Icons.AutoMirrored.Filled.ArrowBack,
                onNavigationClick = onBack,
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            if (uiState.isLoading) {
                Loading()
            } else if (uiState.errorMessage != null) {
                ErrorView(
                    message = uiState.errorMessage!!,
                    onRetry = { viewModel.loadCategorias() },
                )
            } else if (uiState.categorias.isEmpty()) {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    Text("No hay categorías registradas")
                }
            } else {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(uiState.categorias) { categoria ->
                        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = categoria.nombre, style = MaterialTheme.typography.titleMedium)
                                    Text(text = categoria.descripcion ?: "Sin descripción", style = MaterialTheme.typography.bodySmall)
                                }
                                TextButton(onClick = { onNavigateToForm(categoria.id) }) {
                                    Text("Editar")
                                }
                                TextButton(onClick = {
                                    categoriaIdToDelete = categoria.id
                                    showDeleteDialog = true
                                }) {
                                    Text("Eliminar", color = MaterialTheme.colorScheme.error)
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { onNavigateToForm(null) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Crear Nueva Categoría")
            }
        }
    }

    if (showDeleteDialog && categoriaIdToDelete != null) {
        val categoriaAEliminar = uiState.categorias.find { it.id == categoriaIdToDelete }
        ConfirmDeleteDialog(
            itemName = categoriaAEliminar?.nombre ?: "esta categoría",
            onConfirm = {
                viewModel.deleteCategoria(categoriaIdToDelete!!)
                showDeleteDialog = false
            },
            onDismiss = { showDeleteDialog = false }
        )
    }
}
