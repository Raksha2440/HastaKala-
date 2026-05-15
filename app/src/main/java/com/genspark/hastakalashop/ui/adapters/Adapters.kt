package com.genspark.hastakalashop.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.genspark.hastakalashop.data.DailyIncome
import com.genspark.hastakalashop.data.ProductEntity
import com.genspark.hastakalashop.databinding.ItemIncomeBinding
import com.genspark.hastakalashop.databinding.ItemLowStockBinding
import com.genspark.hastakalashop.databinding.ItemProductBinding
import java.util.Locale

class LowStockAdapter : ListAdapter<ProductEntity, LowStockAdapter.LowStockViewHolder>(ProductDiff) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LowStockViewHolder {
        val binding = ItemLowStockBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return LowStockViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LowStockViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class LowStockViewHolder(private val binding: ItemLowStockBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ProductEntity) {
            binding.textName.text = "${item.name} • ${item.colorVariant}"
            binding.textDetails.text = "${item.stockQty} left • threshold ${item.lowStockThreshold}"
        }
    }
}

class IncomeAdapter : ListAdapter<DailyIncome, IncomeAdapter.IncomeViewHolder>(IncomeDiff) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IncomeViewHolder {
        val binding = ItemIncomeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return IncomeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: IncomeViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class IncomeViewHolder(private val binding: ItemIncomeBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: DailyIncome) {
            binding.textDay.text = item.dayLabel
            binding.textAmount.text = "₹${String.format(Locale.US, "%.0f", item.totalAmount)}"
        }
    }
}

class ProductAdapter(
    private val onEdit: (ProductEntity) -> Unit,
    private val onArchive: (ProductEntity) -> Unit
) : ListAdapter<ProductEntity, ProductAdapter.ProductViewHolder>(ProductDiff) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding, onEdit, onArchive)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ProductViewHolder(
        private val binding: ItemProductBinding,
        private val onEdit: (ProductEntity) -> Unit,
        private val onArchive: (ProductEntity) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ProductEntity) {
            binding.textName.text = item.name
            binding.textSubtitle.text = "${item.category} • ${item.colorVariant} • ₹${item.price.toInt()}"
            binding.textStock.text = "Stock ${item.stockQty}"
            binding.buttonEdit.setOnClickListener { onEdit(item) }
            binding.buttonArchive.setOnClickListener { onArchive(item) }
        }
    }
}

private object ProductDiff : DiffUtil.ItemCallback<ProductEntity>() {
    override fun areItemsTheSame(oldItem: ProductEntity, newItem: ProductEntity): Boolean = oldItem.id == newItem.id
    override fun areContentsTheSame(oldItem: ProductEntity, newItem: ProductEntity): Boolean = oldItem == newItem
}

private object IncomeDiff : DiffUtil.ItemCallback<DailyIncome>() {
    override fun areItemsTheSame(oldItem: DailyIncome, newItem: DailyIncome): Boolean =
        oldItem.dayLabel == newItem.dayLabel

    override fun areContentsTheSame(oldItem: DailyIncome, newItem: DailyIncome): Boolean = oldItem == newItem
}
