package com.jawad.adventureapp.ui.theme

import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val AppPrimary = Color(0xFF478C73)
val AppAccent = Color(0xFF338C99)
val AppSuccess = Color(0xFF59A673)
val AppCard = Color(0xFFF3F0F5)
val AppBackgroundTop = Color(0xFFFFFFFF)
val AppBackgroundBottom = Color(0xFFF5F4F7)

val AppColors = lightColorScheme(
    primary = AppPrimary,
    secondary = AppAccent,
    tertiary = AppSuccess,
    background = Color.White,
    surface = Color.White,
    surfaceVariant = AppCard
)