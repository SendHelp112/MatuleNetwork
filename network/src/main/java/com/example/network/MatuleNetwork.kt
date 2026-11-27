package com.example.network

import com.example.network.internal.http.createMatuleApi
import com.example.network.internal.impl.AuthServiceImpl
import com.example.network.internal.impl.CartServiceImpl
import com.example.network.internal.impl.FileUrlProviderImpl
import com.example.network.internal.impl.OrderServiceImpl
import com.example.network.internal.impl.ProductServiceImpl
import com.example.network.internal.impl.ProjectServiceImpl
import com.example.network.internal.impl.PromotionServiceImpl
import com.example.network.internal.impl.UserServiceImpl
import com.example.network.service.AuthService
import com.example.network.service.CartService
import com.example.network.service.FileUrlProvider
import com.example.network.service.OrderService
import com.example.network.service.ProductService
import com.example.network.service.ProjectService
import com.example.network.service.PromotionService
import com.example.network.service.UserService
import com.example.network.session.TokenProvider

/**
 * Точка входа в сетевую библиотеку. Создаётся один раз при запуске приложения.
 * Все сервисы доступны только через интерфейсы, поэтому библиотеку можно заменить другой
 * реализацией, не меняя код приложения.
 *
 * Пример:
 * ```
 * val network = MatuleNetwork("http://10.0.2.2:8090", InMemoryTokenProvider(), isDebug = true)
 * val result = network.auth.login("user@mail.ru", "password")
 * ```
 *
 * @param baseUrl Адрес сервера (для эмулятора: `http://10.0.2.2:8090`).
 * @param tokenProvider Хранилище токена доступа.
 * @param isDebug Если `true`, запросы и ответы выводятся в Logcat.
 */
class MatuleNetwork(
    baseUrl: String,
    tokenProvider: TokenProvider,
    isDebug: Boolean = false
) {
    private val api = createMatuleApi(baseUrl, tokenProvider, isDebug)

    /** Авторизация, регистрация, выход. */
    val auth: AuthService = AuthServiceImpl(api, tokenProvider)

    /** Профиль пользователя. */
    val users: UserService = UserServiceImpl(api)

    /** Акции. */
    val promotions: PromotionService = PromotionServiceImpl(api)

    /** Каталог, поиск, описание товара. */
    val products: ProductService = ProductServiceImpl(api)

    /** Корзина. */
    val cart: CartService = CartServiceImpl(api)

    /** Заказы. */
    val orders: OrderService = OrderServiceImpl(api)

    /** Проекты. */
    val projects: ProjectService = ProjectServiceImpl(api)

    /** Адреса файлов (картинки акций и проектов). */
    val files: FileUrlProvider = FileUrlProviderImpl(baseUrl)
}