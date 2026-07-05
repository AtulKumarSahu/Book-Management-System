package com.example.booksmanagementsystem.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.booksmanagementsystem.data.dao.*
import com.example.booksmanagementsystem.data.entity.*

@Database(
    entities = [
        Authors::class,
        Books::class,
        Borrowers::class,
        Borrow_records::class,
        Author_book::class
    ],
    version = 1,
    exportSchema = false
)
abstract class BooksManagementDB : RoomDatabase() {

    abstract fun authorDao(): AuthorDao
    abstract fun bookDao(): BookDao
    abstract fun borrowerDao(): BorrowerDao
    abstract fun borrowRecordDao(): BorrowRecordDao
    abstract fun authorBookDao(): AuthorBookDao

    companion object {
        @Volatile
        private var INSTANCE: BooksManagementDB? = null

        fun getDatabase(context: Context): BooksManagementDB {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BooksManagementDB::class.java,
                    "books_management_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
