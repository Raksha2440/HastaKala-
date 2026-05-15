package com.genspark.hastakalashop.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u00a7@\u00a2\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00030\u000eH\'J$\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00030\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\'J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\'J\u0014\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00030\u000eH\'\u00a8\u0006\u0016"}, d2 = {"Lcom/genspark/hastakalashop/data/SaleDao;", "", "getSalesForRange", "", "Lcom/genspark/hastakalashop/data/SaleEntity;", "startTime", "", "endTime", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "", "sale", "(Lcom/genspark/hastakalashop/data/SaleEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeCategorySales", "Lkotlinx/coroutines/flow/Flow;", "Lcom/genspark/hastakalashop/data/CategorySalesStat;", "observeIncomeByRange", "Lcom/genspark/hastakalashop/data/DailyIncome;", "observeIncomeTotal", "", "observeVariantSales", "Lcom/genspark/hastakalashop/data/VariantSalesStat;", "app_debug"})
@androidx.room.Dao()
public abstract interface SaleDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.genspark.hastakalashop.data.SaleEntity sale, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "\n        SELECT colorVariantSnapshot AS label, SUM(quantity) AS totalQty, SUM(totalPrice) AS totalRevenue\n        FROM sales\n        GROUP BY colorVariantSnapshot\n        ORDER BY totalQty DESC\n        ")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.genspark.hastakalashop.data.VariantSalesStat>> observeVariantSales();
    
    @androidx.room.Query(value = "\n        SELECT categorySnapshot AS label, SUM(quantity) AS totalQty\n        FROM sales\n        GROUP BY categorySnapshot\n        ORDER BY totalQty DESC\n        ")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.genspark.hastakalashop.data.CategorySalesStat>> observeCategorySales();
    
    @androidx.room.Query(value = "\n        SELECT strftime(\'%d %b\', soldAt / 1000, \'unixepoch\', \'localtime\') AS dayLabel,\n               SUM(totalPrice) AS totalAmount\n        FROM sales\n        WHERE soldAt BETWEEN :startTime AND :endTime\n        GROUP BY strftime(\'%Y-%m-%d\', soldAt / 1000, \'unixepoch\', \'localtime\')\n        ORDER BY MIN(soldAt) DESC\n        ")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.genspark.hastakalashop.data.DailyIncome>> observeIncomeByRange(long startTime, long endTime);
    
    @androidx.room.Query(value = "SELECT COALESCE(SUM(totalPrice), 0) FROM sales WHERE soldAt BETWEEN :startTime AND :endTime")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Double> observeIncomeTotal(long startTime, long endTime);
    
    @androidx.room.Query(value = "\n        SELECT * FROM sales\n        WHERE soldAt BETWEEN :startTime AND :endTime\n        ORDER BY soldAt DESC\n        ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getSalesForRange(long startTime, long endTime, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.genspark.hastakalashop.data.SaleEntity>> $completion);
}