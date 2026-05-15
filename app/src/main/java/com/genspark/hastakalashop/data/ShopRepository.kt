package com.genspark.hastakalashop.data

import androidx.room.withTransaction
import kotlinx.coroutines.flow.Flow

class ShopRepository(
    private val database: AppDatabase
) {
    private val productDao = database.productDao()
    private val saleDao = database.saleDao()

    fun observeProducts(): Flow<List<ProductEntity>> = productDao.observeProducts()
    fun observeLowStockProducts(): Flow<List<ProductEntity>> = productDao.observeLowStockProducts()
    fun observeVariantSales(): Flow<List<VariantSalesStat>> = saleDao.observeVariantSales()
    fun observeCategorySales(): Flow<List<CategorySalesStat>> = saleDao.observeCategorySales()

    fun observeIncomeByRange(startTime: Long, endTime: Long): Flow<List<DailyIncome>> =
        saleDao.observeIncomeByRange(startTime, endTime)

    fun observeIncomeTotal(startTime: Long, endTime: Long): Flow<Double> =
        saleDao.observeIncomeTotal(startTime, endTime)

    suspend fun saveSale(productId: Int, quantity: Int) {
        database.withTransaction {
            val product = productDao.getProductById(productId) ?: return@withTransaction
            val total = product.price * quantity
            saleDao.insert(
                SaleEntity(
                    productId = product.id,
                    productNameSnapshot = product.name,
                    categorySnapshot = product.category,
                    colorVariantSnapshot = product.colorVariant,
                    quantity = quantity,
                    unitPrice = product.price,
                    totalPrice = total
                )
            )
            val updatedStock = (product.stockQty - quantity).coerceAtLeast(0)
            productDao.updateStock(product.id, updatedStock)
        }
    }

    suspend fun upsertProduct(product: ProductEntity) {
        if (product.id == 0) {
            productDao.insert(product)
        } else {
            productDao.update(product)
        }
    }

    suspend fun archiveProduct(productId: Int) {
        productDao.archive(productId)
    }

    suspend fun getProduct(productId: Int): ProductEntity? = productDao.getProductById(productId)

    suspend fun exportSales(startTime: Long, endTime: Long): List<SaleEntity> =
        saleDao.getSalesForRange(startTime, endTime)

    suspend fun seedSampleProducts() {
        if (productDao.countProducts() > 0) return
        productDao.insertAll(
            listOf(
                ProductEntity(name = "Banana Fiber Bag", category = "Bags", colorVariant = "Red", price = 450.0, stockQty = 12, lowStockThreshold = 3),
                ProductEntity(name = "Banana Fiber Bag", category = "Bags", colorVariant = "Blue", price = 450.0, stockQty = 4, lowStockThreshold = 3),
                ProductEntity(name = "Handmade Keychain", category = "Keychains", colorVariant = "Yellow", price = 120.0, stockQty = 20, lowStockThreshold = 5),
                ProductEntity(name = "Decorative Basket", category = "Decor", colorVariant = "Natural", price = 650.0, stockQty = 6, lowStockThreshold = 2),
                ProductEntity(name = "Wall Hanging", category = "Decor", colorVariant = "Green", price = 380.0, stockQty = 8, lowStockThreshold = 2)
            )
        )
    }
}
