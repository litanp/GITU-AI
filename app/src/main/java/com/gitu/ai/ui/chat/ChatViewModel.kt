package com.gitu.ai.ui.chat

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.gitu.ai.R
import com.gitu.ai.data.ChatApi
import com.gitu.ai.data.Message
import com.gitu.ai.data.ServerSettings
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class ChatViewModel(app: Application) : AndroidViewModel(app) {
    private val settings = ServerSettings(app)
    val messages = mutableStateListOf<Message>()
    var loading by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    fun send(text: String) {
        if (loading || text.isBlank()) return
        messages.add(Message("user", text.trim()))
        request()
    }

    fun retry() {
        if (!loading && messages.lastOrNull()?.role == "user") request()
    }

    private fun request() {
        error = null
        if (!settings.url.startsWith("https://") || settings.token.isEmpty()) {
            error = getApplication<Application>().getString(R.string.setup_needed)
            return
        }
        loading = true
        viewModelScope.launch {
            try {
                val reply = ChatApi.reply(settings.url, settings.token, messages.toList())
                messages.add(Message("model", reply))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                error = e.message ?: e.toString()
            } finally {
                loading = false
            }
        }
    }
}
