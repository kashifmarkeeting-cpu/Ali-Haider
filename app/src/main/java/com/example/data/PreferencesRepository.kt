package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.SoundPreferences
import com.example.model.ThemeId
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.soloDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "solo_preferences"
)

data class StoredSoloSettings(
    val themeId: ThemeId = ThemeId.ROYAL_PURPLE,
    val autoRotate: Boolean = false,
    val rotationIntervalSec: Int = 40,
    val soundPrefs: SoundPreferences = SoundPreferences()
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val THEME_ID = stringPreferencesKey("solo_theme_id")
        val AUTO_ROTATE = booleanPreferencesKey("solo_theme_auto_rotate")
        val ROTATION_INTERVAL = intPreferencesKey("solo_theme_interval_sec")
        val AMBIENT_ENABLED = booleanPreferencesKey("solo_ambient_enabled")
        val SFX_ENABLED = booleanPreferencesKey("solo_sfx_enabled")
        val AMBIENT_VOLUME = floatPreferencesKey("solo_ambient_volume")
        val SFX_VOLUME = floatPreferencesKey("solo_sfx_volume")
    }

    val settingsFlow: Flow<StoredSoloSettings> = context.soloDataStore.data.map { prefs ->
        StoredSoloSettings(
            themeId = ThemeId.fromKey(prefs[Keys.THEME_ID]),
            autoRotate = prefs[Keys.AUTO_ROTATE] ?: false,
            rotationIntervalSec = (prefs[Keys.ROTATION_INTERVAL] ?: 40).coerceIn(30, 60),
            soundPrefs = SoundPreferences(
                masterEnabled = false, // Always start muted until user explicitly enables sound
                ambientEnabled = prefs[Keys.AMBIENT_ENABLED] ?: true,
                sfxEnabled = prefs[Keys.SFX_ENABLED] ?: true,
                ambientVolume = (prefs[Keys.AMBIENT_VOLUME] ?: 0.40f).coerceIn(0f, 1f),
                sfxVolume = (prefs[Keys.SFX_VOLUME] ?: 0.45f).coerceIn(0f, 1f)
            )
        )
    }

    suspend fun saveThemeId(id: ThemeId) {
        context.soloDataStore.edit { it[Keys.THEME_ID] = id.storageKey }
    }

    suspend fun saveAutoRotate(enabled: Boolean) {
        context.soloDataStore.edit { it[Keys.AUTO_ROTATE] = enabled }
    }

    suspend fun saveRotationInterval(seconds: Int) {
        context.soloDataStore.edit { it[Keys.ROTATION_INTERVAL] = seconds.coerceIn(30, 60) }
    }

    suspend fun saveSoundPreferences(prefs: SoundPreferences) {
        context.soloDataStore.edit {
            it[Keys.AMBIENT_ENABLED] = prefs.ambientEnabled
            it[Keys.SFX_ENABLED] = prefs.sfxEnabled
            it[Keys.AMBIENT_VOLUME] = prefs.ambientVolume.coerceIn(0f, 1f)
            it[Keys.SFX_VOLUME] = prefs.sfxVolume.coerceIn(0f, 1f)
        }
    }
}
