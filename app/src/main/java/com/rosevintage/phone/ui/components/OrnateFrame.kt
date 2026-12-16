package com.rosevintage.phone.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.rosevintage.phone.model.VintageThemeType
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun OrnateScreenFrame(
    theme: VintageThemeType,
    ornamentIntensity: Float,
    wallpaperPattern: Int,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val shape = RoundedCornerShape(18.dp)

    Box(
        modifier = modifier
            .shadow(6.dp, shape)
            .clip(shape)
            .background(theme.screenBackground)
            .border(2.5.dp, theme.ornamentColor, shape)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val alpha = ornamentIntensity.coerceIn(0f, 1f)
            val ornColor = theme.ornamentColor.copy(alpha = 0.22f * alpha)
            val borderOrnColor = theme.ornamentColor.copy(alpha = 0.65f * alpha)

            when (wallpaperPattern) {
                0 -> drawVictorianLacePattern(ornColor)
                1 -> drawBotanicalDotsPattern(ornColor)
            }

            val inset = 10.dp.toPx()
            drawRect(
                color = borderOrnColor,
                topLeft = Offset(inset, inset),
                size = size.copy(width = size.width - inset * 2, height = size.height - inset * 2),
                style = Stroke(width = 1.dp.toPx())
            )

            if (alpha > 0.05f) {
                val cornerOffset = 22.dp.toPx()
                drawCornerRose(Offset(cornerOffset, cornerOffset), borderOrnColor, theme.keySurface.copy(alpha = alpha))
                drawCornerRose(Offset(size.width - cornerOffset, cornerOffset), borderOrnColor, theme.keySurface.copy(alpha = alpha))
                drawCornerRose(Offset(cornerOffset, size.height - cornerOffset), borderOrnColor, theme.keySurface.copy(alpha = alpha))
                drawCornerRose(Offset(size.width - cornerOffset, size.height - cornerOffset), borderOrnColor, theme.keySurface.copy(alpha = alpha))
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp)
        ) {
            content()
        }
    }
}

private fun DrawScope.drawVictorianLacePattern(color: Color) {
    val step = 36.dp.toPx()
    var y = step / 2
    while (y < size.height) {
        var x = step / 2
        while (x < size.width) {
            drawCircle(color = color, radius = step * 0.35f, center = Offset(x, y), style = Stroke(width = 1f))
            drawCircle(color = color, radius = 2.dp.toPx(), center = Offset(x, y))
            x += step
        }
        y += step
    }
}

private fun DrawScope.drawBotanicalDotsPattern(color: Color) {
    val step = 28.dp.toPx()
    var y = 14.dp.toPx()
    while (y < size.height) {
        var x = 14.dp.toPx()
        while (x < size.width) {
            val path = Path().apply {
                moveTo(x, y - 5.dp.toPx())
                quadraticTo(x + 5.dp.toPx(), y, x, y + 5.dp.toPx())
                quadraticTo(x - 5.dp.toPx(), y, x, y - 5.dp.toPx())
            }
            drawPath(path, color)
            x += step
        }
        y += step
    }
}

private fun DrawScope.drawCornerRose(center: Offset, strokeColor: Color, fillColor: Color) {
    val radius = 9.dp.toPx()
    for (i in 0 until 5) {
        val angle = Math.toRadians((i * 72).toDouble())
        val petalCenter = Offset(
            center.x + (cos(angle) * radius * 0.45f).toFloat(),
            center.y + (sin(angle) * radius * 0.45f).toFloat()
        )
        drawCircle(color = fillColor, radius = radius * 0.55f, center = petalCenter)
        drawCircle(color = strokeColor, radius = radius * 0.55f, center = petalCenter, style = Stroke(width = 1.2f))
    }
    drawCircle(color = strokeColor, radius = radius * 0.25f, center = center)
}
