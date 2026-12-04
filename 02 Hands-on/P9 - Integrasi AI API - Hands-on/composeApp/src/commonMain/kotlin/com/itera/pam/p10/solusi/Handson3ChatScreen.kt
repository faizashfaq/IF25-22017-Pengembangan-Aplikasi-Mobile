package com.itera.pam.p10.solusi

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Hands-on 3: AI-Powered Chat UI
data class ChatMessage(val isUser: Boolean, val text: String)

@Composable
fun Handson3ScreenSolusi() {
    var messages by remember { mutableStateOf(listOf<ChatMessage>()) }
    var input by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val repository = remember { MockAiRepository() }

    Column(modifier = Modifier.padding(16.dp)) {
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(messages) { message ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start
                ) {
                    Card {
                        Text(message.text, modifier = Modifier.padding(8.dp))
                    }
                }
            }
        }
        if (isLoading) {
            CircularProgressIndicator()
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Pesan") },
                modifier = Modifier.weight(1f)
            )
            Button(onClick = {
                val pertanyaan = input
                if (pertanyaan.isBlank()) return@Button
                messages = messages + ChatMessage(isUser = true, text = pertanyaan)
                input = ""
                isLoading = true
                scope.launch {
                    val hasil = repository.ask(pertanyaan).getOrElse { "Error: ${it.message}" }
                    messages = messages + ChatMessage(isUser = false, text = hasil)
                    isLoading = false
                }
            }) { Text("Kirim") }
        }
    }
}