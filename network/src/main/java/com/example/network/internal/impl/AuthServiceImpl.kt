package com.example.network.internal.impl

import com.example.network.internal.api.MatuleApi
import com.example.network.internal.http.safeApiCall
import com.example.network.model.AuthRequest
import com.example.network.model.AuthResponse
import com.example.network.model.User
import com.example.network.model.UserCreate
import com.example.network.result.NetworkResult
import com.example.network.result.onSuccess
import com.example.network.service.AuthService
import com.example.network.session.TokenProvider

/**
 * Реализация [AuthService].
 *
 * @property api Описание запросов к серверу.
 * @property tokenProvider Хранилище токена: сюда сохраняется токен после входа.
 */
internal class AuthServiceImpl(
    private val api: MatuleApi,
    private val tokenProvider: TokenProvider
) : AuthService {

    override suspend fun login(email: String, password: String): NetworkResult<AuthResponse> =
        safeApiCall { api.authWithPassword(AuthRequest(identity = email, password = password)) }
            .onSuccess { tokenProvider.saveToken(it.token) }

    override suspend fun register(data: UserCreate): NetworkResult<User> =
        safeApiCall { api.createUser(data) }

    override fun logout() = tokenProvider.clearToken()
}