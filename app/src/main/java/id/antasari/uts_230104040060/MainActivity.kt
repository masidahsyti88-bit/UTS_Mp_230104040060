package id.antasari.uts_230104040060

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.navigation.compose.rememberNavController
import id.antasari.uts_230104040060.navigation.NavGraph
import id.antasari.uts_230104040060.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            // ✅ State untuk Mode Gelap yang akan dikirim ke semua Screen
            var isDark by remember { mutableStateOf(false) }

            // ✅ Bungkus dengan Theme
            AppTheme(isDarkTheme = isDark) {

                val navController = rememberNavController()

                // ✅ Kirim state ke NavGraph
                NavGraph(
                    navController = navController,
                    isDark = isDark,
                    onThemeToggle = { isDark = it }
                )
            }
        }
    }
}
