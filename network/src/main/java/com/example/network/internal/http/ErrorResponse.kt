package com.example.network.internal.http

import kotlinx.serialization.Serializable

/**
 * Формат ошибки PocketBase.
 *
 * @property status HTTP-код.
 * @property message Общий текст ошибки.
 * @property data Ошибки по полям: ключ это имя поля.
 */
@Serializable
internal data class ErrorResponse(
    val status: Int = 0,
    val message: String = "",
    val data: Map<String, FieldError> = emptyMap()
)

/**
 * Ошибка отдельного поля.
 *
 * @property code Код ошибки.
 * @property message Текст ошибки.
 */
@Serializable
internal data class FieldError(
    val code: String = "",
    val message: String = ""
)