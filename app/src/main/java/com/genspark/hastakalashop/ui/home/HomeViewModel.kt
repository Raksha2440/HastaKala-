package com.genspark.hastakalashop.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.genspark.hastakalashop.data.ProductEntity
import com.genspark.hastakalashop.data.ShopRepository
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: ShopRepository
) : ViewModel() {

    val products: LiveData<List<ProductEntity>> = repository.observeProducts().asLiveData()
    val lowStockProducts: LiveData<List<ProductEntity>> = repository.observeLowStockProducts().asLiveData()

    fun saveSale(productId: Int, quantity: Int, onDone: () -> Unit) {
        viewModelScope.launch {
            repository.saveSale(productId, quantity)
            onDone()
        }
    }
}
