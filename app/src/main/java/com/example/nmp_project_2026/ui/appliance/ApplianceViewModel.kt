package com.example.nmp_project_2026.ui.appliance

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nmp_project_2026.data.model.Appliance
import com.example.nmp_project_2026.data.model.CreateApplianceRequest
import com.example.nmp_project_2026.data.remote.Api
import kotlinx.coroutines.launch

class ApplianceViewModel : ViewModel() {

    private val _appliances = MutableLiveData<List<Appliance>>(emptyList())
    val appliances: LiveData<List<Appliance>>
        get() = _appliances

    private val _message = MutableLiveData<String?>()
    val message: LiveData<String?>
        get() = _message

    fun clearMessage() {
        _message.value = null
    }

    private var allAppliances: List<Appliance> = emptyList()
    private var selectedCategory: String = "Semua"

    // fungsi untuk memuat daftar peralatan dari api
    fun loadAppliances(
//        userId: Long
    ) {
        viewModelScope.launch {
            try {
                // testing dulu pakai get all appliance sebelum get berdasarkan user
                val res = Api.retrofitService.getAppliance()
                allAppliances = res
                applyFilter()
            } catch (e: Exception) {
                e.printStackTrace()
                _message.value = "Gagal memuat peralatan: ${e.message}"
            }
        }
    }

    // fungsi untuk filter appliance berdasarkan kategori
    fun filterByCategory(category: String) {
        selectedCategory = category
        applyFilter()
    }

    // fungsi untuk menerapkan filter
    private fun applyFilter() {
        _appliances.value = if (selectedCategory.equals("Semua", ignoreCase = true)) {
            allAppliances
        } else {
            allAppliances.filter { it.category.equals(selectedCategory, ignoreCase = true) }
        }
    }

    // fungsi untuk menambah appliance, belum ada fitur ini
    fun addAppliance(
        userId: Long,
        name: String,
        powerWatt: String,
        unitQuantity: String,
        usagePerHour: String,
        category: String,
        isActive: Boolean = true
    ) {
        val cleanName = name.trim()
        val parsedWatt = powerWatt.trim().toDoubleOrNull()
        val parsedQty = unitQuantity.trim().toIntOrNull()
        val parsedHours = usagePerHour.trim().toDoubleOrNull()

        if (cleanName.isEmpty() || parsedWatt == null || parsedWatt <= 0 ||
            parsedQty == null || parsedQty <= 0 ||
            parsedHours == null || parsedHours < 0 || parsedHours > 24
        ) {
            _message.value = "Periksa kembali input peralatan (daya > 0, jumlah > 0, jam 0–24)."
            return
        }

        // ini untuk testing, nantik kalok udah ada login di ubah
        var id = userId;

        if (userId == null || userId <= 0){
            id = 1;
        }

        viewModelScope.launch {
            try {
                val request = CreateApplianceRequest(
                    user_id = id,
                    name = cleanName,
                    power_watt = parsedWatt,
                    unit_quantity = parsedQty,
                    usage_per_hour = parsedHours,
                    category = category,
                    is_active = true
                )
                val res = Api.retrofitService.createAppliance(request)
                _message.value = res.message() ?: "Berhasil menambahkan peralatan!"
                loadAppliances()
            } catch (e: Exception) {
                e.printStackTrace()
                _message.value = "Gagal menambahkan peralatan: ${e.message}"
            }
        }
    }

    // fungsi untuk update appliance
    fun updateAppliance(
        id: Long,
        userId: Long,
        name: String,
        powerWatt: String,
        unitQuantity: String,
        usagePerHour: String,
        category: String,
        isActive: Boolean = true
    ) {
        val cleanName = name.trim()
        val parsedWatt = powerWatt.trim().toDoubleOrNull()
        val parsedQty = unitQuantity.trim().toIntOrNull()
        val parsedHours = usagePerHour.trim().toDoubleOrNull()

        if (cleanName.isEmpty() || parsedWatt == null || parsedWatt <= 0 ||
            parsedQty == null || parsedQty <= 0 ||
            parsedHours == null || parsedHours < 0 || parsedHours > 24
        ) {
            _message.value = "Periksa kembali input peralatan (daya > 0, jumlah > 0, jam 0–24)."
            return
        }

        viewModelScope.launch {
            try {
                val request = CreateApplianceRequest(
                    user_id = userId,
                    name = cleanName,
                    power_watt = parsedWatt,
                    unit_quantity = parsedQty,
                    usage_per_hour = parsedHours,
                    category = category,
                    is_active = isActive
                )
                val res = Api.retrofitService.updateAppliance(id, request)
                _message.value = if (res.isSuccessful) {
                    "Berhasil memperbarui peralatan!"
                } else {
                    "Gagal memperbarui peralatan: HTTP ${res.code()}"
                }
            } catch (e: Exception) {
                e.printStackTrace()
                _message.value = "Gagal memperbarui peralatan: ${e.message}"
            }
        }
    }

    // fungsi untuk menghapus appliance, belum ada fitur ini
    fun deleteAppliance(
        id: Long,
//        userId: Long
    ) {
        viewModelScope.launch {
            try {
                val res = Api.retrofitService.deleteAppliance(id)
                _message.value = res.message() ?: "Berhasil menghapus peralatan!"
//                loadAppliances(userId)
                loadAppliances()
            } catch (e: Exception) {
                e.printStackTrace()
                _message.value = "Gagal menghapus peralatan: ${e.message}"
            }
        }
    }
}
