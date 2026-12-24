package com.example.nmp_project_2026.ui.appliance

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nmp_project_2026.data.model.Appliance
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

    // fungsi untuk memuat daftar peralatan dari api
    fun loadAppliances(
//        userId: Long
    ) {
        viewModelScope.launch {
            try {
                // testing dulu pakai get all appliance sebelum get berdasarkan user
                val res = Api.retrofitService.getAppliance()
                _appliances.value = res
            } catch (e: Exception) {
                e.printStackTrace()
                _message.value = "Gagal memuat peralatan: ${e.message}"
            }
        }
    }

    // fungsi untuk menambah appliance, belum ada fitur ini
//    fun addAppliance(
//        userId: Long,
//        name: String,
//        powerWatt: String,
//        unitQuantity: String,
//        usagePerHour: String,
//        isActive: Boolean = true
//    ) {
//        val cleanName = name.trim()
//        val parsedWatt = powerWatt.trim().toDoubleOrNull()
//        val parsedQty = unitQuantity.trim().toIntOrNull()
//        val parsedHours = usagePerHour.trim().toDoubleOrNull()
//
//        if (cleanName.isEmpty() || parsedWatt == null || parsedWatt <= 0 ||
//            parsedQty == null || parsedQty <= 0 ||
//            parsedHours == null || parsedHours < 0 || parsedHours > 24
//        ) {
//            _message.value = "Periksa kembali input peralatan (daya > 0, jumlah > 0, jam 0–24)."
//            return
//        }
//
//        viewModelScope.launch {
//            try {
//                val request = ApplianceRequest(
//                    userId = userId,
//                    name = cleanName,
//                    powerWatt = parsedWatt,
//                    unitQuantity = parsedQty,
//                    usagePerHour = parsedHours,
//                    isActive = if (isActive) 1 else 0
//                )
//                val res = Api.retrofitService.addAppliance(request)
//                _message.value = res.message ?: "Berhasil menambahkan peralatan!"
//                loadAppliances(userId)
//            } catch (e: Exception) {
//                e.printStackTrace()
//                _message.value = "Gagal menambahkan peralatan: ${e.message}"
//            }
//        }
//    }

    // fungsi untuk update appliance, belum ada fitur ini
//    fun updateAppliance(
//        id: Long,
//        userId: Long,
//        name: String,
//        powerWatt: String,
//        unitQuantity: String,
//        usagePerHour: String,
//        isActive: Boolean
//    ) {
//        val cleanName = name.trim()
//        val parsedWatt = powerWatt.trim().toDoubleOrNull()
//        val parsedQty = unitQuantity.trim().toIntOrNull()
//        val parsedHours = usagePerHour.trim().toDoubleOrNull()
//
//        if (cleanName.isEmpty() || parsedWatt == null || parsedWatt <= 0 ||
//            parsedQty == null || parsedQty <= 0 ||
//            parsedHours == null || parsedHours < 0 || parsedHours > 24
//        ) {
//            _message.value = "Periksa kembali input peralatan (daya > 0, jumlah > 0, jam 0–24)."
//            return
//        }
//
//        viewModelScope.launch {
//            try {
//                val request = ApplianceRequest(
//                    userId = userId,
//                    name = cleanName,
//                    powerWatt = parsedWatt,
//                    unitQuantity = parsedQty,
//                    usagePerHour = parsedHours,
//                    isActive = if (isActive) 1 else 0
//                )
//                val res = Api.retrofitService.updateAppliance(id, request)
//                _message.value = res.message ?: "Berhasil memperbarui peralatan!"
//                loadAppliances(userId)
//            } catch (e: Exception) {
//                e.printStackTrace()
//                _message.value = "Gagal memperbarui peralatan: ${e.message}"
//            }
//        }
//    }

    // fungsi untuk menghapus appliance, belum ada fitur ini
//    fun deleteAppliance(id: Long, userId: Long) {
//        viewModelScope.launch {
//            try {
//                val res = Api.retrofitService.deleteAppliance(id)
//                _message.value = res.message ?: "Berhasil menghapus peralatan!"
//                loadAppliances(userId)
//            } catch (e: Exception) {
//                e.printStackTrace()
//                _message.value = "Gagal menghapus peralatan: ${e.message}"
//            }
//        }
//    }
}
