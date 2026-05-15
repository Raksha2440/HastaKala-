package com.genspark.hastakalashop.ui.income

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import com.genspark.hastakalashop.data.DailyIncome
import com.genspark.hastakalashop.data.SaleEntity
import com.genspark.hastakalashop.data.ShopRepository
import com.genspark.hastakalashop.util.DateUtils
import kotlinx.coroutines.launch

class IncomeViewModel(
    private val repository: ShopRepository
) : ViewModel() {

    private val filterLiveData = MutableLiveData(TimeFilter.WEEK)

    val incomeItems: LiveData<List<DailyIncome>> = filterLiveData.switchMap { filter ->
        val range = DateUtils.rangeFor(filter)
        repository.observeIncomeByRange(range.first, range.second).asLiveData()
    }

    val incomeTotal: LiveData<Double> = filterLiveData.switchMap { filter ->
        val range = DateUtils.rangeFor(filter)
        repository.observeIncomeTotal(range.first, range.second).asLiveData()
    }

    fun setFilter(filter: TimeFilter) {
        filterLiveData.value = filter
    }

    fun getCurrentFilter(): TimeFilter = filterLiveData.value ?: TimeFilter.WEEK

    fun exportSales(onExported: (TimeFilter, List<SaleEntity>) -> Unit) {
        viewModelScope.launch {
            val filter = getCurrentFilter()
            val range = DateUtils.rangeFor(filter)
            onExported(filter, repository.exportSales(range.first, range.second))
        }
    }
}

enum class TimeFilter {
    WEEK,
    MONTH
}
