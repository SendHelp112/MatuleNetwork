package com.example.network.service

import com.example.network.model.ListResponse
import com.example.network.model.Order
import com.example.network.model.OrderCreate
import com.example.network.result.NetworkResult

/** Заказы текущего пользователя. */
interface OrderService {

    /**
     * Оформление заказа. Позиции корзины после этого автоматически не удаляются:
     * это делает приложение запросами [CartService.removeCartItem].
     *
     * @param data Пользователь, сумма и позиции заказа.
     * @return Созданный заказ либо ошибка.
     */
    suspend fun createOrder(data: OrderCreate): NetworkResult<Order>

    /**
     * Список заказов («Мои заказы»), сначала новые.
     *
     * @param page Номер страницы (с 1).
     * @param perPage Количество записей на странице.
     * @return Страница заказов либо ошибка.
     */
    suspend fun getOrders(
        page: Int = DEFAULT_PAGE,
        perPage: Int = DEFAULT_PER_PAGE
    ): NetworkResult<ListResponse<Order>>
}