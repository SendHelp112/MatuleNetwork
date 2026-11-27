package com.example.network.internal.impl

import com.example.network.internal.http.withTrailingSlash
import com.example.network.service.FileUrlProvider

/**
 * Реализация [FileUrlProvider] для PocketBase.
 *
 * @property baseUrl Адрес сервера, например `http://10.0.2.2:8090`.
 */
internal class FileUrlProviderImpl(
    baseUrl: String
) : FileUrlProvider {

    private val root = baseUrl.withTrailingSlash()

    override fun getFileUrl(collectionId: String, recordId: String, fileName: String): String =
        "${root}api/files/$collectionId/$recordId/$fileName"
}