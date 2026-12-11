package com.example.musicaapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.musicaapp.di.AppContainer
import com.example.musicaapp.ui.screens.auth.LoginRoute
import com.example.musicaapp.ui.screens.auth.LoginViewModel
import com.example.musicaapp.ui.screens.auth.RegisterScreen
import com.example.musicaapp.ui.screens.auth.RegisterViewModel
import com.example.musicaapp.ui.screens.categoria.CategoriaFormRoute
import com.example.musicaapp.ui.screens.categoria.CategoriaFormViewModel
import com.example.musicaapp.ui.screens.categoria.CategoriaListScreen
import com.example.musicaapp.ui.screens.categoria.CategoriaListViewModel
import com.example.musicaapp.ui.screens.home.HomeScreen
import com.example.musicaapp.ui.screens.platillo.PlatilloFormRoute
import com.example.musicaapp.ui.screens.platillo.PlatilloFormViewModel
import com.example.musicaapp.ui.screens.platillo.PlatilloListRoute
import com.example.musicaapp.ui.screens.platillo.PlatilloListViewModel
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
                        navigator.navigate(LoginKey)
                    }
                )
            }

            entry<LoginKey> {
                val vm: LoginViewModel = viewModel(
                    factory = object : ViewModelProvider.Factory {
                        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                            @Suppress("UNCHECKED_CAST")
                            return LoginViewModel(container.authRepository) as T
                        }
                    }
                )
                LoginRoute(
                    viewModel = vm,
                    onLoginSuccess = { navigator.replaceAll(HomeKey) },
                    onNavigateToRegister = { navigator.navigate(RegisterKey) },
                )
            }

            entry<RegisterKey> {
                val vm: RegisterViewModel = viewModel(
                    factory = object : ViewModelProvider.Factory {
                        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                            @Suppress("UNCHECKED_CAST")
                            return RegisterViewModel(container.authRepository) as T
                        }
                    }
                )
                RegisterScreen(
                    onBack = { navigator.goBack() },
                    onRegistered = {
                        navigator.backStack.clear()
                        navigator.navigate(HomeKey)
                    },
                    viewModel = vm
                )
            }

            entry<HomeKey> {
                HomeScreen(
                    onLogout = {
                        navigator.backStack.clear()
                        navigator.navigate(LoginKey)
                    },
                    onNavigateToCategorias = { navigator.navigate(CategoriasListKey) },
                    onNavigateToPlatillos = { navigator.navigate(PlatillosListKey) }
                )
            }

            entry<CategoriasListKey> {
                val vm: CategoriaListViewModel = viewModel(
                    factory = object : ViewModelProvider.Factory {
                        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                            @Suppress("UNCHECKED_CAST")
                            return CategoriaListViewModel(container.categoriaRepository) as T
                        }
                    }
                )
                CategoriaListScreen(
                    viewModel = vm,
                    onBack = { navigator.goBack() },
                    onNavigateToForm = { id -> navigator.navigate(CategoriaFormKey(id)) }
                )
            }

            entry<CategoriaFormKey> { key ->
                val vm: CategoriaFormViewModel = viewModel(
                    factory = CategoriaFormViewModel.Factory
                )
                CategoriaFormRoute(
                    viewModel = vm,
                    categoriaId = key.id,
                    onBack = { navigator.goBack() }
                )
            }

            entry<PlatillosListKey> {
                val vm: PlatilloListViewModel = viewModel(
                    factory = object : ViewModelProvider.Factory {
                        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                            @Suppress("UNCHECKED_CAST")
                            return PlatilloListViewModel(container.platilloRepository) as T
                        }
                    }
                )
                PlatilloListRoute(
                    viewModel = vm,
                    onBack = { navigator.goBack() },
                    onCreateClick = { navigator.navigate(PlatilloFormKey()) },
                    onEditClick = { id -> navigator.navigate(PlatilloFormKey(id)) },
                )
            }

            entry<PlatilloFormKey> { key ->
                val vm: PlatilloFormViewModel = viewModel(
                    factory = PlatilloFormViewModel.Factory
                )
                PlatilloFormRoute(
                    viewModel = vm,
                    platilloId = key.id,
                    onBack = { navigator.goBack() },
                )
            }
        }
    )
}
