package com.guilhermesantos.carteirinhadigital.feature.professor.turmas.domain.repository

import com.guilhermesantos.carteirinhadigital.feature.professor.turmas.domain.model.Turma

interface TurmaRepository {
    suspend fun listar(): Result<List<Turma>>
}