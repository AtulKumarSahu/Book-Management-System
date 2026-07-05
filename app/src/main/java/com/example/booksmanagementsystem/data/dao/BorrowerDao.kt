package com.example.booksmanagementsystem.data.dao

import androidx.room.*
import com.example.booksmanagementsystem.data.entity.Borrowers
import kotlinx.coroutines.flow.Flow

@Dao
interface BorrowerDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBorrower(borrower: Borrowers): Long

    @Update
    suspend fun updateBorrower(borrower: Borrowers)

    @Delete
    suspend fun deleteBorrower(borrower: Borrowers)

    @Query("SELECT * FROM Borrowers WHERE id = :id")
    suspend fun getBorrowerById(id: Int): Borrowers?

    @Query("SELECT * FROM Borrowers WHERE name = :name AND phone = :phone")
    suspend fun getBorrowerByNameAndPhone(name: String, phone: String): Borrowers?


    @Query("SELECT * FROM Borrowers")
    fun getAllBorrowers(): Flow<List<Borrowers>>
}
