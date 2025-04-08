package com.example.showcaseapplication.domain

import com.example.showcaseapplication.data.retrofit.model.PageResponse

interface UsersRepository {
    suspend fun getUsers(): PageResponse
}
class UsersRepositoryImpl(private val usersDataSource: UsersDataSource): UsersRepository {
    override suspend fun getUsers() = usersDataSource.getUsers()
}