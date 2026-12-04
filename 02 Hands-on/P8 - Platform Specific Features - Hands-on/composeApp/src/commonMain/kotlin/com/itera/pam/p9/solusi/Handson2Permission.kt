package com.itera.pam.p9.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Hands-on 2: Permission Check (Platform-Aware)
@Composable
fun Handson2ScreenSolusi() {
    val granted = hasCameraPermission()
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Permission Check")
        Text(if (granted) "Status izin kamera: DIBERIKAN" else "Status izin kamera: DITOLAK")
        Button(onClick = { /* simulasi tombol minta izin, di luar cakupan hands-on ini */ }) { Text("Simulasikan Minta Izin") }
    }
}