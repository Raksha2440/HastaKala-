package com.genspark.hastakalashop.ui.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.genspark.hastakalashop.data.CategorySalesStat
import com.genspark.hastakalashop.data.ShopRepository
import com.genspark.hastakalashop.data.VariantSalesStat

class DashboardViewModel(
    repository: ShopRepository
) : ViewModel() {
    val variantSales: LiveData<List<VariantSalesStat>> = repository.observeVariantSales().asLiveData()
    val categorySales: LiveData<List<CategorySalesStat>> = repository.observeCategorySales().asLiveData()
}
