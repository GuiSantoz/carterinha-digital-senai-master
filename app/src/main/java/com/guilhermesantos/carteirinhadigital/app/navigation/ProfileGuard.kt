package com.guilhermesantos.carteirinhadigital.app.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.guilhermesantos.carteirinhadigital.feature.login.domain.model.PerfilAcesso
import com.guilhermesantos.carteirinhadigital.feature.login.domain.model.UsuarioLogado
import kotlinx.coroutines.flow.StateFlow

@Composable
internal fun ProfileGuard(
    usuarioFlow: StateFlow<UsuarioLogado?>,
    perfilEsperado: PerfilAcesso,
    onSessaoAusente: () -> Unit,
    onPerfilInvalido: (PerfilAcesso) -> Unit,
    content: @Composable (UsuarioLogado) -> Unit
) {
    val usuario by usuarioFlow.collectAsStateWithLifecycle()
    val usuarioAtual = usuario

    when {
        usuarioAtual == null -> {
            LaunchedEffect(Unit) {
                onSessaoAusente()
            }
            GuardLoading()
        }

        usuarioAtual.perfil != perfilEsperado -> {
            LaunchedEffect(usuarioAtual.perfil) {
                onPerfilInvalido(usuarioAtual.perfil)
            }
            GuardLoading()
        }

        else -> content(usuarioAtual)
    }
}

@Composable
private fun GuardLoading() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}