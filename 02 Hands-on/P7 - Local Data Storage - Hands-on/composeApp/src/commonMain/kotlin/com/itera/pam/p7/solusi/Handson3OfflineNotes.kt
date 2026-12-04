package com.itera.pam.p7.solusi

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase

// Hands-on 3: Offline-First — Tampilkan & Hapus Catatan
@Composable
fun Handson3ScreenSolusi(database: AppDatabase) {
    val repository = remember { CatatanRepository(database) }
    val catatanList by repository.getAll().collectAsState(initial = emptyList())
    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(value = judul, onValueChange = { judul = it }, label = { Text("Judul") })
        OutlinedTextField(value = isi, onValueChange = { isi = it }, label = { Text("Isi") })
        Button(onClick = {
            if (judul.isNotBlank() && isi.isNotBlank()) {
                repository.tambah(judul, isi)
                judul = ""
                isi = ""
            }
        }) { Text("Tambah") }

        LazyColumn {
            items(catatanList) { catatan ->
                Column(modifier = Modifier.padding(vertical = 8.dp)) {
                    Text(catatan.judul)
                    Text(catatan.isi)
                    Button(onClick = { repository.hapus(catatan.id) }) { Text("Hapus") }
                }
            }
        }
    }
}