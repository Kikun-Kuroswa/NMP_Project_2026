package com.example.nmp_project_2026.data.remote

import com.example.nmp_project_2026.data.model.Appliance
import com.example.nmp_project_2026.data.model.CreateApplianceRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface Endpoints {

    // appliance endpoints

    // ambil semua appliance
    @GET("appliance/get")
    suspend fun getAppliance(): List<Appliance>

    // ambil appliance sesuai appliance idnya
    @GET("appliance/get/{id}")
    suspend fun getAppliance(
        @Path("id") id: String
    ): List<Appliance>

    // tambah appliance
    @POST("appliance/create")
    suspend fun createAppliance(
        @Body request: CreateApplianceRequest
    ): Response<Appliance>

    // hapus appliance
    @DELETE("appliance/delete/{id}")
    suspend fun deleteAppliance(
        @Path("id") id: Long
    ): Response<Unit>

    // edit appliance
    @PUT("appliance/update/{id}")
    suspend fun updateAppliance(
        @Path("id") id: Long,
        @Body request: CreateApplianceRequest
    ): Response<Appliance>
}
