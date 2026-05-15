package com.genspark.hastakalashop.ui.dashboard

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.github.mikephil.charting.components.AxisBase
import com.github.mikephil.charting.components.Description
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.github.mikephil.charting.utils.ColorTemplate
import com.genspark.hastakalashop.HastaKalaApp
import com.genspark.hastakalashop.databinding.FragmentDashboardBinding
import com.genspark.hastakalashop.ui.AppViewModelFactory
import java.util.Locale

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DashboardViewModel by viewModels {
        AppViewModelFactory((requireActivity().application as HastaKalaApp).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupCharts()

        viewModel.variantSales.observe(viewLifecycleOwner) { stats ->
            val entries = stats.map { PieEntry(it.totalQty.toFloat(), it.label) }
            val dataSet = PieDataSet(entries, "Best Seller Split").apply {
                colors = ColorTemplate.MATERIAL_COLORS.toList() + ColorTemplate.COLORFUL_COLORS.toList()
                valueTextColor = Color.WHITE
                valueTextSize = 12f
                sliceSpace = 2f
            }
            binding.pieChart.data = PieData(dataSet)
            binding.pieChart.centerText = if (entries.isEmpty()) "No sales yet" else "Top Variants"
            binding.pieChart.invalidate()
            binding.textTopVariant.text = stats.firstOrNull()?.let {
                "${it.label} • ${it.totalQty} sold • ₹${String.format(Locale.US, "%.0f", it.totalRevenue)}"
            } ?: "Log a sale to see your bestseller."
        }

        viewModel.categorySales.observe(viewLifecycleOwner) { stats ->
            val labels = stats.map { it.label }
            val entries = stats.mapIndexed { index, item -> BarEntry(index.toFloat(), item.totalQty.toFloat()) }
            val dataSet = BarDataSet(entries, "Category Volume").apply {
                colors = ColorTemplate.JOYFUL_COLORS.toList()
                valueTextSize = 11f
            }
            binding.barChart.xAxis.valueFormatter = IndexAxisValueFormatter(labels)
            binding.barChart.data = BarData(dataSet)
            binding.barChart.invalidate()
        }
    }

    private fun setupCharts() {
        binding.pieChart.apply {
            description = Description().apply { text = "" }
            isDrawHoleEnabled = true
            setUsePercentValues(true)
            setEntryLabelColor(Color.DKGRAY)
            holeRadius = 42f
            setNoDataText("No sales data available")
            legend.isWordWrapEnabled = true
        }
        binding.barChart.apply {
            description = Description().apply { text = "" }
            axisRight.isEnabled = false
            xAxis.granularity = 1f
            xAxis.labelRotationAngle = -20f
            setFitBars(true)
            setNoDataText("No category trend yet")
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
