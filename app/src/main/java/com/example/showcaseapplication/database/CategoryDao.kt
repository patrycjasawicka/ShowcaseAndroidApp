package com.example.showcaseapplication.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.showcaseapplication.database.entities.CategoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao {
    @Query("SELECT * FROM categoryentity")
    fun getAll(): Flow<List<CategoryEntity>>

    @Insert
    fun insertCategory(vararg category: CategoryEntity)
}