package com.example.network.model

import kotlinx.serialization.Serializable

/**
 * Позиция корзины (запись коллекции `cart_items`).
 *
 * @property id Идентификатор позиции.
 * @property collectionId Идентификатор коллекции.
 * @property collectionName Название коллекции.
 * @property created Дата создания.
 * @property updated Дата изменения.
 * @property user Идентификатор владельца корзины.
 * @property product Идентификатор товара.
 * @property count Количество (не меньше 1).
 * @property expand Подставленные связанные записи. Заполнено, только если запрос был с `expand=product`.
 */
@Serializable
data class CartItem(
    val id: String,
    val collectionId: String = "",
    val collectionName: String = "",
    val created: String = "",
    val updated: String = "",
    val user: String,
    val product: String,
    val count: Int,
    val expand: CartItemExpand? = null
)

/**
 * Связанные записи позиции корзины.
 *
 * @property product Товар этой позиции.
 */
@Serializable
data class CartItemExpand(
    val product: Product? = null
)

/**
 * Данные для добавления товара в корзину.
 *
 * @property user Идентификатор авторизованного пользователя (иначе сервер отклонит запрос).
 * @property product Идентификатор товара.
 * @property count Количество (не меньше 1).
 */
@Serializable
data class CartItemCreate(
    val user: String,
    val product: String,
    val count: Int
)

/**
 * Данные для изменения количества в позиции корзины.
 *
 * @property count Новое количество (не меньше 1).
 */
@Serializable
data class CartItemUpdate(
    val count: Int
)