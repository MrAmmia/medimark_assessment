package com.thebookofcode.www.medimartassessment.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val OrangeLight = Color(0xFFFBAE24)
val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val DeleteRed = Color(0xFFF0483E)

val OrangeDark = Color(0xFFE09A1F)
val BackgroundDark = Color(0xFF121212)
val SurfaceDark = Color(0xFF1C1C1E)
val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

@Immutable
data class CustomColorsPalette(
    val borderColorGrey: Color = Color.Unspecified,
    val primaryColor: Color = Color.Unspecified,
    val cartNumberColor: Color = Color.Unspecified
)

val LightCustomColorsPalette = CustomColorsPalette(
    borderColorGrey = Color(0xFFD8DADC),
    primaryColor = OrangeLight,
    cartNumberColor = Color(0xFF292D32)
)

val DarkCustomColorsPalette = CustomColorsPalette(
    borderColorGrey = Color(0xFF272523),
    primaryColor = OrangeDark,
    cartNumberColor = Color.White
)

val LocalMedimartColors = staticCompositionLocalOf { CustomColorsPalette() }
val MedimartCustomColorsPalette: CustomColorsPalette
    @Composable get() = LocalMedimartColors.current