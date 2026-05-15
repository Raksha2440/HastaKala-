package com.genspark.hastakalashop.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val category: String,
    val colorVariant: String,
    val price: Double,
    val stockQty: Int,
    val lowStockThreshold: Int = 2,
    val isArchived: Boolean = false
)

@Entity(tableName = "sales")
data class SaleEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val productId: Int,
    val productNameSnapshot: String,
    val categorySnapshot: String,
    val colorVariantSnapshot: String,
    val quantity: Int,
    val unitPrice: Double,
    val totalPrice: Double,
    val soldAt: Long = System.currentTimeMillis()
)

data class VariantSalesStat(
    val label: String,
    val totalQty: Int,
    val totalRevenue: Double
)

data class CategorySalesStat(
    val label: String,
    val totalQty: Int
)

data class DailyIncome(
    val dayLabel: String,
    val totalAmount: Double
)
