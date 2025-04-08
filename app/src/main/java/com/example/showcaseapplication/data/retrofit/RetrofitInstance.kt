package com.example.showcaseapplication.data.retrofit

import com.squareup.moshi.Moshi
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

// TODO: Stwórz dwie instancje klasy, jedną debugową, która będzie logować ruch sieciowy i drugą produkcyjną
class RetrofitFactory {
    private val moshi: Moshi = Moshi.Builder()
        .build()

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    private val okHttpClientBuilder = OkHttpClient.Builder().addInterceptor(logging)

    fun getInstance(): Retrofit = Retrofit.Builder()
        .baseUrl("https://reqres.in/")
        .client(okHttpClientBuilder.build())
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
}