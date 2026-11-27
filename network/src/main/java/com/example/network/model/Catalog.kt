package com.example.network.model

import kotlinx.serialization.Serializable

/**
 * Акция или новость (запись коллекции `promotions`).
 *
 * @property id Идентификатор записи.
 * @property collectionId Идентификатор коллекции. Нужен, чтобы собрать адрес картинки.
 * @property collectionName Название коллекции.
 * @property created Дата создания.
 * @property updated Дата изменения.
 * @property title Заголовок акции.
 * @property price Цена (0, если не указана).
 * @property colorStart HEX-цвет начала градиента, например `#8EDDE8`.
 * @property colorEnd HEX-цвет конца градиента.
 * @property image Имя файла картинки (пустая строка, если картинки нет).
 */
@Serializable
data class Promotion(
    val id: String,
    val collectionId: String = "",
    val collectionName: String = "",
    val created: String = "",
    val updated: String = "",
    val title: String,
    val price: Double = 0.0,
    val colorStart: String = "",
    val colorEnd: String = "",
    val image: String = ""
)

/**
 * Товар каталога (запись коллекции `products`).
 *
 * @property id Идентификатор записи.
 * @property collectionId Идентификатор коллекции.
 * @property collectionName Название коллекции.
 * @property created Дата создания.
 * @property updated Дата изменения.
 * @property title Название товара.
 * @property description Описание.
 * @property consumption Примерный расход материала, например `80-90 г`.
 * @property price Цена.
 * @property category Категория (женщинам / мужчинам).
 * @property type Подпись в карточке, например `Мужская одежда`.
 */
@Serializable
data class Product(
    val id: String,
    val collectionId: String = "",
    val collectionName: String = "",
    val created: String = "",
    val updated: String = "",
    val title: String,
    val description: String,
    val consumption: String,
    val price: Double,
    val category: ProductCategory,
    val type: String = ""
)