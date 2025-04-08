package com.example.showcaseapplication

import com.example.showcaseapplication.data.retrofit.ApiService
import com.example.showcaseapplication.data.retrofit.RetrofitFactory
import com.example.showcaseapplication.domain.UsersDataSource
import com.example.showcaseapplication.domain.UsersDataSourceImpl
import com.example.showcaseapplication.domain.UsersRepository
import com.example.showcaseapplication.domain.UsersRepositoryImpl

class AppContainer {
    // TODO: "Wstrzyknij" odpowiednią instancję retrofita w zależności od tego czy build jest debugowy
    private val apiService = RetrofitFactory().getInstance().create(ApiService::class.java)
    private val usersDataSource: UsersDataSource = UsersDataSourceImpl(apiService)
    val usersRepository: UsersRepository = UsersRepositoryImpl(usersDataSource)
}