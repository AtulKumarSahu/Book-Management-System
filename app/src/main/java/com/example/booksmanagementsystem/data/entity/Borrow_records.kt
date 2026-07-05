package com.example.booksmanagementsystem.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "borrow_records",
    foreignKeys = [
        ForeignKey(
            entity = Borrowers::class,
            parentColumns = ["id"],
            childColumns = ["borrower_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Books::class,
            parentColumns = ["id"],
            childColumns = ["book_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["borrower_id"]),
        Index(value = ["book_id"])
    ]
)
data class Borrow_records(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    var borrower_id: Int,
    val book_id: Int,
    val status: String,
    val created_at: Long,
    val updated_at: Long
)
