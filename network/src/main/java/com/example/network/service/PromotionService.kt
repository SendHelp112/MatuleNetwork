package com.example.network.service

import com.example.network.model.ListResponse
import com.example.network.model.Promotion
import com.example.network.result.NetworkResult

/** Акции и новости. */
interface PromotionService {

    /**
     * Получение списка акций.
     *
     * @param page Номер страницы (с 1).
     * @param perPage Количество записей на странице.
     * @return Страница акций либо ошибка.
     */
    suspend fun getPromotions(
        page: Int = DEFAULT_PAGE,
        perPage: Int = DEFAULT_PER_PAGE
    ): NetworkResult<ListResponse<Promotion>>
}