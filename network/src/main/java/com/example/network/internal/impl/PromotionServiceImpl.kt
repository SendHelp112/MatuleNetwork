package com.example.network.internal.impl

import com.example.network.internal.api.MatuleApi
import com.example.network.internal.http.safeApiCall
import com.example.network.model.ListResponse
import com.example.network.model.Promotion
import com.example.network.result.NetworkResult
import com.example.network.service.PromotionService

/**
 * Реализация [PromotionService].
 *
 * @property api Описание запросов к серверу.
 */
internal class PromotionServiceImpl(
    private val api: MatuleApi
) : PromotionService {

    override suspend fun getPromotions(
        page: Int,
        perPage: Int
    ): NetworkResult<ListResponse<Promotion>> =
        safeApiCall { api.listPromotions(page, perPage) }
}