package com.gitu.ai.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.gitu.ai.R

/** Honest stand-in for screens that later stages will build. */
@Composable
fun PlaceholderScreen(title: String, detail: String? = null, onBack: () -> Unit) {
    Column(
        Modifier.fillMaxSize().safeDrawingPadding().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextButton(onBack) { Text(stringResource(R.string.back)) }
        Text(title, style = MaterialTheme.typography.headlineSmall)
        detail?.let { Text(it) }
        Text(stringResource(R.string.not_ready))
    }
}
