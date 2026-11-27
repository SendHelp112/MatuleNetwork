package com.example.network.result

/**
 * Результат сетевого запроса: либо данные, либо ошибка. Исключения из библиотеки не выбрасываются.
 *
 * @param T Тип данных при успешном выполнении.
 */
sealed interface NetworkResult<out T> {

    /**
     * Запрос выполнен успешно.
     *
     * @property data Данные, полученные от сервера.
     */
    data class Success<out T>(val data: T) : NetworkResult<T>

    /**
     * Запрос завершился ошибкой.
     *
     * @property error Причина ошибки.
     */
    data class Failure(val error: NetworkError) : NetworkResult<Nothing>
}

/**
 * Выполняет [action], если результат успешный, и возвращает этот же результат.
 *
 * @param action Действие, которому передаются полученные данные.
 */
inline fun <T> NetworkResult<T>.onSuccess(action: (T) -> Unit): NetworkResult<T> {
    if (this is NetworkResult.Success) action(data)
    return this
}

/**
 * Выполняет [action], если результат содержит ошибку, и возвращает этот же результат.
 *
 * @param action Действие, которому передаётся ошибка.
 */
inline fun <T> NetworkResult<T>.onFailure(action: (NetworkError) -> Unit): NetworkResult<T> {
    if (this is NetworkResult.Failure) action(error)
    return this
}

/**
 * Преобразует данные успешного результата. Ошибка проходит без изменений.
 *
 * @param transform Функция преобразования данных.
 */
inline fun <T, R> NetworkResult<T>.map(transform: (T) -> R): NetworkResult<R> = when (this) {
    is NetworkResult.Success -> NetworkResult.Success(transform(data))
    is NetworkResult.Failure -> this
}

/** Возвращает данные при успехе или `null` при ошибке. */
fun <T> NetworkResult<T>.getOrNull(): T? = (this as? NetworkResult.Success)?.data