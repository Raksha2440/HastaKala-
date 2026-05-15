package com.genspark.hastakalashop.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Query("SELECT * FROM products WHERE isArchived = 0 ORDER BY category, name, colorVariant")
    fun observeProducts(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE isArchived = 0 AND stockQty <= lowStockThreshold ORDER BY stockQty ASC")
    fun observeLowStockProducts(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE id = :productId LIMIT 1")
    suspend fun getProductById(productId: Int): ProductEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: ProductEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(products: List<ProductEntity>)

    @Update
    suspend fun update(product: ProductEntity)

    @Query("UPDATE products SET stockQty = :newStock WHERE id = :productId")
    suspend fun updateStock(productId: Int, newStock: Int)

    @Query("UPDATE products SET isArchived = 1 WHERE id = :productId")
    suspend fun archive(productId: Int)

    @Query("SELECT COUNT(*) FROM products")
    suspend fun countProducts(): Int
}

@Dao
interface SaleDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(sale: SaleEntity)

    @Query(
        """
        SELECT colorVariantSnapshot AS label, SUM(quantity) AS totalQty, SUM(totalPrice) AS totalRevenue
        FROM sales
        GROUP BY colorVariantSnapshot
        ORDER BY totalQty DESC
        """
    )
    fun observeVariantSales(): Flow<List<VariantSalesStat>>

    @Query(
        """
        SELECT categorySnapshot AS label, SUM(quantity) AS totalQty
        FROM sales
        GROUP BY categorySnapshot
        ORDER BY totalQty DESC
        """
    )
    fun observeCategorySales(): Flow<List<CategorySalesStat>>

    @Query(
        """
        SELECT strftime('%d %b', soldAt / 1000, 'unixepoch', 'localtime') AS dayLabel,
               SUM(totalPrice) AS totalAmount
        FROM sales
        WHERE soldAt BETWEEN :startTime AND :endTime
        GROUP BY strftime('%Y-%m-%d', soldAt / 1000, 'unixepoch', 'localtime')
        ORDER BY MIN(soldAt) DESC
        """
    )
    fun observeIncomeByRange(startTime: Long, endTime: Long): Flow<List<DailyIncome>>

    @Query("SELECT COALESCE(SUM(totalPrice), 0) FROM sales WHERE soldAt BETWEEN :startTime AND :endTime")
    fun observeIncomeTotal(startTime: Long, endTime: Long): Flow<Double>

    @Query(
        """
        SELECT * FROM sales
        WHERE soldAt BETWEEN :startTime AND :endTime
        ORDER BY soldAt DESC
        """
    )
    suspend fun getSalesForRange(startTime: Long, endTime: Long): List<SaleEntity>
}
