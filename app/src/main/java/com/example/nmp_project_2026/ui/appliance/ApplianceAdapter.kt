package com.example.nmp_project_2026.ui.appliance

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.nmp_project_2026.data.model.Appliance
import com.example.nmp_project_2026.databinding.ItemApplianceBinding
import java.text.NumberFormat
import java.util.Locale

class ApplianceDiffUtil : DiffUtil.ItemCallback<Appliance>() {
    override fun areItemsTheSame(
        oldItem: Appliance,
        newItem: Appliance
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: Appliance,
        newItem: Appliance
    ): Boolean {
        return oldItem == newItem
    }
}

class ApplianceAdapter : ListAdapter<Appliance, ApplianceAdapter.ViewHolder>(ApplianceDiffUtil()) {
    var onEditClickListener: ((Appliance) -> Unit)? = null
    var onDeleteClickListener: ((Appliance) -> Unit)? = null

    private val badgeColors = listOf(
        "#5D8BC8", // Blue
        "#C45D4E", // Terracotta red
        "#087F5B", // Emerald green
        "#D9822B", // Amber
        "#7A63B8"  // Purple
    )

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemApplianceBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val appliance = getItem(position)
        val localeId = Locale.forLanguageTag("id-ID")

        val wattFormatted = NumberFormat.getNumberInstance(localeId).apply {
            maximumFractionDigits = if (appliance.power_watt % 1.0 == 0.0) 0 else 2
        }.format(appliance.power_watt)

        val hoursText = if (appliance.usage_per_hour % 1.0 == 0.0) {
            appliance.usage_per_hour.toInt().toString()
        } else {
            appliance.usage_per_hour.toString()
        }

        val monthlyKwh = (appliance.power_watt * appliance.unit_quantity * appliance.usage_per_hour * 30.0) / 1000.0
        val kwhFormatted = NumberFormat.getNumberInstance(localeId).apply {
            minimumFractionDigits = 1
            maximumFractionDigits = 1
        }.format(monthlyKwh)

        val detailsText = if (appliance.unit_quantity > 1) {
            "$wattFormatted W × ${appliance.unit_quantity} · $hoursText jam/hari"
        } else {
            "$wattFormatted W · $hoursText jam/hari"
        }

        val colorHex = badgeColors[kotlin.math.abs(appliance.name.hashCode()) % badgeColors.size]

        holder.binding.cardApplianceIcon.setCardBackgroundColor(Color.parseColor(colorHex))
        holder.binding.tvApplianceInitials.text = getInitials(appliance.name)
        holder.binding.tvApplianceName.text = appliance.name
        holder.binding.tvApplianceDetails.text = detailsText
        holder.binding.tvApplianceMonthlyUsage.text = "$kwhFormatted kWh"

        holder.binding.btnEditAppliance.setOnClickListener {
            onEditClickListener?.invoke(appliance)
        }

        holder.binding.btnDeleteAppliance.setOnClickListener {
            onDeleteClickListener?.invoke(appliance)
        }
    }

    private fun getInitials(name: String): String {
        val trimmed = name.trim()
        if (trimmed.isEmpty()) return "?"

        val lower = trimmed.lowercase()
        if (lower.contains("televisi") || lower == "tv") return "TV"
        if (lower.startsWith("ac")) return "AC"

        val words = trimmed.split(Regex("\\s+")).filter { it.isNotEmpty() }
        return if (words.size >= 2) {
            "${words[0].first()}${words[1].first()}".uppercase()
        } else {
            trimmed.take(2).uppercase()
        }
    }

    class ViewHolder(val binding: ItemApplianceBinding) : RecyclerView.ViewHolder(binding.root)
}
