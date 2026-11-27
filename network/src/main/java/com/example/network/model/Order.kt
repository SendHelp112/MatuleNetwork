package com.example.network.model

import kotlinx.serialization.Serializable

/**
 * Позиция заказа. Хранится внутри поля `items` заказа.
 *
 * @property productId Идентификатор товара.
 * @property title Название товара на момент заказа.
 * @property price Цена за единицу на момент заказа.
 * @property count Количество.
 */
@Serializable
data class OrderItem(
    val productId: String,
    val title: String,
    val price: Double,
    val count: Int
)

/**
 * Заказ (запись коллекции `orders`).
 *
 * @property id Идентификатор заказа.
 * @property collectionId Идентификатор коллекции.
 * @property collectionName Название коллекции.
 * @property created Дата создания.
 * @property updated Дата изменения.
 * @property user Идентификатор покупателя.
 * @property total Итоговая сумма.
 * @property items Позиции заказа.
 */
@Serializable
data class Order(
    val id: String,
    val collectionId: String = "",
    val collectionName: String = "",
    val created: String = "",
    val updated: String = "",
    val user: String,
    val total: Double,
    val items: List<OrderItem>
)

/**
 * Данные для оформления заказа.
 *
 * @property user Идентификатор авторизованного пользователя.
 * @property total Итоговая сумма (не меньше 0).
 * @property items Позиции заказа.
 */
@Serializable
data class OrderCreate(
    val user: String,
    val total: Double,
    val items: List<OrderItem>
)