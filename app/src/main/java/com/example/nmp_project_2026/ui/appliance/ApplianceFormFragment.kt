package com.example.nmp_project_2026.ui.appliance

import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.nmp_project_2026.R
import com.example.nmp_project_2026.data.model.Appliance
import com.example.nmp_project_2026.databinding.FragmentApplianceFormBinding
import com.example.nmp_project_2026.databinding.FragmentDaftarPeralatanBinding

class ApplianceFormFragment : Fragment() {

    private var _binding: FragmentApplianceFormBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: ApplianceViewModel

    private val args: ApplianceFormFragmentArgs by navArgs()
    private var editingAppliance: Appliance? = null

    // kategori untuk dropdown
    private val categories = listOf(
        "Dapur",
        "Ruangan",
        "Lainnya"
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentApplianceFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupCategorySpinner()
        viewModel = ApplianceViewModel()

        editingAppliance = args.appliance
        editingAppliance?.let { setupEditMode(it) }

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnSave.setOnClickListener {
            try {
                createAppliance()
                clearForm()

                Toast.makeText(requireContext(), "success", Toast.LENGTH_SHORT).show()

                if (editingAppliance != null){
                    findNavController().navigateUp()
                }
            } catch (e: Exception) {
                Log.e("API_ERROR", "Gagal menyimpan: ${e.message}", e)
                Toast.makeText(requireContext(), "fail", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnDelete.setOnClickListener {
            val current = editingAppliance ?: return@setOnClickListener
            AlertDialog.Builder(requireContext())
                .setTitle("Hapus Peralatan")
                .setMessage("Yakin ingin menghapus ${current.name}?")
                .setPositiveButton("Hapus") { _, _ ->
                    viewModel.deleteAppliance(current.id)
                    findNavController().navigateUp()
                }
                .setNegativeButton("Batal", null)
                .show()
        }

        viewModel.message.observe(viewLifecycleOwner) { msg ->
            if (!msg.isNullOrBlank()) {
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                viewModel.clearMessage()
            }
        }
    }

    // fungsi untuk memuat kategori di spinner
    private fun setupCategorySpinner() {
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            categories
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategory.adapter = adapter
    }

    // fungsi untuk membuat kategori
    private fun createAppliance() {
        val name = binding.etApplianceName.text.toString()
        val wattage = binding.etWattage.text.toString()
        val qty = binding.etQuantity.text.toString()
        val usageHourly = binding.etDailyHours.text.toString()
        val category = binding.spinnerCategory.selectedItem.toString()

        viewModel.addAppliance(userId = -1,name, wattage, qty, usageHourly, category)
    }

    // fungsi untuk clear form
    private fun clearForm() {
        binding.etApplianceName.text.clear()
        binding.etWattage.text.clear()
        binding.etQuantity.text.clear()
        binding.etDailyHours.text.clear()
        binding.spinnerCategory.setSelection(0)
    }

    private fun setupEditMode(appliance: Appliance) {
        binding.tvTitle.text = "Edit peralatan"
        binding.tvSubtitle.text = "Perbarui data perangkat elektronik"
        binding.btnSave.text = "Simpan perubahan"

        binding.cardApplianceSummary.visibility = View.VISIBLE
        binding.btnDelete.visibility = View.VISIBLE
        binding.tvSummaryInitials.text = appliance.name.trim().take(2).uppercase()
        binding.tvSummaryName.text = appliance.name
        binding.tvSummaryCategory.text = appliance.category

        binding.etApplianceName.setText(appliance.name)
        binding.etWattage.setText(
            if (appliance.power_watt % 1.0 == 0.0) appliance.power_watt.toInt().toString()
            else appliance.power_watt.toString()
        )
        binding.etQuantity.setText(appliance.unit_quantity.toString())
        binding.etDailyHours.setText(
            if (appliance.usage_per_hour % 1.0 == 0.0) appliance.usage_per_hour.toInt().toString()
            else appliance.usage_per_hour.toString()
        )

        val categoryIndex = categories.indexOfFirst { it.equals(appliance.category, ignoreCase = true) }
        if (categoryIndex >= 0) {
            binding.spinnerCategory.setSelection(categoryIndex)
        }
    }

    private fun updateAppliance(appliance: Appliance) {
        val name = binding.etApplianceName.text.toString()
        val wattage = binding.etWattage.text.toString()
        val qty = binding.etQuantity.text.toString()
        val usageHourly = binding.etDailyHours.text.toString()
        val category = binding.spinnerCategory.selectedItem.toString()

        viewModel.updateAppliance(
            id = appliance.id,
            userId = appliance.user_id,
            name = name,
            powerWatt = wattage,
            unitQuantity = qty,
            usagePerHour = usageHourly,
            category = category,
            isActive = appliance.is_active
        )
    }
}
