package com.example.booksmanagementsystem.data.dao

import androidx.room.*
import com.example.booksmanagementsystem.data.entity.Author_book
import com.example.booksmanagementsystem.data.entity.Authors
import com.example.booksmanagementsystem.data.entity.Books
import kotlinx.coroutines.flow.Flow

@Dao
interface AuthorBookDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAuthorBook(authorBook: Author_book)

    @Delete
    suspend fun deleteAuthorBook(authorBook: Author_book)

    @Query("""
        SELECT * FROM Authors 
        INNER JOIN author_book ON Authors.id = author_book.author_id 
        WHERE author_book.book_id = :bookId
    """)
    fun getAuthorsForBook(bookId: Int): Flow<List<Authors>>

    @Query("""
        SELECT * FROM Books 
        INNER JOIN author_book ON Books.id = author_book.book_id 
        WHERE author_book.author_id = :authorId
    """)
    fun getBooksForAuthor(authorId: Int): Flow<List<Books>>
}
