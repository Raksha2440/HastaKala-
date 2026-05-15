package com.genspark.hastakalashop.ui.sale

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.lifecycleScope
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.genspark.hastakalashop.HastaKalaApp
import com.genspark.hastakalashop.data.ProductEntity
import com.genspark.hastakalashop.databinding.BottomSheetAddSaleBinding
import com.genspark.hastakalashop.util.SpeechSaleParser
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.Locale

class AddSaleBottomSheet : BottomSheetDialogFragment() {

    private var _binding: BottomSheetAddSaleBinding? = null
    private val binding get() = _binding!!

    private val repository by lazy { (requireActivity().application as HastaKalaApp).repository }

    private var allProducts: List<ProductEntity> = emptyList()
    private var currentVariantProducts: List<ProductEntity> = emptyList()

    private val voiceLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val text = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull().orEmpty()
            binding.textVoiceResult.text = text
            prefillFromVoice(text)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BottomSheetAddSaleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        fetchProducts()

        binding.buttonVoice.setOnClickListener {
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
                putExtra(RecognizerIntent.EXTRA_PROMPT, "Say product, color and quantity")
            }
            voiceLauncher.launch(intent)
        }

        binding.spinnerCategory.setOnItemSelectedListener(SimpleItemSelectedListener { position ->
            val category = binding.spinnerCategory.getItemAtPosition(position).toString()
            updateProductSpinner(category)
        })

        binding.spinnerProduct.setOnItemSelectedListener(SimpleItemSelectedListener { position ->
            currentVariantProducts.getOrNull(position)?.let { product ->
                binding.textPrice.text = "₹${product.price.toInt()}"
                binding.textStock.text = product.stockQty.toString()
            }
        })

        binding.buttonSaveSale.setOnClickListener {
            val qty = binding.editQuantity.text.toString().toIntOrNull() ?: 1
            val selectedProduct = currentVariantProducts.getOrNull(binding.spinnerProduct.selectedItemPosition)
            if (selectedProduct == null) {
                Toast.makeText(requireContext(), "Add a product first", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            lifecycleScope.launch {
                repository.saveSale(selectedProduct.id, qty)
                Toast.makeText(requireContext(), "Sale logged successfully", Toast.LENGTH_SHORT).show()
                dismiss()
            }
        }
    }

    private fun fetchProducts() {
        lifecycleScope.launch {
            allProducts = repository.observeProducts().first()
            val categories = allProducts.map { it.category }.distinct()
            binding.spinnerCategory.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, categories)
            if (categories.isNotEmpty()) {
                updateProductSpinner(categories.first())
            }
        }
    }

    private fun updateProductSpinner(category: String) {
        currentVariantProducts = allProducts.filter { it.category == category }
        val productLabels = currentVariantProducts.map { "${it.name} • ${it.colorVariant}" }
        binding.spinnerProduct.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, productLabels)
        currentVariantProducts.firstOrNull()?.let {
            binding.textPrice.text = "₹${it.price.toInt()}"
            binding.textStock.text = it.stockQty.toString()
        }
    }

    private fun prefillFromVoice(text: String) {
        val parsed = SpeechSaleParser.parse(text, allProducts) ?: return
        val categories = allProducts.map { it.category }.distinct()
        val categoryIndex = categories.indexOf(parsed.category)
        if (categoryIndex >= 0) binding.spinnerCategory.setSelection(categoryIndex)
        updateProductSpinner(parsed.category)
        val productIndex = currentVariantProducts.indexOfFirst { it.id == parsed.product.id }
        if (productIndex >= 0) binding.spinnerProduct.setSelection(productIndex)
        binding.editQuantity.setText(parsed.quantity.toString())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "AddSaleBottomSheet"
    }
}
