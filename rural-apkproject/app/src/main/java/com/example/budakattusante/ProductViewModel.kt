package com.example.budakattusante

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProductViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    private val productDao = db.productDao()
    private val cartDao = db.cartDao()
    private val orderDao = db.orderDao()

    val allProducts: StateFlow<List<ProductEntity>> = productDao.getAllProducts()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val categories: StateFlow<List<String>> = productDao.getAllCategories()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val cartItems: StateFlow<List<CartItem>> = cartDao.getCartItems()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val totalOrders: StateFlow<Int?> = orderDao.getTotalOrders()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    val totalRevenue: StateFlow<Int?> = orderDao.getTotalRevenue()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    init {
        // Populate database with sample data if it's outdated or empty
        viewModelScope.launch {
            val currentProducts = productDao.getAllProducts().first()
            if (currentProducts.size < sampleProducts.size) {
                val entities = sampleProducts.map {
                    ProductEntity(
                        id = it.id,
                        name = it.name,
                        price = it.price,
                        msp = it.msp,
                        category = it.category,
                        season = it.season,
                        imageUrl = it.imageUrl,
                        description = it.description,
                        familySupplier = it.familySupplier
                    )
                }
                productDao.insertAll(entities)
            }
        }
    }

    fun addToCart(product: ProductEntity) {
        viewModelScope.launch {
            val existingItem = cartDao.getCartItemByProductId(product.id)
            if (existingItem != null) {
                cartDao.addToCart(existingItem.copy(quantity = existingItem.quantity + 1))
            } else {
                cartDao.addToCart(
                    CartItem(
                        productId = product.id,
                        name = product.name,
                        price = product.price,
                        imageUrl = product.imageUrl
                    )
                )
            }
        }
    }

    fun removeFromCart(cartItem: CartItem) {
        viewModelScope.launch {
            cartDao.removeFromCart(cartItem)
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartDao.clearCart()
        }
    }

    fun placeOrder(items: List<CartItem>) {
        viewModelScope.launch {
            items.forEach { item ->
                val product = productDao.getProductById(item.productId)
                if (product != null) {
                    val totalPrice = (item.price.filter { it.isDigit() }.toIntOrNull() ?: 0) * item.quantity
                    val order = OrderEntity(
                        productId = item.productId,
                        productName = item.name,
                        quantity = item.quantity,
                        totalPrice = "₹$totalPrice",
                        orderDate = java.time.LocalDate.now().toString(),
                        status = "Pending"
                    )
                    orderDao.insertOrder(order)
                }
            }
        }
    }
}
