package id.antasari.uts_230104040060.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import id.antasari.uts_230104040060.model.Profile

@Composable
fun SummaryScreen(profile: Profile, onBack: () -> Unit) {

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Ringkasan Profil", color = Color.Black)
        Spacer(Modifier.height(20.dp))
        Text("Nama: ${profile.nama}", color = Color.Black)
        Text("Kelas: ${profile.kelas}", color = Color.Black)
        Text("Hobi: ${profile.hobi}", color = Color.Black)

        Spacer(Modifier.height(32.dp))

        Button(onClick = onBack) { Text("Kembali") }
    }
}
