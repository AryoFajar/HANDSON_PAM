package com.itera.pam.p10.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.MockAiRepository
import kotlinx.coroutines.launch

// Hands-on 3: AI-Powered Chat UI
// UI chat sederhana: TextField input, tombol "Kirim", daftar bubble pesan
// (isUser: Boolean, text: String) yang bisa di-scroll, dan indikator loading
// saat menunggu jawaban dari AiRepository.ask() (pakai MockAiRepository()).

data class ChatMessage(val isUser: Boolean, val text: String)

@Composable
fun Handson3ScreenSolusi() {
    var messages by remember { mutableStateOf(listOf<ChatMessage>()) }
    var input by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val repository = remember { MockAiRepository() }

    Column(Modifier.fillMaxWidth().padding(16.dp)) {
        // Tinggi tetap (bukan weight(1f)) karena App() membungkus layar dengan
        // verticalScroll — LazyColumn di dalam scroll tanpa batas tinggi akan crash.
        LazyColumn(Modifier.fillMaxWidth().height(400.dp)) {
            items(messages) { m ->
                Text(
                    m.text, Modifier.fillMaxWidth(),
                    textAlign = if (m.isUser) TextAlign.End else TextAlign.Start
                )
            }
        }
        if (isLoading) CircularProgressIndicator()
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(input, { input = it }, Modifier.weight(1f))
            Button(enabled = !isLoading, onClick = {
                val pertanyaan = input
                messages = messages + ChatMessage(isUser = true, text = pertanyaan)
                input = ""
                isLoading = true
                scope.launch {
                    val hasil = repository.ask(pertanyaan).getOrElse { "Gagal: ${it.message}" }
                    messages = messages + ChatMessage(isUser = false, text = hasil)
                    isLoading = false
                }
            }) { Text("Kirim") }
        }
    }
}
