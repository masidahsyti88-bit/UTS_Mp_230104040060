package id.antasari.uts_230104040060.data

import android.content.Context
import id.antasari.uts_230104040060.model.Profile

class PreferencesRepository(context: Context) {

    private val pref = context.getSharedPreferences("data_profile", Context.MODE_PRIVATE)

    fun saveProfile(profile: Profile) {
        pref.edit()
            .putString("nama", profile.nama)
            .putString("kelas", profile.kelas)
            .putString("hobi", profile.hobi)
            .apply()
    }

    fun getProfile(): Profile {
        return Profile(
            pref.getString("nama", "") ?: "",
            pref.getString("kelas", "") ?: "",
            pref.getString("hobi", "") ?: ""
        )
    }
}
