package com.example.musicaapp.ui.components

import android.R.attr.icon
import android.R.attr.label
import android.R.attr.onClick
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import com.example.musicaapp.ui.navigation.TopLevelDestination
import androidx.compose.material3.NavigationBarItem

@Composable
fun AppNavigationBar(
    currentRoute: NavKey,
    onNavigate: (NavKey) -> Unit
) {
    NavigationBar {
        TopLevelDestination.entries.forEach { destination ->
            NavigationBarItem(
                selected = currentRoute == destination.route,
                onClick = { onNavigate(destination.route)},
                icon = {
                    Icon(
                        imageVector = destination.icon,
                        contentDescription = destination.label
                    )
            },
            label = { Text(text = destination.label)}
            )
        }
    }
}