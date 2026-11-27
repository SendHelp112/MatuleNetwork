package com.example.network.service

import com.example.network.model.ListResponse
import com.example.network.model.Project
import com.example.network.model.ProjectCreate
import com.example.network.result.NetworkResult

/** Проекты текущего пользователя. */
interface ProjectService {

    /**
     * Список проектов, сначала новые.
     *
     * @param page Номер страницы (с 1).
     * @param perPage Количество записей на странице.
     * @return Страница проектов либо ошибка.
     */
    suspend fun getProjects(
        page: Int = DEFAULT_PAGE,
        perPage: Int = DEFAULT_PER_PAGE
    ): NetworkResult<ListResponse<Project>>

    /**
     * Создание проекта вместе с фото.
     *
     * @param data Данные проекта и фото.
     * @return Созданный проект либо ошибка.
     */
    suspend fun createProject(data: ProjectCreate): NetworkResult<Project>

    /**
     * Получение проекта по идентификатору.
     *
     * @param id Идентификатор проекта.
     * @return Проект либо ошибка.
     */
    suspend fun getProject(id: String): NetworkResult<Project>
}