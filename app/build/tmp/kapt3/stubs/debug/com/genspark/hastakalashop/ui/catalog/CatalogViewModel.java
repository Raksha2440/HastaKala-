package com.genspark.hastakalashop.ui.catalog;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000fJ\u001c\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000fR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2 = {"Lcom/genspark/hastakalashop/ui/catalog/CatalogViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/genspark/hastakalashop/data/ShopRepository;", "(Lcom/genspark/hastakalashop/data/ShopRepository;)V", "products", "Landroidx/lifecycle/LiveData;", "", "Lcom/genspark/hastakalashop/data/ProductEntity;", "getProducts", "()Landroidx/lifecycle/LiveData;", "archive", "", "product", "onDone", "Lkotlin/Function0;", "saveProduct", "app_debug"})
public final class CatalogViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.genspark.hastakalashop.data.ShopRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.genspark.hastakalashop.data.ProductEntity>> products = null;
    
    public CatalogViewModel(@org.jetbrains.annotations.NotNull()
    com.genspark.hastakalashop.data.ShopRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.genspark.hastakalashop.data.ProductEntity>> getProducts() {
        return null;
    }
    
    public final void saveProduct(@org.jetbrains.annotations.NotNull()
    com.genspark.hastakalashop.data.ProductEntity product, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
    }
    
    public final void archive(@org.jetbrains.annotations.NotNull()
    com.genspark.hastakalashop.data.ProductEntity product, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
    }
}