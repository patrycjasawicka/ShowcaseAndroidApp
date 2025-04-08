package com.example.showcaseapplication.domain

import com.example.showcaseapplication.data.retrofit.ApiService
import com.example.showcaseapplication.data.retrofit.model.PageResponse

interface UsersDataSource {
    suspend fun getUsers(): PageResponse
}

class UsersDataSourceImpl(private val apiService: ApiService): UsersDataSource {
    override suspend fun getUsers() = apiService.getUsers()
}