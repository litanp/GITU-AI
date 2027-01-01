package com.gitu.ai.data

import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

data class Message(val role: String, val text: String)

object ChatApi {
    suspend fun reply(url: String, token: String, history: List<Message>): String = withContext(Dispatchers.IO) {
        val body = JSONObject().put("messages", JSONArray().apply {
            history.forEach { put(JSONObject().put("role", it.role).put("text", it.text)) }
        }).toString()

        val connection = URL(url).openConnection() as HttpURLConnection
        try {
            connection.requestMethod = "POST"
            connection.connectTimeout = 15_000
            connection.readTimeout = 60_000
            connection.doOutput = true
            connection.setRequestProperty("Content-Type", "application/json; charset=utf-8")
            connection.setRequestProperty("x-app-token", token)
            connection.outputStream.use { it.write(body.toByteArray()) }

            val ok = connection.responseCode in 200..299
            val stream = if (ok) connection.inputStream else connection.errorStream
            val text = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
            val json = runCatching { JSONObject(text) }.getOrNull()
            if (!ok || json == null || !json.has("reply")) {
                throw IOException(json?.optString("error")?.ifEmpty { null } ?: "HTTP ${connection.responseCode}")
            }
            json.getString("reply")
        } finally {
            connection.disconnect()
        }
    }
}
