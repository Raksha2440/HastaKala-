package com.genspark.hastakalashop.ui.income

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.genspark.hastakalashop.HastaKalaApp
import com.genspark.hastakalashop.R
import com.genspark.hastakalashop.databinding.FragmentIncomeBinding
import com.genspark.hastakalashop.ui.AppViewModelFactory
import com.genspark.hastakalashop.ui.adapters.IncomeAdapter
import com.genspark.hastakalashop.util.CsvExporter
import java.util.Locale

class IncomeFragment : Fragment() {

    private var _binding: FragmentIncomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: IncomeViewModel by viewModels {
        AppViewModelFactory((requireActivity().application as HastaKalaApp).repository)
    }

    private val incomeAdapter = IncomeAdapter()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentIncomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerIncome.adapter = incomeAdapter
        binding.chipWeek.isChecked = true

        binding.chipGroup.setOnCheckedStateChangeListener { _, checkedIds ->
            when (checkedIds.firstOrNull()) {
                R.id.chipWeek -> viewModel.setFilter(TimeFilter.WEEK)
                R.id.chipMonth -> viewModel.setFilter(TimeFilter.MONTH)
            }
        }

        viewModel.incomeItems.observe(viewLifecycleOwner) { items ->
            incomeAdapter.submitList(items)
            binding.emptyIncome.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        }

        viewModel.incomeTotal.observe(viewLifecycleOwner) { total ->
            binding.textIncomeTotal.text = "₹${String.format(Locale.US, "%.0f", total)}"
        }

        binding.buttonExport.setOnClickListener {
            viewModel.exportSales { filter, sales ->
                val uri = CsvExporter.exportSales(requireContext(), filter.name.lowercase(Locale.US), sales)
                CsvExporter.shareCsv(requireContext(), uri)
                Toast.makeText(requireContext(), "CSV ready to share", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
