package com.genspark.hastakalashop.ui.catalog

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.genspark.hastakalashop.data.ProductEntity
import com.genspark.hastakalashop.data.ShopRepository
import kotlinx.coroutines.launch

class CatalogViewModel(
    private val repository: ShopRepository
) : ViewModel() {

    val products: LiveData<List<ProductEntity>> = repository.observeProducts().asLiveData()

    fun saveProduct(product: ProductEntity, onDone: () -> Unit) {
        viewModelScope.launch {
            repository.upsertProduct(product)
            onDone()
        }
    }

    fun archive(product: ProductEntity, onDone: () -> Unit) {
        viewModelScope.launch {
            repository.archiveProduct(product.id)
            onDone()
        }
    }
}
