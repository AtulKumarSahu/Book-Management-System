package com.example.booksmanagementsystem.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Borrowers(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val email: String,
    val dob: String?,
    val phone: String,
    val created_at: Long,
    val updated_at: Long
)
