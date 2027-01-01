package com.gitu.ai.data

import android.content.Context

/** Kept in app-private storage; backup is disabled in the manifest. */
class ServerSettings(context: Context) {
    private val prefs = context.getSharedPreferences("server", Context.MODE_PRIVATE)
    val url: String get() = prefs.getString("url", "").orEmpty()
    val token: String get() = prefs.getString("token", "").orEmpty()

    fun save(url: String, token: String) {
        prefs.edit().putString("url", url.trim()).putString("token", token.trim()).apply()
    }
}
