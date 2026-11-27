package com.example.network.service

import com.example.network.model.User
import com.example.network.model.UserUpdate
import com.example.network.result.NetworkResult

/** Работа с профилем текущего пользователя. */
interface UserService {

    /**
     * Получение информации о профиле.
     *
     * @param userId Идентификатор пользователя (доступен только свой профиль).
     * @return Данные профиля либо ошибка.
     */
    suspend fun getProfile(userId: String): NetworkResult<User>

    /**
     * Изменение профиля.
     *
     * @param userId Идентификатор пользователя.
     * @param data Изменяемые поля (поля со значением `null` не меняются).
     * @return Обновлённый профиль либо ошибка.
     */
    suspend fun updateProfile(userId: String, data: UserUpdate): NetworkResult<User>
}