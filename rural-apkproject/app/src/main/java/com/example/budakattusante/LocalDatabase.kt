package com.example.budakattusante

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val price: String,
    val msp: String = "0", // Minimum Support Price
    val category: String = "Others",
    val season: String = "All Year",
    val imageUrl: String,
    val description: String,
    val quantity: Int = 0,
    val familySupplier: String = ""
)

@Entity(tableName = "cart_items")
data class CartItem(
    @PrimaryKey(autoGenerate = true) val cartId: Int = 0,
    val productId: Int,
    val name: String,
    val price: String,
    val imageUrl: String,
    val quantity: Int = 1
)

@Entity(tableName = "supply_tracking")
data class SupplyEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val productId: Int,
    val familyName: String,
    val quantitySupplied: Int,
    val supplyDate: String
)

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val productId: Int,
    val productName: String,
    val quantity: Int,
    val totalPrice: String,
    val orderDate: String,
    val status: String = "Pending"
)

@Dao
interface ProductDao {
    @Query("SELECT * FROM products")
    fun getAllProducts(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE category = :category")
    fun getProductsByCategory(category: String): Flow<List<ProductEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: ProductEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(products: List<ProductEntity>)

    @Delete
    suspend fun deleteProduct(product: ProductEntity)

    @Query("SELECT * FROM products WHERE id = :productId")
    suspend fun getProductById(productId: Int): ProductEntity?

    @Query("SELECT DISTINCT category FROM products")
    fun getAllCategories(): Flow<List<String>>
}

@Dao
interface SupplyDao {
    @Query("SELECT * FROM supply_tracking WHERE productId = :productId")
    fun getSupplyByProductId(productId: Int): Flow<List<SupplyEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSupply(supply: SupplyEntity)

    @Query("SELECT SUM(quantitySupplied) FROM supply_tracking WHERE familyName = :familyName")
    fun getTotalSupplyByFamily(familyName: String): Flow<Int?>
}

@Dao
interface OrderDao {
    @Query("SELECT * FROM orders ORDER BY orderDate DESC")
    fun getAllOrders(): Flow<List<OrderEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: OrderEntity)

    @Query("SELECT COUNT(*) FROM orders")
    fun getTotalOrders(): Flow<Int>

    @Query("SELECT SUM(CAST(REPLACE(totalPrice, '₹', '') AS INTEGER)) FROM orders")
    fun getTotalRevenue(): Flow<Int?>
}

@Dao
interface CartDao {
    @Query("SELECT * FROM cart_items")
    fun getCartItems(): Flow<List<CartItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToCart(cartItem: CartItem)

    @Delete
    suspend fun removeFromCart(cartItem: CartItem)

    @Query("DELETE FROM cart_items")
    suspend fun clearCart()

    @Query("SELECT * FROM cart_items WHERE productId = :productId")
    suspend fun getCartItemByProductId(productId: Int): CartItem?
}

@Database(entities = [ProductEntity::class, CartItem::class, SupplyEntity::class, OrderEntity::class], version = 5, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun cartDao(): CartDao
    abstract fun supplyDao(): SupplyDao
    abstract fun orderDao(): OrderDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "budakattu_sante_db"
                )
                .fallbackToDestructiveMigration() // Simplified for development
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
