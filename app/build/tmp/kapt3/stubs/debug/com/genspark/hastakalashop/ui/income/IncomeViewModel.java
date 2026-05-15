package com.genspark.hastakalashop.ui.income;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J&\u0010\u0012\u001a\u00020\u00132\u001e\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000b\u0012\u0004\u0012\u00020\u00130\u0015J\u0006\u0010\u0017\u001a\u00020\u0007J\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0007R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/genspark/hastakalashop/ui/income/IncomeViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/genspark/hastakalashop/data/ShopRepository;", "(Lcom/genspark/hastakalashop/data/ShopRepository;)V", "filterLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/genspark/hastakalashop/ui/income/TimeFilter;", "kotlin.jvm.PlatformType", "incomeItems", "Landroidx/lifecycle/LiveData;", "", "Lcom/genspark/hastakalashop/data/DailyIncome;", "getIncomeItems", "()Landroidx/lifecycle/LiveData;", "incomeTotal", "", "getIncomeTotal", "exportSales", "", "onExported", "Lkotlin/Function2;", "Lcom/genspark/hastakalashop/data/SaleEntity;", "getCurrentFilter", "setFilter", "filter", "app_debug"})
public final class IncomeViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.genspark.hastakalashop.data.ShopRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.genspark.hastakalashop.ui.income.TimeFilter> filterLiveData = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.genspark.hastakalashop.data.DailyIncome>> incomeItems = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Double> incomeTotal = null;
    
    public IncomeViewModel(@org.jetbrains.annotations.NotNull()
    com.genspark.hastakalashop.data.ShopRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.genspark.hastakalashop.data.DailyIncome>> getIncomeItems() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Double> getIncomeTotal() {
        return null;
    }
    
    public final void setFilter(@org.jetbrains.annotations.NotNull()
    com.genspark.hastakalashop.ui.income.TimeFilter filter) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.genspark.hastakalashop.ui.income.TimeFilter getCurrentFilter() {
        return null;
    }
    
    public final void exportSales(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function2<? super com.genspark.hastakalashop.ui.income.TimeFilter, ? super java.util.List<com.genspark.hastakalashop.data.SaleEntity>, kotlin.Unit> onExported) {
    }
}