package com.gitu.ai.ui.home

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.speech.RecognizerIntent
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gitu.ai.R
import com.gitu.ai.ui.components.AiOrb
import com.gitu.ai.ui.components.GlassCard

@Composable
fun HomeScreen(
    onMessage: (String) -> Unit,
    onOpen: (String) -> Unit,
    vm: HomeViewModel = viewModel()
) {
    val context = LocalContext.current
    val noApp = stringResource(R.string.no_app)

    fun noAppToast() = Toast.makeText(context, noApp, Toast.LENGTH_SHORT).show()

    fun open(intent: Intent) {
        try { context.startActivity(intent) } catch (e: ActivityNotFoundException) { noAppToast() }
    }

    val speech = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                ?.firstOrNull()?.let(vm::onInputChange)
        }
    }

    Column(
        Modifier.fillMaxSize().safeDrawingPadding().imePadding()
            .verticalScroll(rememberScrollState()).padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
            Text(stringResource(R.string.app_name), style = MaterialTheme.typography.titleLarge)
            TextButton({ onOpen("settings") }) { Text(stringResource(R.string.settings)) }
        }
        AiOrb()
        Text(stringResource(R.string.greeting), style = MaterialTheme.typography.headlineSmall)
        Button({
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
                .putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                .putExtra(RecognizerIntent.EXTRA_LANGUAGE, "or-IN")
            try { speech.launch(intent) } catch (e: ActivityNotFoundException) { noAppToast() }
        }) { Text(stringResource(R.string.voice)) }

        OutlinedTextField(
            value = vm.input,
            onValueChange = vm::onInputChange,
            placeholder = { Text(stringResource(R.string.hint)) },
            modifier = Modifier.fillMaxWidth()
        )
        Button({ vm.takeMessage()?.let(onMessage) }, enabled = vm.input.isNotBlank()) {
            Text(stringResource(R.string.send))
        }

        Text(stringResource(R.string.quick), style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            GlassCard(stringResource(R.string.dial), { open(Intent(Intent.ACTION_DIAL)) }, Modifier.weight(1f))
            GlassCard(stringResource(R.string.web), {
                open(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com")))
            }, Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            GlassCard(stringResource(R.string.document), { onOpen("document") }, Modifier.weight(1f))
            GlassCard(stringResource(R.string.memory), { onOpen("memory") }, Modifier.weight(1f))
        }
        Spacer(Modifier.height(8.dp))
        Text(stringResource(R.string.history), style = MaterialTheme.typography.titleMedium)
        Text(stringResource(R.string.no_history))
    }
}
