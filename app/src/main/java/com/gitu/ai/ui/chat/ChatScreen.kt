package com.gitu.ai.ui.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.gitu.ai.R
import com.gitu.ai.ui.theme.ElectricBlue
import com.gitu.ai.ui.theme.Glass

@Composable
fun ChatScreen(vm: ChatViewModel, onBack: () -> Unit, onSettings: () -> Unit) {
    var input by rememberSaveable { mutableStateOf("") }
    val list = rememberLazyListState()
    LaunchedEffect(vm.messages.size) {
        if (vm.messages.isNotEmpty()) list.animateScrollToItem(vm.messages.lastIndex)
    }
    Column(Modifier.fillMaxSize().safeDrawingPadding().imePadding().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
            TextButton(onBack) { Text(stringResource(R.string.back)) }
            TextButton(onSettings) { Text(stringResource(R.string.settings)) }
        }
        LazyColumn(
            Modifier.weight(1f).fillMaxWidth(),
            state = list,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(vm.messages) { message ->
                val mine = message.role == "user"
                Box(Modifier.fillMaxWidth(), if (mine) Alignment.CenterEnd else Alignment.CenterStart) {
                    Surface(
                        color = if (mine) ElectricBlue else Glass,
                        contentColor = Color.White,
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        SelectionContainer { Text(message.text, Modifier.padding(12.dp)) }
                    }
                }
            }
        }
        if (vm.loading) CircularProgressIndicator(Modifier.padding(8.dp))
        vm.error?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
            TextButton(vm::retry) { Text(stringResource(R.string.retry)) }
        }
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            placeholder = { Text(stringResource(R.string.hint)) },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 4
        )
        Button(
            { vm.send(input); input = "" },
            enabled = input.isNotBlank() && !vm.loading,
            modifier = Modifier.align(Alignment.End)
        ) { Text(stringResource(R.string.send)) }
    }
}
