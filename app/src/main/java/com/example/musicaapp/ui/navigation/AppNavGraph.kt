package com.example.musicaapp.ui.navigation

import android.window.SplashScreen
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.musicaapp.di.AppContainer
import com.example.musicaapp.ui.navigation.RegisterKey
import com.example.musicaapp.ui.screens.auth.RegisterScreen
import com.example.musicaapp.ui.screens.auth.RegisterViewModel
import com.example.musicaapp.ui.screens.home.HomeScreen
import androidx.lifecycle.ViewModelProvider
import com.example.musicaapp.ui.screens.splash.SplashScreen

@Composable
fun AppNavGraph(container: AppContainer) {
    val navigator = remember { Navigator(SplashKey) }

    NavDisplay(
        backStack = navigator.backStack,
        onBack = { navigator.goBack() },

        entryProvider = entryProvider {
            entry<SplashKey> {
                SplashScreen(
                    tokenManager = container.tokenManager,
                    onNavigateToHome = {
                        navigator.backStack.clear()
                        navigator.navigate(HomeKey)
                    },
                    onNavigateToLogin = {
                        navigator.backStack.clear()
                        navigator.navigate(RegisterKey)
                    }
                )
            }
            entry<LoginKey> {
                // LoginScreen()
            }

            entry<RegisterKey> {
                val vm: RegisterViewModel = viewModel(
                    factory = object : ViewModelProvider.Factory {
                        override fun <T: androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                            @Suppress("UNCHECKED_CAST")
                            return RegisterViewModel(container.authRepository) as T
                        }
                    }
                )
                RegisterScreen(
                    onBack = { navigator.goBack() },
                    onRegistered = { navigator.replaceAll(HomeKey) },
                    viewModel = vm
                )
            }

            entry<HomeKey> {
                HomeScreen(
                    onLogout = { navigator.replaceAll(LoginKey) },
                    onNavigateToPlatillos = {navigator.navigate(PlatillosListKey)},
                    onNavigateToCategorias = { navigator.navigate(CategoriasListKey)}
                )
            }

            entry<CategoriasListKey> {
                // CategoriasListScreen(onCategoriaClick = { id -> navigator.navigate(CategoriaFormKey(id)) })
            }

            entry<CategoriaFormKey> { key ->
                // CategoriaFormScreen(categoriaId = key.id)
            }

            entry<PlatillosListKey> {
                // PlatillosListScreen(onPlatilloClick = { id -> navigator.navigate(PlatilloFormKey(id)) })
            }

            entry<PlatilloFormKey> { key ->
                // PlatilloFormScreen(platilloId = key.id)
            }
        }



    )
}