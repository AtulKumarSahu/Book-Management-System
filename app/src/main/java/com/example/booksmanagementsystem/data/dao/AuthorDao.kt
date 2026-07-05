package com.example.booksmanagementsystem.data.dao

import androidx.room.*
import com.example.booksmanagementsystem.data.entity.Authors
import kotlinx.coroutines.flow.Flow

@Dao
interface AuthorDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAuthor(author: Authors): Long

    @Update
    suspend fun updateAuthor(author: Authors)

    @Delete
    suspend fun deleteAuthor(author: Authors)

    @Query("SELECT * FROM Authors WHERE id = :id")
    suspend fun getAuthorById(id: Int): Authors?

    @Query("SELECT * FROM Authors")
    fun getAllAuthors(): Flow<List<Authors>>
}
