package com.guilhermesantos.carteirinhadigital.app.di

import com.guilhermesantos.carteirinhadigital.core.auth.SessionTokenStore
import com.guilhermesantos.carteirinhadigital.core.network.NetworkClient
import com.guilhermesantos.carteirinhadigital.feature.aluno.unidadescurriculares.data.remote.service.UnidadeCurricularApi
import com.guilhermesantos.carteirinhadigital.feature.aluno.unidadescurriculares.data.repository.ApiUnidadeCurricularRepositoryImpl
import com.guilhermesantos.carteirinhadigital.feature.aluno.unidadescurriculares.domain.repository.UnidadeCurricularRepository
import com.guilhermesantos.carteirinhadigital.feature.login.data.remote.service.AuthApi
import com.guilhermesantos.carteirinhadigital.feature.login.data.repository.ApiLoginRepositoryImpl
import com.guilhermesantos.carteirinhadigital.feature.login.data.repository.FakeAuthRepository
import com.guilhermesantos.carteirinhadigital.feature.login.domain.repository.LoginRepository
import com.guilhermesantos.carteirinhadigital.feature.professor.turmas.data.remote.service.TurmaApi
import com.guilhermesantos.carteirinhadigital.feature.professor.turmas.data.repository.ApiTurmaRepositoryImpl
import com.guilhermesantos.carteirinhadigital.feature.professor.turmas.data.repository.ApiUnidadeCurricularProfessorRepositoryImpl
import com.guilhermesantos.carteirinhadigital.feature.professor.turmas.domain.repository.TurmaRepository
import com.guilhermesantos.carteirinhadigital.feature.professor.unidadescurriculares.data.remote.service.UnidadeCurricularProfessorApi
import com.guilhermesantos.carteirinhadigital.feature.professor.unidadescurriculares.domain.repository.UnidadeCurricularProfessorRepository

class DefaultAppContainer : AppContainer {
    override val sessionTokenStore: SessionTokenStore = SessionTokenStore()
    private val networkClient = NetworkClient(
        baseUrl = BASE_URL,
        sessionTokenStore = sessionTokenStore
    )

    private val authApi: AuthApi by lazy {
        networkClient.createPublic(AuthApi::class.java)
    }

    private val unidadeCurricularApi: UnidadeCurricularApi by lazy {
        networkClient.createAuthenticated(UnidadeCurricularApi::class.java)
    }

    private val turmaApi: TurmaApi by lazy {
        networkClient.createAuthenticated(TurmaApi::class.java)
    }

    private val unidadeCurricularProfessorApi: UnidadeCurricularProfessorApi by lazy {
        networkClient.createAuthenticated(UnidadeCurricularProfessorApi::class.java)
    }

    override val loginRepository: LoginRepository by lazy {
        if (USE_FAKE_LOGIN_REPOSITORY) {
            FakeAuthRepository()
        } else {
            ApiLoginRepositoryImpl(api = authApi)
        }
    }

    override val unidadeCurricularRepository: UnidadeCurricularRepository by lazy {
        ApiUnidadeCurricularRepositoryImpl(api = unidadeCurricularApi)
    }

    override val turmaRepository: TurmaRepository by lazy {
        ApiTurmaRepositoryImpl(api = turmaApi)
    }

    override val unidadeCurricularProfessorRepository: UnidadeCurricularProfessorRepository by lazy {
        ApiUnidadeCurricularProfessorRepositoryImpl(api = unidadeCurricularProfessorApi)
    }

    companion object {
        private const val BASE_URL = "http://10.0.2.2:8080/"
        private const val USE_FAKE_LOGIN_REPOSITORY = false
    }
}