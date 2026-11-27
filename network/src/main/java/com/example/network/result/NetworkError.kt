package com.example.network.result

/**
 * Ошибка выполнения запроса. Все возможные причины сбоя описаны отдельными типами,
 * поэтому приложение может обработать их через `when` без разбора исключений.
 *
 * @property message Текст, который можно показать пользователю в уведомлении.
 */
sealed class NetworkError(open val message: String) {

    /** Нет подключения к интернету или сервер недоступен. */
    data object NoConnection : NetworkError("Нет подключения к интернету")

    /** Сервер не ответил за отведённое время. */
    data object Timeout : NetworkError("Превышено время ожидания ответа сервера")

    /** Токен отсутствует или недействителен (HTTP 401): нужно войти заново. */
    data class Unauthorized(override val message: String) : NetworkError(message)

    /** Запись не найдена или недоступна по правилам доступа (HTTP 404). */
    data class NotFound(override val message: String) : NetworkError(message)

    /**
     * Сервер вернул ошибку, например неверный пароль или некорректные данные (HTTP 4xx и 5xx).
     *
     * @property code HTTP-код ответа.
     * @property fieldErrors Ошибки по полям: ключ это имя поля, значение это текст ошибки.
     */
    data class Server(
        val code: Int,
        override val message: String,
        val fieldErrors: Map<String, String> = emptyMap()
    ) : NetworkError(message)

    /** Ответ сервера не удалось разобрать: он не соответствует спецификации. */
    data class Parsing(override val message: String = "Не удалось обработать ответ сервера") :
        NetworkError(message)

    /** Любая другая непредвиденная ошибка. */
    data class Unknown(override val message: String = "Неизвестная ошибка") :
        NetworkError(message)
}