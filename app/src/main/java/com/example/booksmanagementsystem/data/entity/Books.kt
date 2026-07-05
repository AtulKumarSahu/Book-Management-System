package com.example.booksmanagementsystem.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Books(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val isbn : String ,
    val publication_year : Int,
    val geners : String,
    val updated_at : Long,
    val created_at : Long
)
