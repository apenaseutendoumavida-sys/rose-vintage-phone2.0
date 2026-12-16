package com.rosevintage.phone.model

import androidx.compose.ui.graphics.Color

// Paleta Oficial
val OldRose = Color(0xFFDAB7B5)
val AgedRose = Color(0xFFC99A9B)
val DeepWine = Color(0xFF5B2B38)
val DarkBurgundy = Color(0xFF48202C)
val AntiqueCream = Color(0xFFF6E7DC)
val SoftSlateBlue = Color(0xFFA8C6C5)
val RosyBrown = Color(0xFF79545A)

enum class VintageThemeType(
    val displayName: String,
    val bodyBackground: Color,
    val screenBackground: Color,
    val primaryText: Color,
    val secondaryText: Color,
    val ornamentColor: Color,
    val keySurface: Color,
    val keyBorder: Color,
    val keyText: Color
) {
    VICTORIAN_ROSE(
        displayName = "Victorian Rose",
        bodyBackground = AgedRose,
        screenBackground = AntiqueCream,
        primaryText = DarkBurgundy,
        secondaryText = RosyBrown,
        ornamentColor = DeepWine,
        keySurface = OldRose,
        keyBorder = RosyBrown,
        keyText = DarkBurgundy
    ),
    DARK_BURGUNDY(
        displayName = "Dark Burgundy",
        bodyBackground = DarkBurgundy,
        screenBackground = DeepWine,
        primaryText = AntiqueCream,
        secondaryText = OldRose,
        ornamentColor = AgedRose,
        keySurface = DeepWine,
        keyBorder = AgedRose,
        keyText = AntiqueCream
    ),
    ANTIQUE_GARDEN(
        displayName = "Antique Garden",
        bodyBackground = AntiqueCream,
        screenBackground = Color(0xFFFCF6F2),
        primaryText = DeepWine,
        secondaryText = SoftSlateBlue,
        ornamentColor = AgedRose,
        keySurface = AntiqueCream,
        keyBorder = SoftSlateBlue,
        keyText = DeepWine
    )
}
