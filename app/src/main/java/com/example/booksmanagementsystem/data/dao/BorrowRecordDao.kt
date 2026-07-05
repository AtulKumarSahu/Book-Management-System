package com.example.booksmanagementsystem.data.dao

import androidx.room.*
import com.example.booksmanagementsystem.data.entity.Borrow_records
import kotlinx.coroutines.flow.Flow

@Dao
interface BorrowRecordDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecord(record: Borrow_records): Long

    @Update
    suspend fun updateRecord(record: Borrow_records)

    @Delete
    suspend fun deleteRecord(record: Borrow_records)

    @Query("SELECT * FROM borrow_records")
    fun getAllRecords(): Flow<List<Borrow_records>>

    @Query("SELECT * FROM borrow_records WHERE borrower_id = :borrowerId")
    fun getRecordsByBorrower(borrowerId: Int): Flow<List<Borrow_records>>

    @Query("SELECT * FROM borrow_records WHERE book_id = :bookId")
    fun getRecordsByBook(bookId: Int): Flow<List<Borrow_records>>
}
