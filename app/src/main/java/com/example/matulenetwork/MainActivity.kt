package com.example.matulenetwork

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.network.MatuleNetwork
import com.example.network.model.CartItemCreate
import com.example.network.model.CartItem
import com.example.network.model.Gender
import com.example.network.model.ImageUpload
import com.example.network.model.ListResponse
import com.example.network.model.OrderCreate
import com.example.network.model.OrderItem
import com.example.network.model.ProductCategory
import com.example.network.model.ProjectAudience
import com.example.network.model.ProjectCategory
import com.example.network.model.ProjectCreate
import com.example.network.model.ProjectType
import com.example.network.model.UserCreate
import com.example.network.model.UserUpdate
import com.example.network.result.NetworkResult
import com.example.network.session.InMemoryTokenProvider
import kotlinx.coroutines.launch
import java.util.Base64

/** Адрес PocketBase для эмулятора Android (10.0.2.2 это компьютер, на котором запущен эмулятор). */
private const val BASE_URL = "http://127.0.0.1:8090"

/** Картинка 1x1 пиксель (PNG) в формате Base64: используется как тестовое фото проекта. */
private const val TINY_PNG =
    "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mNkYPhfDwAChwGA60e6kgAAAABJRU5ErkJggg=="

/** Проверочный экран для библиотеки сети. Не является частью итогового приложения. */
class MainActivity : ComponentActivity() {

    private val network = MatuleNetwork(
        baseUrl = BASE_URL,
        tokenProvider = InMemoryTokenProvider(),
        isDebug = true
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                CheckScreen(network)
            }
        }
    }
}

