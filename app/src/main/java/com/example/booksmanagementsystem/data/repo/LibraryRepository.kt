package com.example.booksmanagementsystem.data.repo

import com.example.booksmanagementsystem.data.dao.AuthorBookDao
import com.example.booksmanagementsystem.data.dao.AuthorDao
import com.example.booksmanagementsystem.data.dao.BookDao
import com.example.booksmanagementsystem.data.entity.Author_book
import com.example.booksmanagementsystem.data.entity.Authors
import com.example.booksmanagementsystem.data.entity.Books
import kotlinx.coroutines.flow.Flow

class LibraryRepository(
    private val bookDao: BookDao,
    private val authorDao: AuthorDao,
    private val authorBookDao: AuthorBookDao
) {
    // Book Operations
    val allBooks: Flow<List<Books>> = bookDao.getAllBooks()
    val allAuthors: Flow<List<Authors>> = authorDao.getAllAuthors()

    suspend fun insertBook(book: Books): Result<Long> = runCatching {
        bookDao.insertBook(book)
    }

    suspend fun insertBookWithAuthors(book: Books, authorIds: List<Int>): Result<Unit> = runCatching {
        val bookId = bookDao.insertBook(book)
        authorIds.forEach { authorId ->
            val authorBook = Author_book(
                author_id = authorId,
                book_id = bookId.toInt(),
                created_at = System.currentTimeMillis(),
                updated_at = System.currentTimeMillis()
            )
            authorBookDao.insertAuthorBook(authorBook)
        }
    }

    suspend fun updateBook(book: Books): Result<Unit> = runCatching {
        bookDao.updateBook(book)
    }

    suspend fun deleteBook(book: Books): Result<Unit> = runCatching {
        bookDao.deleteBook(book)
    }

    suspend fun getBookById(id: Int): Result<Books?> = runCatching {
        bookDao.getBookById(id)
    }

    // Author Operations
    suspend fun insertAuthor(author: Authors): Result<Long> = runCatching {
        authorDao.insertAuthor(author)
    }

    suspend fun updateAuthor(author: Authors): Result<Unit> = runCatching {
        authorDao.updateAuthor(author)
    }

    suspend fun deleteAuthor(author: Authors): Result<Unit> = runCatching {
        authorDao.deleteAuthor(author)
    }

    fun getAuthorsForBook(bookId: Int): Flow<List<Authors>> = authorBookDao.getAuthorsForBook(bookId)
    fun getBooksForAuthor(authorId: Int): Flow<List<Books>> = authorBookDao.getBooksForAuthor(authorId)
}
