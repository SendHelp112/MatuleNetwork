package com.example.network.internal.http

import kotlinx.serialization.json.Json

/**
 * Единые настройки JSON для всей библиотеки.
 * - `ignoreUnknownKeys`: лишние поля сервера (например, `avatar`) не ломают разбор;
 * - `explicitNulls = false`: поля со значением `null` не отправляются на сервер
 *   (так работает частичное изменение профиля);
 * - `coerceInputValues`: неожиданное значение вместо допустимого заменяется значением по умолчанию.
 */
internal val networkJson = Json {
    ignoreUnknownKeys = true
    explicitNulls = false
    coerceInputValues = true
}