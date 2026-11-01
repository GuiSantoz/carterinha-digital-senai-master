package com.guilhermesantos.carteirinhadigital.core.designsystem.theme

import androidx.compose.runtime.compositionLocalOf

val LocalDarkTheme = compositionLocalOf { false }

val LocalOnDarkThemeChange = compositionLocalOf<(Boolean) -> Unit> { {} }