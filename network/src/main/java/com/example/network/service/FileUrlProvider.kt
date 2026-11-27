package com.example.network.service

/** Формирование адресов файлов (картинок), хранящихся на сервере. */
interface FileUrlProvider {

    /**
     * Собирает адрес файла.
     *
     * @param collectionId Идентификатор коллекции записи (поле `collectionId`).
     * @param recordId Идентификатор записи (поле `id`).
     * @param fileName Имя файла (например, поле `image`).
     * @return Полный адрес файла.
     */
    fun getFileUrl(collectionId: String, recordId: String, fileName: String): String
}