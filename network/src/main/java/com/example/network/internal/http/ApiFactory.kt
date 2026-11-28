package com.example.network.internal.http

import com.example.network.internal.api.MatuleApi
import com.example.network.session.TokenProvider
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Приводит адрес сервера к виду, который требует Retrofit: в конце обязательно `/`.
 */
internal fun String.withTrailingSlash(): String = trimEnd('/') + "/"

/**
 * Создаёт готовый к работе сетевой клиент.
 *
 * @param baseUrl Адрес сервера, например `http://10.0.2.2:8090`.
 * @param tokenProvider Источник токена для заголовка `Authorization`.
 * @param isDebug Если `true`, запросы и ответы выводятся в Logcat (токен в журнале скрывается).
 * @return Реализация [MatuleApi], выполняющая запросы по сети.
 */
internal fun createMatuleApi(
    baseUrl: String,
    tokenProvider: TokenProvider,
    isDebug: Boolean
): MatuleApi {
    val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS) // запас для загрузки фото
        .addInterceptor(AuthInterceptor(tokenProvider))
        .apply {
            if (isDebug) {
                addInterceptor(
                    HttpLoggingInterceptor().apply {
                        level = HttpLoggingInterceptor.Level.BODY
                        redactHeader("Authorization")
                    }
                )
            }
        }
        .build()

    return Retrofit.Builder()
        .baseUrl(baseUrl.withTrailingSlash())
        .client(client)
        .addConverterFactory(networkJson.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(MatuleApi::class.java)
}