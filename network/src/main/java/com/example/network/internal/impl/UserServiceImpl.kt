package com.example.network.internal.impl

import com.example.network.internal.api.MatuleApi
import com.example.network.internal.http.safeApiCall
import com.example.network.model.User
import com.example.network.model.UserUpdate
import com.example.network.result.NetworkResult
import com.example.network.service.UserService

/**
 * Реализация [UserService].
 *
 * @property api Описание запросов к серверу.
 */
internal class UserServiceImpl(
    private val api: MatuleApi
) : UserService {

    override suspend fun getProfile(userId: String): NetworkResult<User> =
        safeApiCall { api.getUser(userId) }

    override suspend fun updateProfile(userId: String, data: UserUpdate): NetworkResult<User> =
        safeApiCall { api.updateUser(userId, data) }
}