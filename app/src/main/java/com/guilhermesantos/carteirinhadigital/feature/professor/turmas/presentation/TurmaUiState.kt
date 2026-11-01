package com.guilhermesantos.carteirinhadigital.feature.professor.turmas.presentation

import com.guilhermesantos.carteirinhadigital.feature.professor.turmas.domain.model.Turma

data class TurmaUiState(
    val isLoading: Boolean = false,
    val turmas: List<Turma> = emptyList(),
    val errorMessage: String? = null
)