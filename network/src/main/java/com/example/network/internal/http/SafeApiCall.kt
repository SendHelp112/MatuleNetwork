package com.example.network.internal.http

import com.example.network.result.NetworkError
import com.example.network.result.NetworkResult
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import kotlin.coroutines.cancellation.CancellationException

/**
 * Выполняет сетевой запрос и превращает любой сбой в [NetworkResult.Failure].
 * Исключения за пределы библиотеки не выходят.
 *
 * @param T Тип данных запроса.
 * @param block Код запроса (вызов метода [com.example.network.internal.api.MatuleApi]).
 * @return Данные запроса либо ошибка.
 */
internal suspend fun <T> safeApiCall(block: suspend () -> T): NetworkResult<T> =
    try {
        NetworkResult.Success(block())
    } catch (e: CancellationException) {
        // Отмена корутины (например, пользователь закрыл экран) не ошибка: пробрасываем дальше.
        throw e
    } catch (e: Exception) {
        NetworkResult.Failure(e.toNetworkError())
    }

/** Определяет тип ошибки по исключению. Порядок веток важен: частные случаи идут раньше общих. */
private fun Exception.toNetworkError(): NetworkError = when (this) {
    is HttpException -> toHttpError()
    is SocketTimeoutException -> NetworkError.Timeout
    is IOException -> NetworkError.NoConnection
    is SerializationException -> NetworkError.Parsing()
    else -> NetworkError.Unknown(message ?: "Неизвестная ошибка")
}

/** Разбирает ответ сервера с ошибкой (HTTP 4xx и 5xx) и достаёт из него текст. */
private fun HttpException.toHttpError(): NetworkError {
    val body = response()?.errorBody()?.string()
    val parsed = body?.let {
        runCatching { networkJson.decodeFromString(ErrorResponse.serializer(), it) }.getOrNull()
    }
    val text = parsed?.message?.takeIf { it.isNotBlank() } ?: message()
    val fieldErrors = parsed?.data.orEmpty().mapValues { it.value.message }

    return when (code()) {
        401 -> NetworkError.Unauthorized(text)
        404 -> NetworkError.NotFound(text)
        else -> NetworkError.Server(code(), text, fieldErrors)
    }
}