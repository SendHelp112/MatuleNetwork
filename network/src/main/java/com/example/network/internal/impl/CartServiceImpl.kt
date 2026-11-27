package com.example.network.internal.impl

import com.example.network.internal.api.MatuleApi
import com.example.network.internal.http.EXPAND_PRODUCT
import com.example.network.internal.http.safeApiCall
import com.example.network.model.CartItem
import com.example.network.model.CartItemCreate
import com.example.network.model.CartItemUpdate
import com.example.network.model.ListResponse
import com.example.network.result.NetworkResult
import com.example.network.service.CartService

/**
 * Реализация [CartService].
 *
 * @property api Описание запросов к серверу.
 */
internal class CartServiceImpl(
    private val api: MatuleApi
) : CartService {

    override suspend fun getCart(
        page: Int,
        perPage: Int
    ): NetworkResult<ListResponse<CartItem>> =
        safeApiCall { api.listCartItems(page, perPage, EXPAND_PRODUCT) }

    override suspend fun addToCart(data: CartItemCreate): NetworkResult<CartItem> =
        safeApiCall { api.addCartItem(data) }

    override suspend fun updateCartItem(itemId: String, count: Int): NetworkResult<CartItem> =
        safeApiCall { api.updateCartItem(itemId, CartItemUpdate(count)) }

    override suspend fun removeCartItem(itemId: String): NetworkResult<Unit> =
        safeApiCall { api.deleteCartItem(itemId) }
}