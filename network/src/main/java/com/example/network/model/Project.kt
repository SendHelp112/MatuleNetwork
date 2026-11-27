package com.example.network.model

import kotlinx.serialization.Serializable

/**
 * Проект пользователя (запись коллекции `projects`).
 *
 * @property id Идентификатор проекта.
 * @property collectionId Идентификатор коллекции. Нужен, чтобы собрать адрес фото.
 * @property collectionName Название коллекции.
 * @property created Дата создания.
 * @property updated Дата изменения.
 * @property user Идентификатор владельца.
 * @property type Тип проекта.
 * @property title Название проекта.
 * @property startDate Дата начала, например `2026-11-26 00:00:00.000Z`.
 * @property endDate Дата окончания.
 * @property audience Для кого проект.
 * @property source Источник описания (ссылка).
 * @property category Категория проекта.
 * @property image Имя файла фото.
 */
@Serializable
data class Project(
    val id: String,
    val collectionId: String = "",
    val collectionName: String = "",
    val created: String = "",
    val updated: String = "",
    val user: String,
    val type: ProjectType,
    val title: String,
    val startDate: String,
    val endDate: String,
    val audience: ProjectAudience,
    val source: String,
    val category: ProjectCategory,
    val image: String
)

/**
 * Фото, загружаемое на сервер. Не зависит от Android: приложение читает файл
 * и передаёт в библиотеку только имя, тип и содержимое.
 *
 * @property fileName Имя файла, например `photo.jpg`.
 * @property mimeType Тип содержимого, например `image/jpeg` или `image/png`.
 * @property bytes Содержимое файла.
 */
class ImageUpload(
    val fileName: String,
    val mimeType: String,
    val bytes: ByteArray
)

/**
 * Данные для создания проекта. Отправляются как `multipart/form-data`, поэтому
 * класс не сериализуется в JSON, а разбирается на части в сетевом слое.
 *
 * @property user Идентификатор авторизованного пользователя.
 * @property type Тип проекта.
 * @property title Название проекта.
 * @property startDate Дата начала в формате `2026-11-26 00:00:00.000Z`.
 * @property endDate Дата окончания в формате `2026-12-26 00:00:00.000Z`.
 * @property audience Для кого проект.
 * @property source Источник описания (ссылка).
 * @property category Категория проекта.
 * @property image Фото проекта.
 */
class ProjectCreate(
    val user: String,
    val type: ProjectType,
    val title: String,
    val startDate: String,
    val endDate: String,
    val audience: ProjectAudience,
    val source: String,
    val category: ProjectCategory,
    val image: ImageUpload
)