package com.example.nmp_project_2026.data.remote

import com.example.nmp_project_2026.data.model.Appliance
import retrofit2.http.GET

interface Endpoints {

    // appliance endpoints

    // get all appliance
    @GET("appliance/get")
    suspend fun getAppliance(): List<Appliance>
}
