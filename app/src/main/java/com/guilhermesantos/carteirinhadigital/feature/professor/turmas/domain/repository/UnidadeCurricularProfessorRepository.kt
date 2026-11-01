package com.guilhermesantos.carteirinhadigital.feature.professor.unidadescurriculares.domain.repository

import com.guilhermesantos.carteirinhadigital.feature.professor.unidadescurriculares.domain.model.UnidadeCurricularProfessor

interface UnidadeCurricularProfessorRepository {
    suspend fun listar(): Result<List<UnidadeCurricularProfessor>>
}