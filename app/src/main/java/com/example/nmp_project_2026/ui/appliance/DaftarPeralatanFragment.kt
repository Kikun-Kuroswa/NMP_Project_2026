package com.example.nmp_project_2026.ui.appliance

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nmp_project_2026.R
import com.example.nmp_project_2026.databinding.FragmentDaftarPeralatanBinding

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

        viewModel.loadAppliances()
    }

    // function untuk setup recyclerview dan adapter
    private fun setupRecyclerView() {
        applianceAdapter = ApplianceAdapter()

        // fungsi untuk edit, fitur belum ada
//        applianceAdapter.onEditClickListener = { appliance ->
//            Toast.makeText(requireContext(), "Edit: ${appliance.name}", Toast.LENGTH_SHORT).show()
//        }

        // fungsi untuk delete, fitur belum ada
//        applianceAdapter.onDeleteClickListener = { appliance ->
//            AlertDialog.Builder(requireContext())
//                .setTitle("Hapus Peralatan")
//                .setMessage("Yakin ingin menghapus ${appliance.name}?")
//                .setPositiveButton("Hapus") { _, _ ->
//                    viewModel.deleteAppliance(appliance.id, currentUserId)
//                }
//                .setNegativeButton("Batal", null)
//                .show()
//        }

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
}
