package com.example.nmp_project_2026.ui.appliance

import android.app.AlertDialog
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nmp_project_2026.R
import com.example.nmp_project_2026.databinding.FragmentDaftarPeralatanBinding
import com.google.android.material.chip.Chip

class DaftarPeralatanFragment : Fragment() {

    private var _binding: FragmentDaftarPeralatanBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: ApplianceViewModel
    private lateinit var applianceAdapter: ApplianceAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentDaftarPeralatanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ApplianceViewModel()

        setupRecyclerView()
        observeViewModel()
        setupCategoryFilter()

        viewModel.loadAppliances()

        binding.fabAddAppliance.setOnClickListener {
            findNavController().navigate(DaftarPeralatanFragmentDirections.actionDaftarPeralatanFragmentToApplianceFormFragment())
        }
    }

    // function untuk setup recyclerview dan adapter
    private fun setupRecyclerView() {
        applianceAdapter = ApplianceAdapter()

        // fungsi untuk edit, fitur belum ada
        applianceAdapter.onEditClickListener = { appliance ->
            val action = DaftarPeralatanFragmentDirections
                .actionDaftarPeralatanFragmentToApplianceFormFragment(appliance)
            findNavController().navigate(action)
        }

        // fungsi untuk delete, fitur belum ada
        applianceAdapter.onDeleteClickListener = { appliance ->
            AlertDialog.Builder(requireContext())
                .setTitle("Hapus Peralatan")
                .setMessage("Yakin ingin menghapus ${appliance.name}?")
                .setPositiveButton("Hapus") { _, _ ->
//                    viewModel.deleteAppliance(appliance.id, currentUserId)
                    viewModel.deleteAppliance(appliance.id)
                }
                .setNegativeButton("Batal", null)
                .show()
        }

        // inisialisasi recyclerview
        binding.rvAppliances.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = applianceAdapter
        }
    }

    // fungsi untuk update terus recycleview ketika ada perubahan
    private fun observeViewModel() {
        viewModel.appliances.observe(viewLifecycleOwner) { list ->
            applianceAdapter.submitList(list.toList())
        }

        viewModel.message.observe(viewLifecycleOwner) { msg ->
            if (!msg.isNullOrBlank()) {
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                viewModel.clearMessage()
            }
        }
    }

    // fungsi setup filter berdasarkan kategori
    private fun setupCategoryFilter() {
        binding.chipGroupCategories.setOnCheckedStateChangeListener { _, checkedIds ->
            val checkedId = checkedIds.firstOrNull() ?: return@setOnCheckedStateChangeListener

            val category = when (checkedId) {
                R.id.chip_kitchen -> "Dapur"
                R.id.chip_living_room -> "Ruangan"
                R.id.chip_other -> "Lainnya"
                else -> "Semua"
            }

            updateChipStyles(checkedId)
            viewModel.filterByCategory(category)
        }
    }

    // fungsi untuk update warna chip ketika dipilih
    private fun updateChipStyles(checkedId: Int) {
        val chips = listOf(
            binding.chipAll,
            binding.chipKitchen,
            binding.chipLivingRoom,
            binding.chipOther
        )

        chips.forEach { chip: Chip ->
            val isSelected = chip.id == checkedId
            chip.chipBackgroundColor = ColorStateList.valueOf(
                Color.parseColor(if (isSelected) "#E7F4EC" else "#FFFFFF")
            )
            chip.chipStrokeColor = ColorStateList.valueOf(
                Color.parseColor(if (isSelected) "#087F5B" else "#DFE7E1")
            )
        }
    }
}
