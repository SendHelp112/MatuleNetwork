package com.example.network.session

/**
 * Хранилище токена доступа. Библиотека читает токен из него при каждом запросе,
 * сохраняет после входа и удаляет при выходе. Способ хранения выбирает приложение:
 * в спринте 3 оно подставит свою реализацию (например, в зашифрованных настройках).
 */
interface TokenProvider {

    /** Возвращает сохранённый токен или `null`, если пользователь не авторизован. */
    fun getToken(): String?

    /**
     * Сохраняет токен после успешной авторизации.
     *
     * @param token Токен из ответа сервера.
     */
    fun saveToken(token: String)

    /** Удаляет токен (выход из аккаунта). */
    fun clearToken()
}

/**
 * Простая реализация [TokenProvider]: токен хранится в памяти и пропадает при закрытии приложения.
 * Подходит для проверки библиотеки и тестов.
 */
class InMemoryTokenProvider : TokenProvider {

    @Volatile
    private var token: String? = null

    override fun getToken(): String? = token

    override fun saveToken(token: String) {
        this.token = token
    }

    override fun clearToken() {
        token = null
    }
}