package com.gitu.ai.ui.settings

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.gitu.ai.R
import com.gitu.ai.data.ServerSettings

@Composable
fun SettingsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val settings = remember { ServerSettings(context) }
    var url by remember { mutableStateOf(settings.url) }
    var token by remember { mutableStateOf(settings.token) }
    val saved = stringResource(R.string.saved)

    Column(
        Modifier.fillMaxSize().safeDrawingPadding().imePadding()
            .verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextButton(onBack) { Text(stringResource(R.string.back)) }
        Text(stringResource(R.string.settings), style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(url, { url = it }, Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.server_url)) }, singleLine = true)
        OutlinedTextField(token, { token = it }, Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.passcode)) }, singleLine = true,
            visualTransformation = PasswordVisualTransformation())
        Button({
            settings.save(url, token)
            Toast.makeText(context, saved, Toast.LENGTH_SHORT).show()
        }) { Text(stringResource(R.string.save)) }
    }
}
