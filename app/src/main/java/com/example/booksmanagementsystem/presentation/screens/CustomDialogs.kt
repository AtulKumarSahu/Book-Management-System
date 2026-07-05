package com.example.booksmanagementsystem.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.booksmanagementsystem.data.entity.Authors
import com.example.booksmanagementsystem.data.entity.Books
import com.example.booksmanagementsystem.data.entity.Borrowers
import com.example.booksmanagementsystem.data.entity.Borrow_records
import com.example.booksmanagementsystem.presentation.components.CDialog
import com.example.booksmanagementsystem.presentation.components.CDropDown
import com.example.booksmanagementsystem.presentation.components.CInput
import com.example.booksmanagementsystem.presentation.viewmodal.BorrowerViewModel
import com.example.booksmanagementsystem.presentation.viewmodal.LibraryViewModel
import com.example.booksmanagementsystem.utills.BorrowStatus

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddBookDialog(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    viewModel: LibraryViewModel
) {
    var isbn by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var genre by remember { mutableStateOf("") }
    
    val allAuthors by viewModel.allAuthors.collectAsState()
    var selectedAuthorIds by remember { mutableStateOf(setOf<Int>()) }
    var expanded by remember { mutableStateOf(false) }

    CDialog(
        visible = visible,
        onDismissRequest = onDismissRequest
    ) {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))
                .fillMaxWidth(0.9f)
                .background(Color.White)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "Add New Book", style = MaterialTheme.typography.headlineSmall)

            CInput(
                title = "ISBN",
                value = isbn,
                onValueChange = { if (it.length <= 13) isbn = it }
            )
            CInput(
                title = "Publication Year",
                value = year,
                onValueChange = { if (it.length <= 4) year = it }
            )
            CInput(
                title = "Genre",
                value = genre,
                onValueChange = { genre = it }
            )

            // Multiple author selection using standard ExposedDropdownMenuBox since CDropDown is single select
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = it }
            ) {
                val selectedNames = allAuthors
                    .filter { it.id in selectedAuthorIds }
                    .joinToString(", ") { it.name }
                
                CInput(
                    title = "Authors",
                    value = if (selectedNames.isEmpty()) "Select Authors" else selectedNames,
                    onValueChange = { },
                    readOnly = true,
                    modifier = Modifier.menuAnchor(type = ExposedDropdownMenuAnchorType.PrimaryNotEditable, enabled = true)
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    if (allAuthors.isEmpty()) {
                        DropdownMenuItem(text = { Text("No Authors Found") }, onClick = {})
                    } else {
                        allAuthors.forEach { author ->
                            val isSelected = author.id in selectedAuthorIds
                            DropdownMenuItem(
                                text = {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Checkbox(checked = isSelected, onCheckedChange = null)
                                        Text(text = author.name, modifier = Modifier.padding(start = 8.dp))
                                    }
                                },
                                onClick = {
                                    selectedAuthorIds = if (isSelected) {
                                        selectedAuthorIds - author.id
                                    } else {
                                        selectedAuthorIds + author.id
                                    }
                                }
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onDismissRequest) {
                    Text("Cancel")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(
                    onClick = {
                        val book = Books(
                            isbn = isbn,
                            publication_year = year.toIntOrNull() ?: 2024,
                            geners = genre,
                            created_at = System.currentTimeMillis(),
                            updated_at = System.currentTimeMillis()
                        )
                        viewModel.insertBookWithAuthors(book, selectedAuthorIds.toList())
                        onDismissRequest()
                        // Reset states
                        isbn = ""; year = ""; genre = ""; selectedAuthorIds = emptySet()
                    },
                    enabled = isbn.isNotBlank() && year.isNotBlank() && selectedAuthorIds.isNotEmpty()
                ) {
                    Text("Save")
                }
            }
        }
    }
}

