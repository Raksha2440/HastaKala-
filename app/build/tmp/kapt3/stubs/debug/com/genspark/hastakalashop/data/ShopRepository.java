package com.genspark.hastakalashop.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u000f0\u0018J\"\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u000f0\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000f0\u0018J\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000f0\u0018J\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u000f0\u0018J\u001e\u0010\"\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010$J\u000e\u0010%\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010&J\u0016\u0010\'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006*"}, d2 = {"Lcom/genspark/hastakalashop/data/ShopRepository;", "", "database", "Lcom/genspark/hastakalashop/data/AppDatabase;", "(Lcom/genspark/hastakalashop/data/AppDatabase;)V", "productDao", "Lcom/genspark/hastakalashop/data/ProductDao;", "saleDao", "Lcom/genspark/hastakalashop/data/SaleDao;", "archiveProduct", "", "productId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exportSales", "", "Lcom/genspark/hastakalashop/data/SaleEntity;", "startTime", "", "endTime", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProduct", "Lcom/genspark/hastakalashop/data/ProductEntity;", "observeCategorySales", "Lkotlinx/coroutines/flow/Flow;", "Lcom/genspark/hastakalashop/data/CategorySalesStat;", "observeIncomeByRange", "Lcom/genspark/hastakalashop/data/DailyIncome;", "observeIncomeTotal", "", "observeLowStockProducts", "observeProducts", "observeVariantSales", "Lcom/genspark/hastakalashop/data/VariantSalesStat;", "saveSale", "quantity", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "seedSampleProducts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertProduct", "product", "(Lcom/genspark/hastakalashop/data/ProductEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ShopRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.genspark.hastakalashop.data.AppDatabase database = null;
    @org.jetbrains.annotations.NotNull()
    private final com.genspark.hastakalashop.data.ProductDao productDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.genspark.hastakalashop.data.SaleDao saleDao = null;
    
    public ShopRepository(@org.jetbrains.annotations.NotNull()
    com.genspark.hastakalashop.data.AppDatabase database) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.genspark.hastakalashop.data.ProductEntity>> observeProducts() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.genspark.hastakalashop.data.ProductEntity>> observeLowStockProducts() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.genspark.hastakalashop.data.VariantSalesStat>> observeVariantSales() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.genspark.hastakalashop.data.CategorySalesStat>> observeCategorySales() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.genspark.hastakalashop.data.DailyIncome>> observeIncomeByRange(long startTime, long endTime) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Double> observeIncomeTotal(long startTime, long endTime) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object saveSale(int productId, int quantity, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object upsertProduct(@org.jetbrains.annotations.NotNull()
    com.genspark.hastakalashop.data.ProductEntity product, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object archiveProduct(int productId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getProduct(int productId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.genspark.hastakalashop.data.ProductEntity> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object exportSales(long startTime, long endTime, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.genspark.hastakalashop.data.SaleEntity>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object seedSampleProducts(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}