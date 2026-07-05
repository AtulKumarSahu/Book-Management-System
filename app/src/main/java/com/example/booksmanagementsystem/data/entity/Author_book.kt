package com.example.booksmanagementsystem.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "author_book",
    primaryKeys = ["author_id", "book_id"],
    foreignKeys = [
        ForeignKey(
            entity = Authors::class,
            parentColumns = ["id"],
            childColumns = ["author_id"],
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
        Index(value = ["author_id"]),
        Index(value = ["book_id"])
    ]
)
data class Author_book(
    val author_id: Int,
    val book_id: Int,
    val created_at: Long,
    val updated_at: Long
)
