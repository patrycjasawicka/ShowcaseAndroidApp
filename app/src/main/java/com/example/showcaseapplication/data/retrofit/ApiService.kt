package com.example.showcaseapplication.data.retrofit

import com.example.showcaseapplication.data.retrofit.model.PageResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("api/users")
    suspend fun getUsers(@Query("page") page: Int=2): PageResponse
}