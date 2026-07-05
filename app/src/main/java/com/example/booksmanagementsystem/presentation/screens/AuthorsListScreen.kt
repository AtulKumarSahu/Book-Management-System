package com.example.booksmanagementsystem.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.booksmanagementsystem.data.entity.Authors
import com.example.booksmanagementsystem.presentation.viewmodal.LibraryViewModel

@Composable
fun AuthorsListScreen(
    viewModel: LibraryViewModel
) {
    val authors by viewModel.allAuthors.collectAsState()
    var dialogVisible by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(authors) { author ->
                AuthorItem(author = author)
            }
        }

        FloatingActionButton(
            onClick = { dialogVisible = true },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add Author")
        }

        AddAuthorDialog(
            visible = dialogVisible,
            onDismissRequest = { dialogVisible = false },
            viewModel = viewModel
        )
    }
}

@Composable
fun AuthorItem(author: Authors) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = author.name, style = MaterialTheme.typography.titleMedium)
            Text(text = "Country: ${author.country}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Email: ${author.email}", style = MaterialTheme.typography.bodySmall)
        }
    }
}
