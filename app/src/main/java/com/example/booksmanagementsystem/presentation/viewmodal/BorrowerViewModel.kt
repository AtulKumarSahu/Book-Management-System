package com.example.booksmanagementsystem.presentation.viewmodal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.booksmanagementsystem.data.entity.Borrow_records
import com.example.booksmanagementsystem.data.entity.Borrowers
import com.example.booksmanagementsystem.data.repo.BorrowerRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BorrowerViewModel(private val repository: BorrowerRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<Unit>?>(null)
    val uiState = _uiState.asStateFlow()

    private val _events = Channel<UiEvent>()
    val events = _events.receiveAsFlow()

    val allBorrowers: StateFlow<List<Borrowers>> = repository.allBorrowers
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allRecords: StateFlow<List<Borrow_records>> = repository.allRecords
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun insertBorrower(borrower: Borrowers) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.insertBorrower(borrower)
                .onSuccess { 
                    _uiState.value = null
                    _events.send(UiEvent.NavigateBack)
                }
                .onFailure { 
                    _uiState.value = UiState.Error(it.message ?: "Unknown Error")
                    _events.send(UiEvent.ShowSnackbar(it.message ?: "Failed to insert borrower"))
                }
        }
    }

    fun updateBorrower(borrower: Borrowers) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.updateBorrower(borrower)
                .onSuccess { 
                    _uiState.value = null
                    _events.send(UiEvent.NavigateBack)
                }
                .onFailure { 
                    _uiState.value = UiState.Error(it.message ?: "Unknown Error")
                    _events.send(UiEvent.ShowSnackbar(it.message ?: "Failed to update borrower"))
                }
        }
    }

    fun deleteBorrower(borrower: Borrowers) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.deleteBorrower(borrower)
                .onSuccess { 
                    _uiState.value = null
                    _events.send(UiEvent.ShowSnackbar("Borrower deleted successfully"))
                }
                .onFailure { 
                    _uiState.value = UiState.Error(it.message ?: "Unknown Error")
                    _events.send(UiEvent.ShowSnackbar(it.message ?: "Failed to delete borrower"))
                }
        }
    }

    fun insertRecord(record: Borrow_records) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.insertBorrowRecord(record)
                .onSuccess { 
                    _uiState.value = null
                    _events.send(UiEvent.NavigateBack)
                }
                .onFailure { 
                    _uiState.value = UiState.Error(it.message ?: "Unknown Error")
                    _events.send(UiEvent.ShowSnackbar(it.message ?: "Failed to insert record"))
                }
        }
    }

    fun updateRecord(record: Borrow_records) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.updateBorrowRecord(record)
                .onSuccess { 
                    _uiState.value = null
                    _events.send(UiEvent.NavigateBack)
                }
                .onFailure { 
                    _uiState.value = UiState.Error(it.message ?: "Unknown Error")
                    _events.send(UiEvent.ShowSnackbar(it.message ?: "Failed to update record"))
                }
        }
    }

    fun deleteRecord(record: Borrow_records) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.deleteBorrowRecord(record)
                .onSuccess { 
                    _uiState.value = null
                    _events.send(UiEvent.ShowSnackbar("Record deleted successfully"))
                }
                .onFailure { 
                    _uiState.value = UiState.Error(it.message ?: "Unknown Error")
                    _events.send(UiEvent.ShowSnackbar(it.message ?: "Failed to delete record"))
                }
        }
    }

    fun addBorrowerAndRecord(borrower: Borrowers, bookId: Int, status: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.insertBorrowerWithRecord(borrower, bookId, status)
                .onSuccess { 
                    _uiState.value = null
                    _events.send(UiEvent.NavigateBack)
                }
                .onFailure { 
                    _uiState.value = UiState.Error(it.message ?: "Unknown Error")
                    _events.send(UiEvent.ShowSnackbar(it.message ?: "Failed to add record"))
                }
        }
    }
    
    fun resetUiState() {
        _uiState.value = null
    }
}
