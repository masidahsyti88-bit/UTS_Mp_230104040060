package id.antasari.uts_230104040060.navigation

sealed class Destinations(val route: String) {
    object Form : Destinations("form")
    object Saved : Destinations("saved")
    object Summary : Destinations("summary")
}
