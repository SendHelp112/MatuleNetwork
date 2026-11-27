package com.example.network.service

import com.example.network.model.AuthResponse
import com.example.network.model.User
import com.example.network.model.UserCreate
import com.example.network.result.NetworkResult

/** Авторизация, регистрация и выход. */
interface AuthService {

    /**
     * Вход по почте и паролю. При успехе токен автоматически сохраняется в хранилище токена.
     *
     * @param email Электронная почта.
     * @param password Пароль.
     * @return Токен и данные пользователя либо ошибка.
     */
    suspend fun login(email: String, password: String): NetworkResult<AuthResponse>

    /**
     * Создание нового пользователя. Автоматического входа не выполняется:
     * после регистрации нужно вызвать [login].
     *
     * @param data Данные нового пользователя.
     * @return Созданный пользователь либо ошибка.
     */
    suspend fun register(data: UserCreate): NetworkResult<User>

    /**
     * Выход из аккаунта. Запрос на сервер не отправляется: просто удаляется токен.
     */
    fun logout()
}