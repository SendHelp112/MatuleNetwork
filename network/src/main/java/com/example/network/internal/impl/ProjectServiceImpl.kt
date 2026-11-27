package com.example.network.internal.impl

import com.example.network.internal.api.MatuleApi
import com.example.network.internal.http.SORT_NEWEST_FIRST
import com.example.network.internal.http.safeApiCall
import com.example.network.model.ListResponse
import com.example.network.model.Project
import com.example.network.model.ProjectCreate
import com.example.network.result.NetworkResult
import com.example.network.service.ProjectService
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody

/**
 * Реализация [ProjectService].
 *
 * @property api Описание запросов к серверу.
 */
internal class ProjectServiceImpl(
    private val api: MatuleApi
) : ProjectService {

    override suspend fun getProjects(
        page: Int,
        perPage: Int
    ): NetworkResult<ListResponse<Project>> =
        safeApiCall { api.listProjects(page, perPage, SORT_NEWEST_FIRST) }

    override suspend fun createProject(data: ProjectCreate): NetworkResult<Project> =
        safeApiCall { api.createProject(data.toMultipartParts()) }

    override suspend fun getProject(id: String): NetworkResult<Project> =
        safeApiCall { api.getProject(id) }
}

/**
 * Превращает данные проекта в части запроса `multipart/form-data`:
 * текстовые поля (имя поля совпадает с именем в коллекции `projects`) и файл `image`.
 */
private fun ProjectCreate.toMultipartParts(): List<MultipartBody.Part> = listOf(
    MultipartBody.Part.createFormData("user", user),
    MultipartBody.Part.createFormData("type", type.value),
    MultipartBody.Part.createFormData("title", title),
    MultipartBody.Part.createFormData("startDate", startDate),
    MultipartBody.Part.createFormData("endDate", endDate),
    MultipartBody.Part.createFormData("audience", audience.value),
    MultipartBody.Part.createFormData("source", source),
    MultipartBody.Part.createFormData("category", category.value),
    MultipartBody.Part.createFormData(
        name = "image",
        filename = image.fileName,
        body = image.bytes.toRequestBody(image.mimeType.toMediaType())
    )
)