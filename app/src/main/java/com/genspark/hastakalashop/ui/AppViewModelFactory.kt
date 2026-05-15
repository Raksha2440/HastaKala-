package com.genspark.hastakalashop.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.genspark.hastakalashop.data.ShopRepository
import com.genspark.hastakalashop.ui.catalog.CatalogViewModel
import com.genspark.hastakalashop.ui.dashboard.DashboardViewModel
import com.genspark.hastakalashop.ui.home.HomeViewModel
import com.genspark.hastakalashop.ui.income.IncomeViewModel

class AppViewModelFactory(
    private val repository: ShopRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        return when {
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> HomeViewModel(repository) as T
            modelClass.isAssignableFrom(DashboardViewModel::class.java) -> DashboardViewModel(repository) as T
            modelClass.isAssignableFrom(IncomeViewModel::class.java) -> IncomeViewModel(repository) as T
            modelClass.isAssignableFrom(CatalogViewModel::class.java) -> CatalogViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
