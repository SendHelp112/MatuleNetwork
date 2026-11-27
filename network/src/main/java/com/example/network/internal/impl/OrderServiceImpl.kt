package com.example.network.internal.impl

import com.example.network.internal.api.MatuleApi
import com.example.network.internal.http.SORT_NEWEST_FIRST
import com.example.network.internal.http.safeApiCall
import com.example.network.model.ListResponse
import com.example.network.model.Order
import com.example.network.model.OrderCreate
import com.example.network.result.NetworkResult
import com.example.network.service.OrderService

/**
 * Реализация [OrderService].
 *
 * @property api Описание запросов к серверу.
 */
internal class OrderServiceImpl(
    private val api: MatuleApi
) : OrderService {

    override suspend fun createOrder(data: OrderCreate): NetworkResult<Order> =
        safeApiCall { api.createOrder(data) }

    override suspend fun getOrders(
        page: Int,
        perPage: Int
    ): NetworkResult<ListResponse<Order>> =
        safeApiCall { api.listOrders(page, perPage, SORT_NEWEST_FIRST) }
}