package com.example.nmp_project_2026.data.model

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

@Parcelize
@JsonClass(generateAdapter = true)
class Appliance(
    val id: Long,
    val user_id: Long,
    val name: String,
    val power_watt: Double,
    val unit_quantity: Int,
    val usage_per_hour: Double,
    val category: String,
    val is_active: Boolean, // See note below if your API returns true/false
) : Parcelable {
}

@JsonClass(generateAdapter = true)
data class CreateApplianceRequest(
    val user_id: Long,
    val name: String,
    val power_watt: Double,
    val unit_quantity: Int,
    val usage_per_hour: Double,
    val category: String,
    val is_active: Boolean = true
)
