package com.example.network.service

import com.example.network.model.CartItem
import com.example.network.model.CartItemCreate
import com.example.network.model.ListResponse
import com.example.network.result.NetworkResult

/** Корзина текущего пользователя. */
interface CartService {

    /**
     * Получение содержимого корзины. Данные товара приходят внутри позиции (`expand.product`).
     *
     * @param page Номер страницы (с 1).
     * @param perPage Количество записей на странице.
     * @return Страница позиций корзины либо ошибка.
     */
    suspend fun getCart(
        page: Int = DEFAULT_PAGE,
        perPage: Int = DEFAULT_PER_PAGE
    ): NetworkResult<ListResponse<CartItem>>

    /**
     * Добавление товара в корзину.
     *
     * @param data Пользователь, товар и количество.
     * @return Созданная позиция корзины либо ошибка.
     */
    suspend fun addToCart(data: CartItemCreate): NetworkResult<CartItem>

    /**
     * Изменение количества в позиции корзины.
     *
     * @param itemId Идентификатор позиции корзины (не товара!).
     * @param count Новое количество (не меньше 1).
     * @return Обновлённая позиция либо ошибка.
     */
    suspend fun updateCartItem(itemId: String, count: Int): NetworkResult<CartItem>

    /**
     * Удаление позиции из корзины.
     *
     * @param itemId Идентификатор позиции корзины (не товара!).
     * @return Пустой успешный результат либо ошибка.
     */
    suspend fun removeCartItem(itemId: String): NetworkResult<Unit>
}