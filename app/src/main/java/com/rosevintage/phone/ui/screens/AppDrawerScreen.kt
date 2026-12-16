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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.accompanist.drawablepainter.rememberDrawablePainter
import com.rosevintage.phone.model.AppInfo
import com.rosevintage.phone.model.VintageThemeType

@Composable
fun AppDrawerScreen(
    theme: VintageThemeType,
    apps: List<AppInfo>,
    favorites: Set<String>,
    selectedIndex: Int,
    onSelectIndex: (Int) -> Unit,
    onLaunchApp: (String) -> Unit,
    onToggleFavorite: (String) -> Unit
) {
    val pageSize = 9
    val totalPages = if (apps.isEmpty()) 1 else (apps.size + pageSize - 1) / pageSize
    val currentPage = (selectedIndex / pageSize).coerceIn(0, totalPages - 1)
    val startIndex = currentPage * pageSize
    val pageApps = apps.drop(startIndex).take(pageSize)

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "✿ MENU DE APLICATIVOS",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = theme.primaryText
            )
            Text(
                text = "Pág. ${currentPage + 1}/$totalPages",
                fontSize = 10.sp,
                fontFamily = FontFamily.Monospace,
                color = theme.secondaryText
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 6.dp),
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            for (row in 0 until 3) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    for (col in 0 until 3) {
                        val slotInPage = row * 3 + col
                        val globalIndex = startIndex + slotInPage
                        val app = pageApps.getOrNull(slotInPage)

                        if (app != null) {
                            val isSelected = globalIndex == selectedIndex
                            val isFav = favorites.contains(app.packageName)

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        if (isSelected) theme.ornamentColor.copy(alpha = 0.28f)
                                        else theme.keySurface.copy(alpha = 0.15f)
                                    )
                                    .border(
                                        width = if (isSelected) 1.5.dp else 0.5.dp,
                                        color = if (isSelected) theme.ornamentColor else theme.ornamentColor.copy(alpha = 0.3f),
                                        shape = RoundedCornerShape(10.dp)
                                    )
                                    .clickable {
                                        onSelectIndex(globalIndex)
                                        onLaunchApp(app.packageName)
                                    }
                                    .padding(4.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${slotInPage + 1}",
                                    fontSize = 8.sp,
                                    fontFamily = FontFamily.Monospace,
                                    color = theme.secondaryText,
                                    modifier = Modifier.align(Alignment.TopStart)
                                )

                                Icon(
                                    imageVector = if (isFav) Icons.Rounded.Star else Icons.Rounded.StarBorder,
                                    contentDescription = "Favorito",
                                    tint = if (isFav) theme.ornamentColor else theme.secondaryText.copy(alpha = 0.5f),
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .size(14.dp)
                                        .clickable { onToggleFavorite(app.packageName) }
                                )

                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.padding(top = 6.dp)
                                ) {
                                    Image(
                                        painter = rememberDrawablePainter(drawable = app.icon),
                                        contentDescription = app.label,
                                        modifier = Modifier.size(34.dp)
                                    )
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        text = app.label,
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily.Serif,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        color = theme.primaryText,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        } else {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        Text(
            text = "Setas: Navegar • 1-9: Atalho • OK: Abrir • ★: Favoritar",
            fontSize = 9.sp,
            fontFamily = FontFamily.Serif,
            color = theme.secondaryText,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
