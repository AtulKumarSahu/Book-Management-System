package com.example.booksmanagementsystem.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.booksmanagementsystem.data.entity.Borrow_records
import com.example.booksmanagementsystem.presentation.viewmodal.BorrowerViewModel
import com.example.booksmanagementsystem.presentation.viewmodal.LibraryViewModel

@Composable
fun BorrowRecordsScreen(
    viewModel: BorrowerViewModel,
    libraryViewModel: LibraryViewModel
) {
    val records by viewModel.allRecords.collectAsState()
    var dialogVisible by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(records) { record ->
                RecordItem(record = record)
            }
        }

        FloatingActionButton(
            onClick = { dialogVisible = true },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "New Transaction")
        }

        AddBorrowRecordDialog(
            visible = dialogVisible,
            onDismissRequest = { dialogVisible = false },
            borrowerViewModel = viewModel,
            libraryViewModel = libraryViewModel
        )
    }
}

@Composable
fun RecordItem(record: Borrow_records) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Record ID: ${record.id}", style = MaterialTheme.typography.titleMedium)
            Text(text = "Status: ${record.status}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Book ID: ${record.book_id}", style = MaterialTheme.typography.bodySmall)
            Text(text = "Borrower ID: ${record.borrower_id}", style = MaterialTheme.typography.bodySmall)
        }
    }
}
