package com.guilhermesantos.carteirinhadigital.core.designsystem.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.guilhermesantos.carteirinhadigital.R

@Composable
fun AppLogo(
    modifier: Modifier = Modifier,
    larguraFracao: Float = 0.55f,
    escala: Float = 1f
) {
    Image(
        painter = painterResource(id = R.drawable.logo),
        contentDescription = "Logo Senai",
        contentScale = ContentScale.Fit,
        modifier = modifier
            .fillMaxWidth(larguraFracao)
            .scale(escala)
    )
}