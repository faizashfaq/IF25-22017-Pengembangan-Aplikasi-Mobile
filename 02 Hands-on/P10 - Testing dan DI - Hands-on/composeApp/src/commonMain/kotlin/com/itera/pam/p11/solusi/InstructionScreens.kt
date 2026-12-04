package com.itera.pam.p11.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Hands-on Pertemuan 11 — versi solusi (layar instruksional).
// Jawaban latihan sungguhannya ada di commonTest/.../p11/solusi/.

@Composable
fun Handson1ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Unit Test Dasar — Counter (Solusi)")
        Text("File solusi: composeApp/src/commonTest/kotlin/.../p11/solusi/CounterTest.kt")
        Text("increment() 2x → nilai 2; decrement() saat 0 → tetap 0; reset() → 0.")
    }
}

@Composable
fun Handson2ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Test Double — Fake ClockProvider (Solusi)")
        Text("File solusi: composeApp/src/commonTest/kotlin/.../p11/solusi/SessionLoggerTest.kt")
        Text("FakeClockProvider mendelegasikan TimeSource ke TestTimeSource; waktu dimajukan 5 detik.")
    }
}

@Composable
fun Handson3ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 3: Koin DI Module (Solusi)")
        Text("File solusi: composeApp/src/commonTest/kotlin/.../p11/solusi/KoinModuleTest.kt")
        Text("counter & sessionLogger di-inject; appModule didaftarkan di startKoin; stopKoin di tearDown.")
    }
}