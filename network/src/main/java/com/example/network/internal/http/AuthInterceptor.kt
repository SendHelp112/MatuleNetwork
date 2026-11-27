package com.example.network.internal.http

import com.example.network.session.TokenProvider
import okhttp3.Interceptor
import okhttp3.Response

/**
 * Добавляет токен в заголовок `Authorization` каждого запроса, если пользователь авторизован.
 *
 * @property tokenProvider Источник токена.
 */
internal class AuthInterceptor(
    private val tokenProvider: TokenProvider
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val token = tokenProvider.getToken()
        val request = if (token.isNullOrEmpty()) {
            chain.request()
        } else {
            chain.request().newBuilder()
                .header("Authorization", token)
                .build()
        }
        return chain.proceed(request)
    }
}