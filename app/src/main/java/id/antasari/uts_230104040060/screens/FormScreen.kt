package id.antasari.uts_230104040060.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import id.antasari.uts_230104040060.model.Profile

@Composable
fun FormScreen(onSave: (Profile) -> Unit) {

    var nama by remember { mutableStateOf("") }
    var kelas by remember { mutableStateOf("") }
    var hobi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Form Profil", color = Color.Black)

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(value = nama, onValueChange = { nama = it }, textStyle = LocalTextStyle.current.copy(color = Color.Black), label = { Text("Nama", color = Color.Black) })
        OutlinedTextField(value = kelas, onValueChange = { kelas = it }, textStyle = LocalTextStyle.current.copy(color = Color.Black), label = { Text("Kelas", color = Color.Black) })
        OutlinedTextField(value = hobi, onValueChange = { hobi = it }, textStyle = LocalTextStyle.current.copy(color = Color.Black), label = { Text("Hobi", color = Color.Black) })

        Spacer(Modifier.height(20.dp))

        Button(onClick = { onSave(Profile(nama, kelas, hobi)) }) {
            Text("Simpan & Lanjut")
        }
    }
}
