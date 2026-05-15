package com.genspark.hastakalashop.ui.catalog

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.genspark.hastakalashop.HastaKalaApp
import com.genspark.hastakalashop.R
import com.genspark.hastakalashop.data.ProductEntity
import com.genspark.hastakalashop.databinding.DialogAddEditProductBinding
import com.genspark.hastakalashop.databinding.FragmentCatalogBinding
import com.genspark.hastakalashop.ui.AppViewModelFactory
import com.genspark.hastakalashop.ui.adapters.ProductAdapter

class CatalogFragment : Fragment() {

    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CatalogViewModel by viewModels {
        AppViewModelFactory((requireActivity().application as HastaKalaApp).repository)
    }

    private val productAdapter = ProductAdapter(
        onEdit = { showProductDialog(it) },
        onArchive = { product ->
            viewModel.archive(product) {
                Toast.makeText(requireContext(), "Product archived", Toast.LENGTH_SHORT).show()
            }
        }
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCatalogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerProducts.adapter = productAdapter

        binding.fabAddProduct.setOnClickListener { showProductDialog(null) }

        viewModel.products.observe(viewLifecycleOwner) { products ->
            productAdapter.submitList(products)
            binding.emptyCatalog.visibility =
                if (products.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun showProductDialog(product: ProductEntity?) {
        val dialogBinding = DialogAddEditProductBinding.inflate(layoutInflater)
        val editing = product != null

        // ✅ FIXED NULL SAFETY
        if (editing) {
            product?.let {
                dialogBinding.editName.setText(it.name)
                dialogBinding.editCategory.setText(it.category)
                dialogBinding.editColor.setText(it.colorVariant)
                dialogBinding.editPrice.setText(it.price.toString())
                dialogBinding.editStock.setText(it.stockQty.toString())
                dialogBinding.editThreshold.setText(it.lowStockThreshold.toString())
            }
        }

        MaterialAlertDialogBuilder(requireContext())
            .setTitle(if (editing) R.string.edit_product else R.string.add_product)
            .setView(dialogBinding.root)
            .setPositiveButton(R.string.save, null)
            .setNegativeButton(R.string.cancel, null)
            .show().apply {

                getButton(androidx.appcompat.app.AlertDialog.BUTTON_POSITIVE)
                    .setOnClickListener {

                        val name = dialogBinding.editName.text.toString().trim()
                        val category = dialogBinding.editCategory.text.toString().trim()
                        val color = dialogBinding.editColor.text.toString().trim()
                        val price = dialogBinding.editPrice.text.toString().toDoubleOrNull()
                        val stock = dialogBinding.editStock.text.toString().toIntOrNull()
                        val threshold =
                            dialogBinding.editThreshold.text.toString().toIntOrNull() ?: 2

                        if (name.isBlank() || category.isBlank() || color.isBlank()
                            || price == null || stock == null
                        ) {
                            Toast.makeText(
                                requireContext(),
                                "Please fill all fields correctly",
                                Toast.LENGTH_SHORT
                            ).show()
                            return@setOnClickListener
                        }

                        val updated = ProductEntity(
                            id = product?.id ?: 0,
                            name = name,
                            category = category,
                            colorVariant = color,
                            price = price,
                            stockQty = stock,
                            lowStockThreshold = threshold,
                            isArchived = false
                        )

                        viewModel.saveProduct(updated) {
                            Toast.makeText(
                                requireContext(),
                                "Product saved",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        dismiss()
                    }
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}