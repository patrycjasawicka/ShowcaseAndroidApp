package com.example.showcaseapplication.retrofit

import com.example.showcaseapplication.retrofit.model.PageResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("api/users")
    suspend fun getUsers(@Query("page") page: Int=2): PageResponse

    // TODO: stwórz nowego użytkownika korzystając z api https://reqres.in/
}