@Composable
fun AddAuthorDialog(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    viewModel: LibraryViewModel
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var country by remember { mutableStateOf("") }

    CDialog(
        visible = visible,
        onDismissRequest = onDismissRequest
    ) {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))
                .fillMaxWidth(0.9f)
                .background(Color.White)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "Add New Author", style = MaterialTheme.typography.headlineSmall)

            CInput(
                title = "Name",
                value = name,
                onValueChange = { name = it }
            )
            CInput(
                title = "Email",
                value = email,
                onValueChange = { email = it }
            )
            CInput(
                title = "Country",
                value = country,
                onValueChange = { country = it }
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onDismissRequest) {
                    Text("Cancel")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(
                    onClick = {
                        val author = Authors(
                            name = name,
                            email = email,
                            country = country,
                            created_at = System.currentTimeMillis(),
                            updated_at = System.currentTimeMillis()
                        )
                        viewModel.insertAuthor(author)
                        onDismissRequest()
                        // Reset states
                        name = ""; email = ""; country = ""
                    },
                    enabled = name.isNotBlank()
                ) {
                    Text("Save")
                }
            }
        }
    }
}

@Composable
fun AddBorrowerDialog(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    viewModel: BorrowerViewModel
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    CDialog(
        visible = visible,
        onDismissRequest = onDismissRequest
    ) {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))
                .fillMaxWidth(0.9f)
                .background(Color.White)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "Add New Borrower", style = MaterialTheme.typography.headlineSmall)

            CInput(title = "Name", value = name, onValueChange = { name = it })
            CInput(title = "Email", value = email, onValueChange = { email = it })
            CInput(title = "Phone", value = phone, onValueChange = { phone = it })

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onDismissRequest) {
                    Text("Cancel")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(
                    onClick = {
                        val borrower = Borrowers(
                            name = name,
                            email = email,
                            phone = phone,
                            dob = null,
                            created_at = System.currentTimeMillis(),
                            updated_at = System.currentTimeMillis()
                        )
                        viewModel.insertBorrower(borrower)
                        onDismissRequest()
                        name = ""; email = ""; phone = ""
                    },
                    enabled = name.isNotBlank()
                ) {
                    Text("Save")
                }
            }
        }
    }
}

@Composable
fun AddBorrowRecordDialog(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    borrowerViewModel: BorrowerViewModel,
    libraryViewModel: LibraryViewModel
) {
    val books by libraryViewModel.allBooks.collectAsState(initial = emptyList())
    val borrowers by borrowerViewModel.allBorrowers.collectAsState(initial = emptyList())

    var selectedBorrowerId by remember { mutableStateOf<Int?>(null) }
    var selectedBorrowerName by remember { mutableStateOf("Select Borrower") }
    
    var selectedBookId by remember { mutableStateOf<Int?>(null) }
    var selectedBookTitle by remember { mutableStateOf("Select Book") }
    
    var selectedStatus by remember { mutableStateOf(BorrowStatus.BORROWED) }

    CDialog(
        visible = visible,
        onDismissRequest = onDismissRequest
    ) {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))
                .fillMaxWidth(0.9f)
                .background(Color.White)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "New Borrow Record", style = MaterialTheme.typography.headlineSmall)

            CDropDown(
                title = "Borrower",
                items = borrowers.map { it.name },
                selectedItem = selectedBorrowerName,
                onItemSelected = { name ->
                    selectedBorrowerName = name
                    selectedBorrowerId = borrowers.find { it.name == name }?.id
                }
            )

            CDropDown(
                title = "Book",
                items = books.map { it.geners }, 
                selectedItem = selectedBookTitle,
                onItemSelected = { title ->
                    selectedBookTitle = title
                    selectedBookId = books.find { it.geners == title }?.id
                }
            )

            CDropDown(
                title = "Status",
                items = listOf(BorrowStatus.BORROWED, BorrowStatus.RETURNED),
                selectedItem = selectedStatus,
                onItemSelected = { selectedStatus = it }
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onDismissRequest) {
                    Text("Cancel")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(
                    onClick = {
                        if (selectedBookId != null && selectedBorrowerId != null) {
                            val record = Borrow_records(
                                borrower_id = selectedBorrowerId!!,
                                book_id = selectedBookId!!,
                                status = selectedStatus,
                                created_at = System.currentTimeMillis(),
                                updated_at = System.currentTimeMillis()
                            )
                            borrowerViewModel.insertRecord(record)
                        }
                        onDismissRequest()
                        selectedBorrowerId = null; selectedBorrowerName = "Select Borrower"
                        selectedBookId = null; selectedBookTitle = "Select Book"
                    },
                    enabled = selectedBookId != null && selectedBorrowerId != null
                ) {
                    Text("Save")
                }
            }
        }
    }
}
