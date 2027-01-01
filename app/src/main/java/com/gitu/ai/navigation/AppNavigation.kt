package com.gitu.ai.navigation

import android.net.Uri
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gitu.ai.R
import com.gitu.ai.ui.home.HomeScreen
import com.gitu.ai.ui.screens.PlaceholderScreen

@Composable
fun AppNavigation() {
    val nav = rememberNavController()
    val back: () -> Unit = { nav.popBackStack() }
    Surface {
        NavHost(nav, startDestination = "home") {
            composable("home") {
                HomeScreen(
                    onMessage = { nav.navigate("chat/${Uri.encode(it)}") },
                    onOpen = { nav.navigate(it) }
                )
            }
            composable("chat/{message}") { entry ->
                val message = entry.arguments?.getString("message").orEmpty()
                PlaceholderScreen("AI Chat", stringResource(R.string.your_message, message), back)
            }
            composable("settings") { PlaceholderScreen(stringResource(R.string.settings), onBack = back) }
            composable("document") { PlaceholderScreen(stringResource(R.string.document), onBack = back) }
            composable("memory") { PlaceholderScreen(stringResource(R.string.memory), onBack = back) }
        }
    }
}
