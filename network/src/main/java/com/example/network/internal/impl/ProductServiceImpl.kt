package com.example.network.internal.impl

import com.example.network.internal.api.MatuleApi
import com.example.network.internal.http.safeApiCall
import com.example.network.model.ListResponse
import com.example.network.model.Product
import com.example.network.model.ProductCategory
import com.example.network.result.NetworkResult
import com.example.network.service.ProductService

/**
 * Реализация [ProductService].
 *
 * @property api Описание запросов к серверу.
 */
internal class ProductServiceImpl(
    private val api: MatuleApi
) : ProductService {

    override suspend fun getProducts(
        category: ProductCategory?,
        page: Int,
        perPage: Int
    ): NetworkResult<ListResponse<Product>> =
        loadProducts(category = category, query = null, page = page, perPage = perPage)

    override suspend fun searchProducts(
        query: String,
        category: ProductCategory?,
        page: Int,
        perPage: Int
    ): NetworkResult<ListResponse<Product>> =
        loadProducts(category = category, query = query, page = page, perPage = perPage)

    override suspend fun getProduct(id: String): NetworkResult<Product> =
        safeApiCall { api.getProduct(id) }

    /** Общая загрузка списка товаров: каталог и поиск отличаются только фильтром. */
    private suspend fun loadProducts(
        category: ProductCategory?,
        query: String?,
        page: Int,
        perPage: Int
    ): NetworkResult<ListResponse<Product>> = safeApiCall {
        api.listProducts(page, perPage, buildProductFilter(category, query))
    }
}

/**
 * Собирает фильтр PocketBase для списка товаров.
 *
 * @param category Категория или `null`, если фильтровать по категории не нужно.
 * @param query Текст поиска по названию или `null`, если поиск не нужен.
 * @return Строка фильтра вида `category='Мужчинам' && title~'рубашка'` или `null`, если условий нет.
 */
internal fun buildProductFilter(category: ProductCategory?, query: String?): String? {
    val conditions = buildList {
        category?.let { add("category='${escapeFilterValue(it.value)}'") }
        query?.trim()?.takeIf { it.isNotEmpty() }?.let {
            add("title~'${escapeFilterValue(it)}'")
        }
    }
    return conditions.takeIf { it.isNotEmpty() }?.joinToString(" && ")
}

/** Экранирует символы, которые закрыли бы строку в фильтре раньше времени. */
private fun escapeFilterValue(value: String): String =
    value.replace("\\", "\\\\").replace("'", "\\'")