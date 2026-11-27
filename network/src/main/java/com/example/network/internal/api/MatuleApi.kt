package com.example.network.internal.api

import com.example.network.model.AuthRequest
import com.example.network.model.AuthResponse
import com.example.network.model.CartItem
import com.example.network.model.CartItemCreate
import com.example.network.model.CartItemUpdate
import com.example.network.model.ListResponse
import com.example.network.model.Order
import com.example.network.model.OrderCreate
import com.example.network.model.Product
import com.example.network.model.Project
import com.example.network.model.Promotion
import com.example.network.model.User
import com.example.network.model.UserCreate
import com.example.network.model.UserUpdate
import okhttp3.MultipartBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Описание всех запросов к серверу PocketBase (по спецификации `openapi.yaml`).
 * Используется только внутри библиотеки; снаружи доступны сервисы из пакета `service`.
 * Если сервер отвечает ошибкой, Retrofit выбрасывает исключение, которое
 * превращается в [com.example.network.result.NetworkError] в `safeApiCall`.
 */
internal interface MatuleApi {

    // ---------- Авторизация и пользователь ----------

    /** Авторизация по почте и паролю. */
    @POST("api/collections/users/auth-with-password")
    suspend fun authWithPassword(@Body body: AuthRequest): AuthResponse

    /** Создание пользователя. */
    @POST("api/collections/users/records")
    suspend fun createUser(@Body body: UserCreate): User

    /** Получение профиля по идентификатору. */
    @GET("api/collections/users/records/{id}")
    suspend fun getUser(@Path("id") id: String): User

    /** Изменение профиля (передаются только изменяемые поля). */
    @PATCH("api/collections/users/records/{id}")
    suspend fun updateUser(@Path("id") id: String, @Body body: UserUpdate): User

    // ---------- Акции и каталог ----------

    /** Список акций. */
    @GET("api/collections/promotions/records")
    suspend fun listPromotions(
        @Query("page") page: Int,
        @Query("perPage") perPage: Int
    ): ListResponse<Promotion>

    /** Список товаров. Если [filter] равен `null`, параметр в запрос не добавляется. */
    @GET("api/collections/products/records")
    suspend fun listProducts(
        @Query("page") page: Int,
        @Query("perPage") perPage: Int,
        @Query("filter") filter: String?
    ): ListResponse<Product>

    /** Получение товара по идентификатору. */
    @GET("api/collections/products/records/{id}")
    suspend fun getProduct(@Path("id") id: String): Product

    // ---------- Корзина ----------

    /** Список позиций корзины. Параметр [expand] со значением `product` подставляет данные товара. */
    @GET("api/collections/cart_items/records")
    suspend fun listCartItems(
        @Query("page") page: Int,
        @Query("perPage") perPage: Int,
        @Query("expand") expand: String?
    ): ListResponse<CartItem>

    /** Добавление позиции в корзину. */
    @POST("api/collections/cart_items/records")
    suspend fun addCartItem(@Body body: CartItemCreate): CartItem

    /** Изменение количества в позиции корзины. */
    @PATCH("api/collections/cart_items/records/{id}")
    suspend fun updateCartItem(@Path("id") id: String, @Body body: CartItemUpdate): CartItem

    /** Удаление позиции из корзины (сервер отвечает пустым ответом 204). */
    @DELETE("api/collections/cart_items/records/{id}")
    suspend fun deleteCartItem(@Path("id") id: String)

    // ---------- Заказы ----------

    /** Список заказов. */
    @GET("api/collections/orders/records")
    suspend fun listOrders(
        @Query("page") page: Int,
        @Query("perPage") perPage: Int,
        @Query("sort") sort: String?
    ): ListResponse<Order>

    /** Создание заказа. */
    @POST("api/collections/orders/records")
    suspend fun createOrder(@Body body: OrderCreate): Order

    // ---------- Проекты ----------

    /** Список проектов. */
    @GET("api/collections/projects/records")
    suspend fun listProjects(
        @Query("page") page: Int,
        @Query("perPage") perPage: Int,
        @Query("sort") sort: String?
    ): ListResponse<Project>

    /** Создание проекта. Тело запроса `multipart/form-data`: текстовые поля и файл `image`. */
    @Multipart
    @POST("api/collections/projects/records")
    suspend fun createProject(@Part parts: List<MultipartBody.Part>): Project

    /** Получение проекта по идентификатору. */
    @GET("api/collections/projects/records/{id}")
    suspend fun getProject(@Path("id") id: String): Project
}