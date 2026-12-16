package com.rosevintage.phone.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.rosevintage.phone.model.VintageThemeType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "rose_vintage_prefs")

class PreferencesManager(private val context: Context) {

    companion object {
        val THEME_KEY = stringPreferencesKey("theme_type")
        val ORNAMENT_INTENSITY_KEY = floatPreferencesKey("ornament_intensity")
        val CLOCK_STYLE_KEY = intPreferencesKey("clock_style") // 0 = Clássico Serif, 1 = Digital Keitai
        val WALLPAPER_PATTERN_KEY = intPreferencesKey("wallpaper_pattern") // 0 = Renda, 1 = Botânico, 2 = Liso
        val FAVORITES_KEY = stringSetPreferencesKey("favorite_packages")
    }

    val themeFlow: Flow<VintageThemeType> = context.dataStore.data.map { prefs ->
        val name = prefs[THEME_KEY] ?: VintageThemeType.VICTORIAN_ROSE.name
        runCatching { VintageThemeType.valueOf(name) }.getOrDefault(VintageThemeType.VICTORIAN_ROSE)
    }

    val ornamentIntensityFlow: Flow<Float> = context.dataStore.data.map { prefs ->
        prefs[ORNAMENT_INTENSITY_KEY] ?: 0.85f
    }

    val clockStyleFlow: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[CLOCK_STYLE_KEY] ?: 0
    }

    val wallpaperPatternFlow: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[WALLPAPER_PATTERN_KEY] ?: 0
    }

    val favoritesFlow: Flow<Set<String>> = context.dataStore.data.map { prefs ->
        prefs[FAVORITES_KEY] ?: emptySet()
    }

    suspend fun setTheme(theme: VintageThemeType) {
        context.dataStore.edit { it[THEME_KEY] = theme.name }
    }

    suspend fun setOrnamentIntensity(value: Float) {
        context.dataStore.edit { it[ORNAMENT_INTENSITY_KEY] = value }
    }

    suspend fun setClockStyle(style: Int) {
        context.dataStore.edit { it[CLOCK_STYLE_KEY] = style }
    }

    suspend fun setWallpaperPattern(pattern: Int) {
        context.dataStore.edit { it[WALLPAPER_PATTERN_KEY] = pattern }
    }

    suspend fun toggleFavorite(packageName: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[FAVORITES_KEY] ?: emptySet()
            prefs[FAVORITES_KEY] = if (current.contains(packageName)) {
                current - packageName
            } else {
                current + packageName
            }
        }
    }
}
