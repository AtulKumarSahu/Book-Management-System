package com.example.booksmanagementsystem.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.booksmanagementsystem.data.entity.Books
import com.example.booksmanagementsystem.presentation.components.CDialog
import com.example.booksmanagementsystem.presentation.components.CDropDown
import com.example.booksmanagementsystem.presentation.components.CInput
import com.example.booksmanagementsystem.presentation.viewmodal.LibraryViewModel

@Composable
fun BooksListScreen(
    viewModel: LibraryViewModel,
    onBookClick: (Books) -> Unit
) {
    val books by viewModel.allBooks.collectAsState()
    var dialogVisible by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(books) { book ->
                BookItem(book = book, onClick = { onBookClick(book) })
            }
        }

        FloatingActionButton(
            onClick = { dialogVisible = true },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add Book")
        }

        AddBookDialog(
            visible = dialogVisible,
            onDismissRequest = { dialogVisible = false },
            viewModel = viewModel
        )
    }
}

@Composable
fun BookItem(book: Books, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "ISBN: ${book.isbn}", style = MaterialTheme.typography.titleMedium)
            Text(text = "Genre: ${book.geners}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Year: ${book.publication_year}", style = MaterialTheme.typography.bodySmall)
        }
    }
}
