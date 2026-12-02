package com.itera.pam.p11.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Layar instruksional untuk solusi — solusi sebenarnya berupa file test di
// composeApp/src/commonTest/kotlin/.../p11/solusi/.

@Composable
fun Handson1ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi Hands-on 1: Unit Test Dasar — Counter")
        Text("Lihat: composeApp/src/commonTest/kotlin/.../p11/solusi/CounterTest.kt")
        Text("Berisi 3 test (increment, decrement batas bawah, reset) dengan pola Arrange-Act-Assert.")
    }
}

@Composable
fun Handson2ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi Hands-on 2: Test Double — Fake ClockProvider")
        Text("Lihat: composeApp/src/commonTest/kotlin/.../p11/solusi/SessionLoggerTest.kt")
        Text("FakeClockProvider mendelegasikan TimeSource ke TestTimeSource, waktu dimajukan 5 detik lalu endSession() dicek bernilai 5.seconds.")
    }
}

@Composable
fun Handson3ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi Hands-on 3: Koin DI Module")
        Text("Lihat: composeApp/src/commonTest/kotlin/.../p11/solusi/KoinModuleTest.kt")
        Text("Counter dan SessionLogger di-inject lewat `by inject()`, startKoin { modules(appModule) } di setup(), lalu dicek tidak null.")
    }
}
