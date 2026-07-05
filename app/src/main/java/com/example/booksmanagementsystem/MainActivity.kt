package com.example.booksmanagementsystem

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.booksmanagementsystem.presentation.screens.AppNavigation
import com.example.booksmanagementsystem.ui.theme.BooksManagementSystemTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BooksManagementSystemTheme {
                AppNavigation()
            }



        }
    }
}
