package com.gitu.ai.navigation

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gitu.ai.R
import com.gitu.ai.ui.chat.ChatScreen
import com.gitu.ai.ui.chat.ChatViewModel
import com.gitu.ai.ui.home.HomeScreen
import com.gitu.ai.ui.screens.PlaceholderScreen
import com.gitu.ai.ui.settings.SettingsScreen

@Composable
fun AppNavigation() {
    val nav = rememberNavController()
    val chat: ChatViewModel = viewModel()
    val back: () -> Unit = { nav.popBackStack() }
    Surface {
        NavHost(nav, startDestination = "home") {
            composable("home") {
                HomeScreen(
                    onMessage = { chat.send(it); nav.navigate("chat") },
                    onOpen = { nav.navigate(it) }
                )
            }
            composable("chat") { ChatScreen(chat, back, { nav.navigate("settings") }) }
            composable("settings") { SettingsScreen(back) }
            composable("document") { PlaceholderScreen(stringResource(R.string.document), onBack = back) }
            composable("memory") { PlaceholderScreen(stringResource(R.string.memory), onBack = back) }
        }
    }
}
