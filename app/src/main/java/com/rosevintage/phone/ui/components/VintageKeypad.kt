package com.rosevintage.phone.ui.components

import android.view.HapticFeedbackConstants
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rosevintage.phone.model.VintageThemeType

@Composable
fun VintageKeypad(
    theme: VintageThemeType,
    onDigitClick: (String) -> Unit,
    onUpClick: () -> Unit,
    onDownClick: () -> Unit,
    onLeftClick: () -> Unit,
    onRightClick: () -> Unit,
    onCenterConfirmClick: () -> Unit,
    onCallClick: () -> Unit,
    onBackCancelClick: () -> Unit,
    onMenuShortcutClick: () -> Unit,
    onSettingsShortcutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SoftActionKey(
                    label = "MENU",
                    theme = theme,
                    onClick = onMenuShortcutClick
                )
                PhysicalKey(
                    theme = theme,
                    backgroundColor = Color(0xFF4B7A63),
                    borderColor = Color(0xFF2F5241),
                    modifier = Modifier.size(width = 68.dp, height = 38.dp),
                    onClick = onCallClick
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Call,
                        contentDescription = "Chamar",
                        tint = Color(0xFFF6E7DC),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            DPadCluster(
                theme = theme,
                onUp = onUpClick,
                onDown = onDownClick,
                onLeft = onLeftClick,
                onRight = onRightClick,
                onConfirm = onCenterConfirmClick
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SoftActionKey(
                    label = "AJUSTES",
                    theme = theme,
                    onClick = onSettingsShortcutClick
                )
                PhysicalKey(
                    theme = theme,
                    backgroundColor = Color(0xFF8C3642),
                    borderColor = Color(0xFF571E26),
                    modifier = Modifier.size(width = 68.dp, height = 38.dp),
                    onClick = onBackCancelClick
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Voltar ou Apagar",
                        tint = Color(0xFFF6E7DC),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        val rows = listOf(
            listOf("1" to "あ / .", "2" to "か ABC", "3" to "さ DEF"),
            listOf("4" to "た GHI", "5" to "な JKL", "6" to "は MNO"),
            listOf("7" to "ま PQRS", "8" to "や TUV", "9" to "ら WXYZ"),
            listOf("*" to "記号", "0" to "わ +", "#" to "マナー")
        )

        Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
            rows.forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    rowItems.forEach { (digit, subLabel) ->
                        PhysicalKey(
                            theme = theme,
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp),
                            onClick = { onDigitClick(digit) }
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = digit,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.Serif,
                                    color = theme.keyText
                                )
                                Text(
                                    text = subLabel,
                                    fontSize = 8.sp,
                                    color = theme.keyText.copy(alpha = 0.7f),
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DPadCluster(
    theme: VintageThemeType,
    onUp: () -> Unit,
    onDown: () -> Unit,
    onLeft: () -> Unit,
    onRight: () -> Unit,
    onConfirm: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(106.dp)
            .shadow(4.dp, CircleShape)
            .clip(CircleShape)
            .background(
                Brush.radialGradient(
                    colors = listOf(theme.keySurface, theme.keyBorder.copy(alpha = 0.5f))
                )
            )
            .border(2.dp, theme.keyBorder, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Rounded.KeyboardArrowUp,
            contentDescription = "Cima",
            tint = theme.keyText,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .clip(CircleShape)
                .clickable { onUp() }
                .padding(4.dp)
                .size(22.dp)
        )
        Icon(
            imageVector = Icons.Rounded.KeyboardArrowDown,
            contentDescription = "Baixo",
            tint = theme.keyText,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .clip(CircleShape)
                .clickable { onDown() }
                .padding(4.dp)
                .size(22.dp)
        )
        Icon(
            imageVector = Icons.Rounded.KeyboardArrowLeft,
            contentDescription = "Esquerda",
            tint = theme.keyText,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .clip(CircleShape)
                .clickable { onLeft() }
                .padding(4.dp)
                .size(22.dp)
        )
        Icon(
            imageVector = Icons.Rounded.KeyboardArrowRight,
            contentDescription = "Direita",
            tint = theme.keyText,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .clip(CircleShape)
                .clickable { onRight() }
                .padding(4.dp)
                .size(22.dp)
        )

        PhysicalKey(
            theme = theme,
            backgroundColor = theme.ornamentColor,
            borderColor = theme.keyBorder,
            shape = CircleShape,
            modifier = Modifier.size(40.dp),
            onClick = onConfirm
        ) {
            Text(
                text = "OK",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = Color(0xFFF6E7DC)
            )
        }
    }
}

@Composable
private fun SoftActionKey(
    label: String,
    theme: VintageThemeType,
    onClick: () -> Unit
) {
    PhysicalKey(
        theme = theme,
        modifier = Modifier.size(width = 68.dp, height = 30.dp),
        onClick = onClick
    ) {
        Text(
            text = label,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
            color = theme.keyText
        )
    }
}

@Composable
fun PhysicalKey(
    theme: VintageThemeType,
    modifier: Modifier = Modifier,
    backgroundColor: Color = theme.keySurface,
    borderColor: Color = theme.keyBorder,
    shape: RoundedCornerShape = RoundedCornerShape(12.dp),
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(targetValue = if (isPressed) 0.93f else 1f, label = "keyPress")

    Box(
        modifier = modifier
            .scale(scale)
            .shadow(if (isPressed) 1.dp else 4.dp, shape)
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        backgroundColor.copy(alpha = 0.95f),
                        backgroundColor
                    )
                )
            )
            .border(1.5.dp, borderColor, shape)
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) {
                view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}
