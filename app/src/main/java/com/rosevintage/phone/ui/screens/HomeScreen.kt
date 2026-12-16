package com.rosevintage.phone.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.accompanist.drawablepainter.rememberDrawablePainter
import com.rosevintage.phone.model.AppInfo
import com.rosevintage.phone.model.VintageThemeType
import com.rosevintage.phone.ui.components.StatusHeader
import kotlinx.coroutines.delay
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun HomeScreen(
    theme: VintageThemeType,
    clockStyle: Int,
    dialedNumber: String,
    favoriteApps: List<AppInfo>,
    selectedFavoriteIndex: Int,
    onSelectFavoriteIndex: (Int) -> Unit,
    onLaunchApp: (String) -> Unit,
    onOpenMenu: () -> Unit,
    onOpenDialer: () -> Unit
) {
    var currentDateTime by remember { mutableStateOf(LocalDateTime.now()) }

    LaunchedEffect(Unit) {
        while (true) {
            currentDateTime = LocalDateTime.now()
            delay(1000L)
        }
    }

    val ptBr = Locale("pt", "BR")
    val timeFormatter = remember { DateTimeFormatter.ofPattern("HH:mm") }
    val secondsFormatter = remember { DateTimeFormatter.ofPattern("ss") }
    val dateFormatter = remember { DateTimeFormatter.ofPattern("dd 'de' MMMM 'de' yyyy", ptBr) }
    val dayOfWeekFormatter = remember { DateTimeFormatter.ofPattern("EEEE", ptBr) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        StatusHeader(theme = theme)

        if (dialedNumber.isNotEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(theme.keySurface.copy(alpha = 0.35f))
                    .border(1.dp, theme.ornamentColor, RoundedCornerShape(12.dp))
                    .padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "DISCAGEM",
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Serif,
                    color = theme.secondaryText,
                    letterSpacing = 2.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = dialedNumber,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace,
                    color = theme.primaryText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Pressione Verde ou OK para discar",
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Serif,
                    color = theme.secondaryText
                )
            }
        } else {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "❦  ✿  ❦",
                    fontSize = 12.sp,
                    color = theme.ornamentColor
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = currentDateTime.format(timeFormatter),
                        fontSize = 54.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = if (clockStyle == 0) FontFamily.Serif else FontFamily.Monospace,
                        color = theme.primaryText,
                        lineHeight = 56.sp
                    )
                    Text(
                        text = ":${currentDateTime.format(secondsFormatter)}",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        fontFamily = FontFamily.Monospace,
                        color = theme.secondaryText,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth(0.65f)
                        .padding(vertical = 6.dp),
                    thickness = 1.dp,
                    color = theme.ornamentColor.copy(alpha = 0.5f)
                )

                Text(
                    text = currentDateTime.format(dayOfWeekFormatter).replaceFirstChar { it.uppercase() },
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Serif,
                    color = theme.primaryText
                )
                Text(
                    text = currentDateTime.format(dateFormatter),
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Serif,
                    color = theme.secondaryText
                )
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (favoriteApps.isNotEmpty()) {
                Text(
                    text = "— FAVORITOS —",
                    fontSize = 9.sp,
                    fontFamily = FontFamily.Serif,
                    color = theme.secondaryText,
                    letterSpacing = 1.5.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    favoriteApps.take(4).forEachIndexed { index, app ->
                        val isSelected = index == selectedFavoriteIndex
                        Column(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (isSelected) theme.ornamentColor.copy(alpha = 0.25f)
                                    else theme.screenBackground.copy(alpha = 0f)
                                )
                                .border(
                                    width = if (isSelected) 1.dp else 0.dp,
                                    color = if (isSelected) theme.ornamentColor else theme.screenBackground.copy(alpha = 0f),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .clickable {
                                    onSelectFavoriteIndex(index)
                                    onLaunchApp(app.packageName)
                                }
                                .padding(horizontal = 6.dp, vertical = 4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painter = rememberDrawablePainter(drawable = app.icon),
                                contentDescription = app.label,
                                modifier = Modifier.size(30.dp)
                            )
                            Text(
                                text = app.label,
                                fontSize = 9.sp,
                                fontFamily = FontFamily.Serif,
                                color = theme.primaryText,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.size(width = 48.dp, height = 14.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(theme.ornamentColor.copy(alpha = 0.15f))
                    .padding(horizontal = 10.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "☎ Discar",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    color = theme.primaryText,
                    modifier = Modifier.clickable { onOpenDialer() }
                )
                Text(
                    text = "[ MENU ]",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    color = theme.primaryText,
                    modifier = Modifier.clickable { onOpenMenu() }
                )
                Text(
                    text = "✿ Apps",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    color = theme.primaryText,
                    modifier = Modifier.clickable { onOpenMenu() }
                )
            }
        }
    }
}
