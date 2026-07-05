package com.example.booksmanagementsystem.data.dao

import androidx.room.*
import com.example.booksmanagementsystem.data.entity.Books
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBook(book: Books): Long

    @Update
    suspend fun updateBook(book: Books)

    @Delete
    suspend fun deleteBook(book: Books)

    @Query("SELECT * FROM Books WHERE id = :id")
    suspend fun getBookById(id: Int): Books?

    @Query("SELECT * FROM Books")
    fun getAllBooks(): Flow<List<Books>>
}
