package com.example.booksmanagementsystem.data.repo

import com.example.booksmanagementsystem.data.dao.BorrowRecordDao
import com.example.booksmanagementsystem.data.dao.BorrowerDao
import com.example.booksmanagementsystem.data.entity.Borrow_records
import com.example.booksmanagementsystem.data.entity.Borrowers
import kotlinx.coroutines.flow.Flow

class BorrowerRepository(
    private val borrowerDao: BorrowerDao,
    private val borrowRecordsDao: BorrowRecordDao
) {
    val allBorrowers: Flow<List<Borrowers>> = borrowerDao.getAllBorrowers()
    val allRecords: Flow<List<Borrow_records>> = borrowRecordsDao.getAllRecords()

    suspend fun insertBorrower(borrower: Borrowers): Result<Long> = runCatching {
        borrowerDao.insertBorrower(borrower)
    }

    suspend fun updateBorrower(borrower: Borrowers): Result<Unit> = runCatching {
        borrowerDao.updateBorrower(borrower)
    }

    suspend fun deleteBorrower(borrower: Borrowers): Result<Unit> = runCatching {
        borrowerDao.deleteBorrower(borrower)
    }

    suspend fun getBorrowerById(id: Int): Result<Borrowers?> = runCatching {
        borrowerDao.getBorrowerById(id)
    }

    suspend fun insertBorrowRecord(record: Borrow_records): Result<Long> = runCatching {
        borrowRecordsDao.insertRecord(record)
    }

    suspend fun updateBorrowRecord(record: Borrow_records): Result<Unit> = runCatching {
        borrowRecordsDao.updateRecord(record)
    }

    suspend fun deleteBorrowRecord(record: Borrow_records): Result<Unit> = runCatching {
        borrowRecordsDao.deleteRecord(record)
    }

    suspend fun insertBorrowerWithRecord(borrower: Borrowers, bookId: Int, status: String): Result<Unit> = runCatching {
        // Check if borrower already exists by name and phone
        val existingBorrower = borrowerDao.getBorrowerByNameAndPhone(borrower.name, borrower.phone)

        val borrowerId = existingBorrower?.id ?: borrowerDao.insertBorrower(borrower).toInt()

        val record = Borrow_records(
            borrower_id = borrowerId,
            book_id = bookId,
            status = status,
            created_at = System.currentTimeMillis(),
            updated_at = System.currentTimeMillis()
        )
        borrowRecordsDao.insertRecord(record)
    }

    fun getBorrowRecordsByBorrower(borrowerId: Int): Flow<List<Borrow_records>> =
        borrowRecordsDao.getRecordsByBorrower(borrowerId)

    fun getBorrowRecordsByBook(bookId: Int): Flow<List<Borrow_records>> =
        borrowRecordsDao.getRecordsByBook(bookId)
}
