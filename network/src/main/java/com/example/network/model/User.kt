package com.example.network.model

import kotlinx.serialization.Serializable

/**
 * Пользователь (запись коллекции `users`).
 *
 * @property id Идентификатор записи (15 символов).
 * @property collectionId Идентификатор коллекции.
 * @property collectionName Название коллекции.
 * @property created Дата создания, например `2026-11-26 10:00:00.000Z`.
 * @property updated Дата последнего изменения.
 * @property email Электронная почта. Сервер скрывает её (поле будет пустым), если у пользователя
 * `emailVisibility = false` и запрос выполнен не от его имени, например сразу после регистрации.
 * @property emailVisibility Видна ли почта другим пользователям.
 * @property verified Подтверждена ли почта.
 * @property firstName Имя.
 * @property middleName Отчество.
 * @property lastName Фамилия.
 * @property birthDate Дата рождения, например `1991-02-28 00:00:00.000Z`.
 * @property gender Пол.
 */
@Serializable
data class User(
    val id: String,
    val collectionId: String = "",
    val collectionName: String = "",
    val created: String = "",
    val updated: String = "",
    val email: String = "",
    val emailVisibility: Boolean = false,
    val verified: Boolean = false,
    val firstName: String,
    val middleName: String,
    val lastName: String,
    val birthDate: String,
    val gender: Gender
)

/**
 * Данные для авторизации по почте и паролю.
 *
 * @property identity Электронная почта пользователя.
 * @property password Пароль.
 */
@Serializable
data class AuthRequest(
    val identity: String,
    val password: String
)

/**
 * Ответ сервера на успешную авторизацию.
 *
 * @property token Токен доступа. Его нужно передавать в заголовке `Authorization`.
 * @property record Данные вошедшего пользователя.
 */
@Serializable
data class AuthResponse(
    val token: String,
    val record: User
)

/**
 * Данные для регистрации нового пользователя.
 *
 * @property email Электронная почта.
 * @property password Пароль (не короче 8 символов).
 * @property passwordConfirm Повтор пароля. Должен совпадать с [password].
 * @property firstName Имя.
 * @property middleName Отчество.
 * @property lastName Фамилия.
 * @property birthDate Дата рождения в формате `1991-02-28 00:00:00.000Z`.
 * @property gender Пол.
 */
@Serializable
data class UserCreate(
    val email: String,
    val password: String,
    val passwordConfirm: String,
    val firstName: String,
    val middleName: String,
    val lastName: String,
    val birthDate: String,
    val gender: Gender
)

/**
 * Данные для изменения профиля. Передаются только те поля, которые нужно изменить:
 * поля со значением `null` в запрос не попадают и на сервере остаются прежними.
 *
 * @property firstName Новое имя.
 * @property middleName Новое отчество.
 * @property lastName Новая фамилия.
 * @property birthDate Новая дата рождения в формате `1991-02-28 00:00:00.000Z`.
 * @property gender Новый пол.
 */
@Serializable
data class UserUpdate(
    val firstName: String? = null,
    val middleName: String? = null,
    val lastName: String? = null,
    val birthDate: String? = null,
    val gender: Gender? = null
)