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
import com.example.booksmanagementsystem.data.entity.Borrowers
import com.example.booksmanagementsystem.presentation.viewmodal.BorrowerViewModel

@Composable
fun BorrowersListScreen(
    viewModel: BorrowerViewModel,
    onBorrowerClick: (Borrowers) -> Unit
) {
    val borrowers by viewModel.allBorrowers.collectAsState()
    var dialogVisible by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(borrowers) { borrower ->
                BorrowerItem(borrower = borrower, onClick = { onBorrowerClick(borrower) })
            }
        }

        FloatingActionButton(
            onClick = { dialogVisible = true },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add Borrower")
        }

        AddBorrowerDialog(
            visible = dialogVisible,
            onDismissRequest = { dialogVisible = false },
            viewModel = viewModel
        )
    }
}

@Composable
fun BorrowerItem(borrower: Borrowers, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = borrower.name, style = MaterialTheme.typography.titleMedium)
            Text(text = borrower.email, style = MaterialTheme.typography.bodyMedium)
            Text(text = "Phone: ${borrower.phone}", style = MaterialTheme.typography.bodySmall)
        }
    }
}
