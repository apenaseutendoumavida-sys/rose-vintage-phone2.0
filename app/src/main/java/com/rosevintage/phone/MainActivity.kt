package com.rosevintage.phone

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rosevintage.phone.data.AppRepository
import com.rosevintage.phone.data.PreferencesManager
import com.rosevintage.phone.model.AppInfo
import com.rosevintage.phone.model.VintageThemeType
import com.rosevintage.phone.ui.components.OrnateScreenFrame
import com.rosevintage.phone.ui.components.VintageKeypad
import com.rosevintage.phone.ui.screens.AppDrawerScreen
import com.rosevintage.phone.ui.screens.HomeScreen
import com.rosevintage.phone.ui.screens.SettingsScreen
import kotlinx.coroutines.launch

enum class KeitaiScreen {
    HOME, MENU, SETTINGS
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefsManager = PreferencesManager(applicationContext)
        val appRepository = AppRepository(applicationContext)

        setContent {
            RoseVintagePhoneApp(
                prefsManager = prefsManager,
                appRepository = appRepository
            )
        }
    }
}

@Composable
fun RoseVintagePhoneApp(
    prefsManager: PreferencesManager,
    appRepository: AppRepository
) {
    val scope = rememberCoroutineScope()

    val currentTheme by prefsManager.themeFlow.collectAsState(initial = VintageThemeType.VICTORIAN_ROSE)
    val ornamentIntensity by prefsManager.ornamentIntensityFlow.collectAsState(initial = 0.85f)
    val clockStyle by prefsManager.clockStyleFlow.collectAsState(initial = 0)
    val wallpaperPattern by prefsManager.wallpaperPatternFlow.collectAsState(initial = 0)
    val favoritePackages by prefsManager.favoritesFlow.collectAsState(initial = emptySet())

    var activeScreen by remember { mutableStateOf(KeitaiScreen.HOME) }
    var installedApps by remember { mutableStateOf<List<AppInfo>>(emptyList()) }
    var dialedNumber by remember { mutableStateOf("") }
    var selectedMenuIndex by remember { mutableIntStateOf(0) }
    var selectedFavoriteIndex by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        installedApps = appRepository.getInstalledApps()
    }

    val favoriteApps = remember(installedApps, favoritePackages) {
        installedApps.filter { favoritePackages.contains(it.packageName) }
    }

    BackHandler(enabled = true) {
        when {
            dialedNumber.isNotEmpty() -> dialedNumber = dialedNumber.dropLast(1)
            activeScreen != KeitaiScreen.HOME -> activeScreen = KeitaiScreen.HOME
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        currentTheme.bodyBackground,
                        currentTheme.bodyBackground.copy(alpha = 0.9f)
                    )
                )
            )
            .systemBarsPadding()
            .padding(horizontal = 10.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .padding(vertical = 4.dp)
                .size(width = 56.dp, height = 5.dp)
                .clip(RoundedCornerShape(50))
                .background(currentTheme.ornamentColor.copy(alpha = 0.5f))
        )

        OrnateScreenFrame(
            theme = currentTheme,
            ornamentIntensity = ornamentIntensity,
            wallpaperPattern = wallpaperPattern,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1.05f)
        ) {
            when (activeScreen) {
                KeitaiScreen.HOME -> HomeScreen(
                    theme = currentTheme,
                    clockStyle = clockStyle,
                    dialedNumber = dialedNumber,
                    favoriteApps = favoriteApps,
                    selectedFavoriteIndex = selectedFavoriteIndex,
                    onSelectFavoriteIndex = { selectedFavoriteIndex = it },
                    onLaunchApp = { appRepository.launchApp(it) },
                    onOpenMenu = {
                        selectedMenuIndex = 0
                        activeScreen = KeitaiScreen.MENU
                    },
                    onOpenDialer = { appRepository.openDialer(dialedNumber) }
                )

                KeitaiScreen.MENU -> AppDrawerScreen(
                    theme = currentTheme,
                    apps = installedApps,
                    favorites = favoritePackages,
                    selectedIndex = selectedMenuIndex,
                    onSelectIndex = { selectedMenuIndex = it },
                    onLaunchApp = { appRepository.launchApp(it) },
                    onToggleFavorite = { pkg ->
                        scope.launch { prefsManager.toggleFavorite(pkg) }
                    }
                )

                KeitaiScreen.SETTINGS -> SettingsScreen(
                    currentTheme = currentTheme,
                    ornamentIntensity = ornamentIntensity,
                    clockStyle = clockStyle,
                    wallpaperPattern = wallpaperPattern,
                    onThemeChange = { scope.launch { prefsManager.setTheme(it) } },
                    onOrnamentIntensityChange = { scope.launch { prefsManager.setOrnamentIntensity(it) } },
                    onClockStyleChange = { scope.launch { prefsManager.setClockStyle(it) } },
                    onWallpaperPatternChange = { scope.launch { prefsManager.setWallpaperPattern(it) } }
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
                .border(0.5.dp, currentTheme.ornamentColor.copy(alpha = 0.35f), RoundedCornerShape(8.dp))
                .padding(vertical = 2.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "❦ ROSE VINTAGE PHONE ❦",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                letterSpacing = 2.sp,
                color = currentTheme.primaryText
            )
        }

        VintageKeypad(
            theme = currentTheme,
            onDigitClick = { digit ->
                when (activeScreen) {
                    KeitaiScreen.HOME -> {
                        if (dialedNumber.length < 18) {
                            dialedNumber += digit
                        }
                    }
                    KeitaiScreen.MENU -> {
                        val num = digit.toIntOrNull()
                        if (num != null && num in 1..9) {
                            val pageStart = (selectedMenuIndex / 9) * 9
                            val targetApp = installedApps.getOrNull(pageStart + (num - 1))
                            targetApp?.let { appRepository.launchApp(it.packageName) }
                        }
                    }
                    KeitaiScreen.SETTINGS -> Unit
                }
            },
            onUpClick = {
                if (activeScreen == KeitaiScreen.MENU && installedApps.isNotEmpty()) {
                    selectedMenuIndex = (selectedMenuIndex - 3).coerceAtLeast(0)
                }
            },
            onDownClick = {
                if (activeScreen == KeitaiScreen.MENU && installedApps.isNotEmpty()) {
                    selectedMenuIndex = (selectedMenuIndex + 3).coerceAtMost(installedApps.lastIndex)
                }
            },
            onLeftClick = {
                when (activeScreen) {
                    KeitaiScreen.HOME -> {
                        if (favoriteApps.isNotEmpty()) {
                            val count = favoriteApps.take(4).size
                            selectedFavoriteIndex = (selectedFavoriteIndex - 1 + count) % count
                        }
                    }
                    KeitaiScreen.MENU -> {
                        if (installedApps.isNotEmpty()) {
                            selectedMenuIndex = (selectedMenuIndex - 1 + installedApps.size) % installedApps.size
                        }
                    }
                    KeitaiScreen.SETTINGS -> Unit
                }
            },
            onRightClick = {
                when (activeScreen) {
                    KeitaiScreen.HOME -> {
                        if (favoriteApps.isNotEmpty()) {
                            val count = favoriteApps.take(4).size
                            selectedFavoriteIndex = (selectedFavoriteIndex + 1) % count
                        }
                    }
                    KeitaiScreen.MENU -> {
                        if (installedApps.isNotEmpty()) {
                            selectedMenuIndex = (selectedMenuIndex + 1) % installedApps.size
                        }
                    }
                    KeitaiScreen.SETTINGS -> Unit
                }
            },
            onCenterConfirmClick = {
                when (activeScreen) {
                    KeitaiScreen.HOME -> {
                        if (dialedNumber.isNotEmpty()) {
                            appRepository.openDialer(dialedNumber)
                        } else if (favoriteApps.isNotEmpty()) {
                            val app = favoriteApps.getOrNull(selectedFavoriteIndex)
                            if (app != null) appRepository.launchApp(app.packageName)
                            else activeScreen = KeitaiScreen.MENU
                        } else {
                            activeScreen = KeitaiScreen.MENU
                        }
                    }
                    KeitaiScreen.MENU -> {
                        installedApps.getOrNull(selectedMenuIndex)?.let {
                            appRepository.launchApp(it.packageName)
                        }
                    }
                    KeitaiScreen.SETTINGS -> {
                        activeScreen = KeitaiScreen.HOME
                    }
                }
            },
            onCallClick = {
                appRepository.openDialer(dialedNumber)
            },
            onBackCancelClick = {
                when {
                    dialedNumber.isNotEmpty() -> dialedNumber = dialedNumber.dropLast(1)
                    activeScreen != KeitaiScreen.HOME -> activeScreen = KeitaiScreen.HOME
                }
            },
            onMenuShortcutClick = {
                activeScreen = if (activeScreen == KeitaiScreen.MENU) KeitaiScreen.HOME else KeitaiScreen.MENU
            },
            onSettingsShortcutClick = {
                activeScreen = if (activeScreen == KeitaiScreen.SETTINGS) KeitaiScreen.HOME else KeitaiScreen.SETTINGS
            },
            modifier = Modifier.weight(0.95f)
        )
    }
}
