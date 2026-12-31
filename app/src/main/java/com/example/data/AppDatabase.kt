package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey val id: String,
    val name: String,
    val sku: String,
    val category: String,
    val cost: Double,
    val price: Double,
    val unlimited: Boolean,
    val stock: Int,
    val photoPath: String,
    val createdAt: Long
)

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey val id: String,
    val invoiceNo: String,
    val createdAtIso: String,
    val createdAtMillis: Long,
    val cashier: String,
    val customer: String,
    val method: String,
    val itemsJson: String,
    val subtotal: Double,
    val discount: Double,
    val total: Double,
    val costTotal: Double,
    val paid: Double,
    val change: Double
)

@Entity(tableName = "store_profile")
data class StoreProfileEntity(
    @PrimaryKey val id: Int = 1,
    val storeName: String = "",
    val address: String = "",
    val phone: String = "",
    val cashierName: String = "Admin",
    val lang: String = "id",
    val currency: String = "IDR",
    val paperWidth: String = "58",
    val showSku: Boolean = false,
    val logoPath: String = "",
    val logoOriginalPath: String = "",
    val logoBgRemoved: Boolean = false,
    val showLogo: Boolean = false,
    val logoSize: Int = 56,
    val logoGrayscale: Boolean = true,
    val codeMode: String = "none",
    val showHeaderNote: Boolean = false,
    val headerNote: String = "",
    val showFooterNote: Boolean = false,
    val footerNote: String = "",
    val autoCut: Boolean = false,
    val pmCash: Boolean = true,
    val pmQris: Boolean = false,
    val pmTransfer: Boolean = false,
    val pmDebit: Boolean = false,
    val qrisPayload: String = "",
    val qrisMerchantName: String = "",
    val qrisMerchantCity: String = "",
    val qrisNmid: String = "",
    val qrisDynamicEnabled: Boolean = true,
    val bankName: String = "",
    val bankAccountNo: String = "",
    val bankHolder: String = ""
)

@Dao
interface ProductDao {
    @Query("SELECT * FROM products ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products ORDER BY createdAt DESC")
    suspend fun getAll(): List<ProductEntity>

    @Query("SELECT * FROM products WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): ProductEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: ProductEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(entities: List<ProductEntity>)

    @Query("DELETE FROM products WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM products")
    suspend fun clearAll()
}

@Dao
interface TransactionDao {
    @Query("SELECT * FROM transactions ORDER BY createdAtMillis DESC")
    fun observeAll(): Flow<List<TransactionEntity>>

    @Query("SELECT * FROM transactions ORDER BY createdAtMillis DESC")
    suspend fun getAll(): List<TransactionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: TransactionEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(entities: List<TransactionEntity>)

    @Query("DELETE FROM transactions WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM transactions")
    suspend fun clearAll()
}

@Dao
interface ProfileDao {
    @Query("SELECT * FROM store_profile WHERE id = 1 LIMIT 1")
    fun observe(): Flow<StoreProfileEntity?>

    @Query("SELECT * FROM store_profile WHERE id = 1 LIMIT 1")
    suspend fun get(): StoreProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: StoreProfileEntity)
}

@Database(
    entities = [ProductEntity::class, TransactionEntity::class, StoreProfileEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun transactionDao(): TransactionDao
    abstract fun profileDao(): ProfileDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kasircore.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
