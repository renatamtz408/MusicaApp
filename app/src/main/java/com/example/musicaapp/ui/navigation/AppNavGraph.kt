package com.example.musicaapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.musicaapp.di.AppContainer
import com.example.musicaapp.ui.navigation.RegisterKey

@Composable
fun AppNavGraph(container: AppContainer) {
    val navigator = remember { Navigator(SplashKey) }

    NavDisplay(
        backStack = navigator.backStack,
        onBack = { navigator.goBack() },

        entryProvider = entryProvider {
            entry<SplashKey> {

            }
            entry<LoginKey> {
                // LoginScreen()
            }

            entry<RegisterKey> {
                // RegisterScreen()
            }

            entry<HomeKey> {
                // HomeScreen()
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