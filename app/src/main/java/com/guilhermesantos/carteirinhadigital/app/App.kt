package com.guilhermesantos.carteirinhadigital.app

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.compose.rememberNavController
import com.guilhermesantos.carteirinhadigital.app.di.AppContainer
import com.guilhermesantos.carteirinhadigital.app.navigation.AppNavHost
import com.guilhermesantos.carteirinhadigital.core.designsystem.theme.AppTheme
import com.guilhermesantos.carteirinhadigital.core.designsystem.theme.LocalDarkTheme
import com.guilhermesantos.carteirinhadigital.core.designsystem.theme.LocalOnDarkThemeChange

@Composable
fun App(container: AppContainer) {

    val systemDarkTheme = isSystemInDarkTheme()
    var darkTheme by rememberSaveable { mutableStateOf(systemDarkTheme) }

    val onDarkThemeChange = remember<(Boolean) -> Unit> {
        { novoValor -> darkTheme = novoValor }
    }

    AppTheme(
        darkTheme = darkTheme
    ) {
        val navController = rememberNavController()

        CompositionLocalProvider(
            LocalDarkTheme provides darkTheme,
            LocalOnDarkThemeChange provides onDarkThemeChange
        ) {
            AppNavHost(
                navController = navController,
                container = container
            )
        }
    }
}