/**
 * Экран с кнопками по одной на каждый запрос библиотеки и журналом результатов.
 *
 * @param network Сетевая библиотека, которую проверяем.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CheckScreen(network: MatuleNetwork) {
    val scope = rememberCoroutineScope()
    val log = remember { mutableStateListOf<String>() }

    var email by remember { mutableStateOf("test1@mail.ru") }
    var password by remember { mutableStateOf("Passw0rd!2026") }
    var search by remember { mutableStateOf("") }

    // Идентификаторы, которые запоминаем между запросами
    var userId by remember { mutableStateOf("") }
    var productId by remember { mutableStateOf("") }
    var cartItemId by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(8.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Почта") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Пароль") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
        }
        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            label = { Text("Текст для поиска") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = "userId=$userId | productId=$productId | cartItemId=$cartItemId",
            style = MaterialTheme.typography.labelSmall
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                CheckButton("Регистрация") {
                    scope.launch {
                        log.report("Регистрация") {
                            network.auth.register(
                                UserCreate(
                                    email = email,
                                    password = password,
                                    passwordConfirm = password,
                                    firstName = "Иван",
                                    middleName = "Иванович",
                                    lastName = "Иванов",
                                    birthDate = "1991-02-28 00:00:00.000Z",
                                    gender = Gender.MALE
                                )
                            )
                        }
                    }
                }
                CheckButton("Вход") {
                    scope.launch {
                        log.report("Вход") { network.auth.login(email, password) }
                            ?.let { userId = it.record.id }
                    }
                }
                CheckButton("Вход (неверный пароль)") {
                    scope.launch {
                        log.report("Вход с неверным паролем") { network.auth.login(email, "wrong") }
                    }
                }
                CheckButton("Профиль") {
                    scope.launch { log.report("Профиль") { network.users.getProfile(userId) } }
                }
                CheckButton("Изменить профиль") {
                    scope.launch {
                        log.report("Изменение профиля") {
                            network.users.updateProfile(userId, UserUpdate(firstName = "Пётр"))
                        }
                    }
                }
                CheckButton("Акции") {
                    scope.launch { log.report("Акции") { network.promotions.getPromotions() } }
                }
                CheckButton("Каталог") {
                    scope.launch {
                        log.report("Каталог") { network.products.getProducts() }
                            ?.let { productId = it.items.firstOrNull()?.id.orEmpty() }
                    }
                }
                CheckButton("Каталог: мужчинам") {
                    scope.launch {
                        log.report("Каталог (мужчинам)") {
                            network.products.getProducts(category = ProductCategory.MEN)
                        }
                    }
                }
                CheckButton("Поиск") {
                    scope.launch {
                        log.report("Поиск «$search»") { network.products.searchProducts(search) }
                    }
                }
                CheckButton("Описание товара") {
                    scope.launch { log.report("Товар") { network.products.getProduct(productId) } }
                }
                CheckButton("В корзину") {
                    scope.launch {
                        log.report("Добавление в корзину") {
                            network.cart.addToCart(CartItemCreate(userId, productId, 1))
                        }?.let { cartItemId = it.id }
                    }
                }
                CheckButton("Корзина") {
                    scope.launch {
                        log.report("Корзина") { network.cart.getCart() }
                            ?.let { cartItemId = it.items.firstOrNull()?.id.orEmpty() }
                    }
                }
                CheckButton("Корзина: количество 3") {
                    scope.launch {
                        log.report("Изменение корзины") { network.cart.updateCartItem(cartItemId, 3) }
                    }
                }
                CheckButton("Удалить из корзины") {
                    scope.launch {
                        log.report("Удаление из корзины") { network.cart.removeCartItem(cartItemId) }
                    }
                }
                CheckButton("Оформить заказ") {
                    scope.launch { checkout(network, log, userId) }
                }
                CheckButton("Мои заказы") {
                    scope.launch { log.report("Заказы") { network.orders.getOrders() } }
                }
                CheckButton("Проекты") {
                    scope.launch {
                        log.report("Проекты") { network.projects.getProjects() }
                            ?.items?.firstOrNull()?.let {
                                log.add(
                                    0,
                                    "Адрес фото: " + network.files.getFileUrl(it.collectionId, it.id, it.image)
                                )
                            }
                    }
                }
                CheckButton("Создать проект") {
                    scope.launch {
                        log.report("Создание проекта") {
                            network.projects.createProject(
                                ProjectCreate(
                                    user = userId,
                                    type = ProjectType.SWEATER,
                                    title = "Тестовый свитер",
                                    startDate = "2026-11-26 00:00:00.000Z",
                                    endDate = "2026-12-26 00:00:00.000Z",
                                    audience = ProjectAudience.WOMEN,
                                    source = "https://example.com",
                                    category = ProjectCategory.CLOTHES,
                                    image = ImageUpload(
                                        fileName = "test.png",
                                        mimeType = "image/png",
                                        bytes = Base64.getDecoder().decode(TINY_PNG)
                                    )
                                )
                            )
                        }
                    }
                }
                CheckButton("Выход") {
                    network.auth.logout()
                    userId = ""
                    log.add(0, "✅ Выход: токен удалён на клиенте")
                }
            }
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(log) { line ->
                Text(text = line, style = MaterialTheme.typography.bodySmall)
                HorizontalDivider()
            }
        }
    }
}

/** Кнопка проверки одного запроса. */
@Composable
private fun CheckButton(text: String, onClick: () -> Unit) {
    Button(onClick = onClick) {
        Text(text, style = MaterialTheme.typography.labelMedium)
    }
}

/**
 * Выполняет запрос и записывает результат в начало журнала: `✅` при успехе, `❌` при ошибке.
 *
 * @param title Название проверки.
 * @param call Запрос к библиотеке.
 * @return Данные при успехе или `null` при ошибке.
 */
private suspend fun <T> MutableList<String>.report(
    title: String,
    call: suspend () -> NetworkResult<T>
): T? = when (val result = call()) {
    is NetworkResult.Success -> {
        add(0, "✅ $title\n${result.data.toString().take(400)}")
        result.data
    }
    is NetworkResult.Failure -> {
        add(0, "❌ $title\n${result.error}")
        null
    }
}

/**
 * Оформление заказа из содержимого корзины: получаем корзину, создаём заказ
 * и удаляем позиции корзины (так требует спецификация: сервер корзину сам не очищает).
 */
private suspend fun checkout(network: MatuleNetwork, log: MutableList<String>, userId: String) {
    val cart: ListResponse<CartItem> =
        log.report("Корзина для заказа") { network.cart.getCart() } ?: return

    val items = cart.items.mapNotNull { item ->
        item.expand?.product?.let { OrderItem(it.id, it.title, it.price, item.count) }
    }
    val total = items.sumOf { it.price * it.count }

    val order = log.report("Оформление заказа") {
        network.orders.createOrder(OrderCreate(userId, total, items))
    }
    if (order != null) {
        cart.items.forEach { network.cart.removeCartItem(it.id) }
        log.add(0, "✅ Корзина очищена (${cart.items.size} поз.)")
    }
}