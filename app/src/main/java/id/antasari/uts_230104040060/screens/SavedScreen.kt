package id.antasari.uts_230104040060.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import id.antasari.uts_230104040060.model.Profile

@Composable
fun SavedScreen(
    profile: Profile,
    isDark: Boolean,
    onThemeToggle: (Boolean) -> Unit,
    onNext: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Data Tersimpan!", color = Color.Black)
        Spacer(Modifier.height(12.dp))

        Text("Nama: ${profile.nama}", color = Color.Black)
        Text("Kelas: ${profile.kelas}", color = Color.Black)
        Text("Hobi: ${profile.hobi}", color = Color.Black)

        Spacer(Modifier.height(24.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(
                checked = isDark,
                onCheckedChange = { onThemeToggle(it) }
            )
            Spacer(Modifier.width(10.dp))
            Text(
                text = if (isDark) "Mode Gelap Aktif" else "Mode Gelap Mati",
                color = Color.Black
            )
        }

        Spacer(Modifier.height(30.dp))

        Button(onClick = onNext, modifier = Modifier.width(140.dp)) {
            Text("Lanjut")
        }
    }
}
