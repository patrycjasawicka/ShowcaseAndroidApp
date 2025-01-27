package com.example.showcaseapplication.retrofit

import com.squareup.moshi.Moshi
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object RetrofitInstance {

    private val moshi: Moshi = Moshi.Builder()
        .build()

    // TODO: Dodaj logging interceptor
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://reqres.in/")
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    fun <T> createService(service: Class<T>): T {
        return retrofit.create(service)
    }
}