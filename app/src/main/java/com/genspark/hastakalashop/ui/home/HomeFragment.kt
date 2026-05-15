package com.genspark.hastakalashop.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.genspark.hastakalashop.HastaKalaApp
import com.genspark.hastakalashop.databinding.FragmentHomeBinding
import com.genspark.hastakalashop.ui.AppViewModelFactory
import com.genspark.hastakalashop.ui.adapters.LowStockAdapter
import com.genspark.hastakalashop.ui.sale.AddSaleBottomSheet

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels {
        AppViewModelFactory((requireActivity().application as HastaKalaApp).repository)
    }

    private val lowStockAdapter = LowStockAdapter()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerLowStock.adapter = lowStockAdapter

        binding.buttonNewSale.setOnClickListener {
            AddSaleBottomSheet().show(parentFragmentManager, AddSaleBottomSheet.TAG)
        }

        binding.fabNewSale.setOnClickListener {
            AddSaleBottomSheet().show(parentFragmentManager, AddSaleBottomSheet.TAG)
        }

        viewModel.products.observe(viewLifecycleOwner) { products ->
            binding.textProductCount.text = products.size.toString()
            binding.textAvailableUnits.text = products.sumOf { it.stockQty }.toString()
        }

        viewModel.lowStockProducts.observe(viewLifecycleOwner) { lowStockItems ->
            lowStockAdapter.submitList(lowStockItems)
            binding.textLowStockCount.text = lowStockItems.size.toString()
            binding.emptyLowStock.visibility = if (lowStockItems.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
