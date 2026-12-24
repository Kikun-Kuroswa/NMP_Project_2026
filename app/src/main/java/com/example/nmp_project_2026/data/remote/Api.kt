package com.example.nmp_project_2026.data.remote

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

class Api : Application() {
    companion object {

        val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()
        val retrofit = Retrofit.Builder().addConverterFactory(
            MoshiConverterFactory.create(moshi)
        ).baseUrl("http://192.168.0.17:3001/").build() // base urlnya nantik sesuaiin sama

        val retrofitService = retrofit.create(Endpoints::class.java)

        var sharedPreferences: SharedPreferences? = null
    }

    override fun onCreate() {
        super.onCreate()
        sharedPreferences = getSharedPreferences("realm7_session", Context.MODE_PRIVATE)
    }
}
