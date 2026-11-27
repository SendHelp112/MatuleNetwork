package com.example.network.service

import com.example.network.model.ListResponse
import com.example.network.model.Product
import com.example.network.model.ProductCategory
import com.example.network.result.NetworkResult

/** Каталог товаров, поиск и описание товара. */
interface ProductService {

    /**
     * Получение каталога.
     *
     * @param category Если задана, возвращаются только товары этой категории.
     * @param page Номер страницы (с 1).
     * @param perPage Количество записей на странице.
     * @return Страница товаров либо ошибка.
     */
    suspend fun getProducts(
        category: ProductCategory? = null,
        page: Int = DEFAULT_PAGE,
        perPage: Int = DEFAULT_PER_PAGE
    ): NetworkResult<ListResponse<Product>>

    /**
     * Поиск товаров по названию.
     *
     * @param query Текст поиска. Пустой запрос равносилен получению каталога.
     * @param category Если задана, поиск ведётся только в этой категории.
     * @param page Номер страницы (с 1).
     * @param perPage Количество записей на странице.
     * @return Страница найденных товаров либо ошибка.
     */
    suspend fun searchProducts(
        query: String,
        category: ProductCategory? = null,
        page: Int = DEFAULT_PAGE,
        perPage: Int = DEFAULT_PER_PAGE
    ): NetworkResult<ListResponse<Product>>

    /**
     * Получение описания товара.
     *
     * @param id Идентификатор товара.
     * @return Товар либо ошибка.
     */
    suspend fun getProduct(id: String): NetworkResult<Product>
}