package com.example.booksmanagementsystem.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Authors(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val email: String,
//    val dob: String?,
    val country: String,
    val created_at: Long,
    val updated_at: Long
)
