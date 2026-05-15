package com.genspark.hastakalashop.ui.dashboard;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00a8\u0006\u000e"}, d2 = {"Lcom/genspark/hastakalashop/ui/dashboard/DashboardViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/genspark/hastakalashop/data/ShopRepository;", "(Lcom/genspark/hastakalashop/data/ShopRepository;)V", "categorySales", "Landroidx/lifecycle/LiveData;", "", "Lcom/genspark/hastakalashop/data/CategorySalesStat;", "getCategorySales", "()Landroidx/lifecycle/LiveData;", "variantSales", "Lcom/genspark/hastakalashop/data/VariantSalesStat;", "getVariantSales", "app_debug"})
public final class DashboardViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.genspark.hastakalashop.data.VariantSalesStat>> variantSales = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.genspark.hastakalashop.data.CategorySalesStat>> categorySales = null;
    
    public DashboardViewModel(@org.jetbrains.annotations.NotNull()
    com.genspark.hastakalashop.data.ShopRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.genspark.hastakalashop.data.VariantSalesStat>> getVariantSales() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.genspark.hastakalashop.data.CategorySalesStat>> getCategorySales() {
        return null;
    }
}