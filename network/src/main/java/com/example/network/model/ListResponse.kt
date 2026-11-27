package com.example.network.model

import kotlinx.serialization.Serializable

/**
 * Постраничный список записей. Так PocketBase отвечает на любой запрос списка.
 *
 * @param T Тип записи в списке (например, [Product] или [Project]).
 * @property page Номер текущей страницы (с 1).
 * @property perPage Сколько записей помещается на странице.
 * @property totalItems Сколько всего записей подходит под запрос.
 * @property totalPages Сколько всего страниц.
 * @property items Записи текущей страницы.
 */
@Serializable
data class ListResponse<T>(
    val page: Int,
    val perPage: Int,
    val totalItems: Int,
    val totalPages: Int,
    val items: List<T>
)