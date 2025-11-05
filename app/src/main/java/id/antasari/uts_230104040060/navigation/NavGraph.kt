package id.antasari.uts_230104040060.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import id.antasari.uts_230104040060.screens.FormScreen
import id.antasari.uts_230104040060.screens.SavedScreen
import id.antasari.uts_230104040060.screens.SummaryScreen
import id.antasari.uts_230104040060.data.PreferencesRepository

@Composable
fun NavGraph(
    navController: NavHostController,
    isDark: Boolean,
    onThemeToggle: (Boolean) -> Unit
) {
    val repo = PreferencesRepository(navController.context)

    NavHost(navController = navController, startDestination = Destinations.Form.route) {

        composable(Destinations.Form.route) {
            FormScreen { profile ->
                repo.saveProfile(profile)
                navController.navigate(Destinations.Saved.route)
            }
        }

        composable(Destinations.Saved.route) {
            val profile = repo.getProfile()
            SavedScreen(
                profile = profile,
                isDark = isDark,
                onThemeToggle = onThemeToggle,
                onNext = { navController.navigate(Destinations.Summary.route) }
            )
        }

        composable(Destinations.Summary.route) {
            val profile = repo.getProfile()
            SummaryScreen(
                profile = profile,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
