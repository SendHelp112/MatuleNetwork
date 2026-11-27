package com.example.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Пол пользователя (поле `gender` коллекции `users`).
 *
 * @property value Текстовое значение, как оно хранится на сервере.
 */
@Serializable
enum class Gender(val value: String) {
    @SerialName("Мужской") MALE("Мужской"),
    @SerialName("Женский") FEMALE("Женский")
}

/**
 * Категория товара (поле `category` коллекции `products`).
 *
 * @property value Текстовое значение, как оно хранится на сервере.
 */
@Serializable
enum class ProductCategory(val value: String) {
    @SerialName("Женщинам") WOMEN("Женщинам"),
    @SerialName("Мужчинам") MEN("Мужчинам")
}

/**
 * Тип проекта (поле `type` коллекции `projects`).
 *
 * @property value Текстовое значение, как оно хранится на сервере.
 */
@Serializable
enum class ProjectType(val value: String) {
    @SerialName("Свитер") SWEATER("Свитер"),
    @SerialName("Шапка") HAT("Шапка"),
    @SerialName("Носки") SOCKS("Носки"),
    @SerialName("Шарф") SCARF("Шарф")
}

/**
 * Для кого создаётся проект (поле `audience` коллекции `projects`).
 *
 * @property value Текстовое значение, как оно хранится на сервере.
 */
@Serializable
enum class ProjectAudience(val value: String) {
    @SerialName("Женщинам") WOMEN("Женщинам"),
    @SerialName("Мужчинам") MEN("Мужчинам"),
    @SerialName("Детям") CHILDREN("Детям")
}

/**
 * Категория проекта (поле `category` коллекции `projects`).
 *
 * @property value Текстовое значение, как оно хранится на сервере.
 */
@Serializable
enum class ProjectCategory(val value: String) {
    @SerialName("Одежда") CLOTHES("Одежда"),
    @SerialName("Аксессуары") ACCESSORIES("Аксессуары")
}