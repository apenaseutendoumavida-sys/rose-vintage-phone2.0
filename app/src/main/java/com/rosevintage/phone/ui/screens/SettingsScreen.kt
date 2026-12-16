package com.rosevintage.phone.ui.screens

import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rosevintage.phone.model.VintageThemeType

@Composable
fun SettingsScreen(
    currentTheme: VintageThemeType,
    ornamentIntensity: Float,
    clockStyle: Int,
    wallpaperPattern: Int,
    onThemeChange: (VintageThemeType) -> Unit,
    onOrnamentIntensityChange: (Float) -> Unit,
    onClockStyleChange: (Int) -> Unit,
    onWallpaperPatternChange: (Int) -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "❦ PERSONALIZAÇÃO KEITAI",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
            color = currentTheme.primaryText
        )

        Text(
            text = "Tema Floral:",
            fontSize = 11.sp,
            fontFamily = FontFamily.Serif,
            color = currentTheme.secondaryText
        )
        VintageThemeType.entries.forEach { themeOption ->
            val selected = themeOption == currentTheme
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(
                        if (selected) currentTheme.ornamentColor.copy(alpha = 0.25f)
                        else currentTheme.keySurface.copy(alpha = 0.15f)
                    )
                    .border(
                        width = if (selected) 1.5.dp else 0.5.dp,
                        color = currentTheme.ornamentColor,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .clickable { onThemeChange(themeOption) }
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = themeOption.displayName,
                    fontSize = 11.sp,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                    fontFamily = FontFamily.Serif,
                    color = currentTheme.primaryText
                )
                if (selected) {
                    Text(text = "✿ Ativo", fontSize = 10.sp, color = currentTheme.primaryText)
                }
            }
        }

        Text(
            text = "Papel de Parede:",
            fontSize = 11.sp,
            fontFamily = FontFamily.Serif,
            color = currentTheme.secondaryText
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            val patterns = listOf("Renda", "Botânico", "Liso")
            patterns.forEachIndexed { index, label ->
                val selected = wallpaperPattern == index
                Text(
                    text = label,
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                    color = currentTheme.primaryText,
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(6.dp))
                        .background(
                            if (selected) currentTheme.ornamentColor.copy(alpha = 0.3f)
                            else currentTheme.keySurface.copy(alpha = 0.15f)
                        )
                        .border(1.dp, currentTheme.ornamentColor, RoundedCornerShape(6.dp))
                        .clickable { onWallpaperPatternChange(index) }
                        .padding(vertical = 5.dp, horizontal = 6.dp)
                )
            }
        }

        Text(
            text = "Relógio:",
            fontSize = 11.sp,
            fontFamily = FontFamily.Serif,
            color = currentTheme.secondaryText
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            listOf("Vitoriano Serif", "Digital 2000").forEachIndexed { idx, name ->
                val selected = clockStyle == idx
                Text(
                    text = name,
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Serif,
                    color = currentTheme.primaryText,
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(6.dp))
                        .background(
                            if (selected) currentTheme.ornamentColor.copy(alpha = 0.3f)
                            else currentTheme.keySurface.copy(alpha = 0.15f)
                        )
                        .border(1.dp, currentTheme.ornamentColor, RoundedCornerShape(6.dp))
                        .clickable { onClockStyleChange(idx) }
                        .padding(vertical = 5.dp, horizontal = 6.dp)
                )
            }
        }

        Text(
            text = "Intensidade dos Ornamentos (${(ornamentIntensity * 100).toInt()}%):",
            fontSize = 11.sp,
            fontFamily = FontFamily.Serif,
            color = currentTheme.secondaryText
        )
        Slider(
            value = ornamentIntensity,
            onValueChange = onOrnamentIntensityChange,
            colors = SliderDefaults.colors(
                thumbColor = currentTheme.ornamentColor,
                activeTrackColor = currentTheme.ornamentColor
            ),
            modifier = Modifier.height(24.dp)
        )

        Spacer(modifier = Modifier.height(2.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(currentTheme.ornamentColor)
                .clickable {
                    runCatching {
                        context.startActivity(Intent(Settings.ACTION_HOME_SETTINGS))
                    }
                }
                .padding(8.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Definir como Tela Inicial Padrão",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = currentTheme.screenBackground
            )
        }
    }
}
