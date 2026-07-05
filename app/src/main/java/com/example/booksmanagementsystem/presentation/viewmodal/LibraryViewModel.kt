package com.example.booksmanagementsystem.presentation.viewmodal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.booksmanagementsystem.data.entity.Authors
import com.example.booksmanagementsystem.data.entity.Books
import com.example.booksmanagementsystem.data.repo.LibraryRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LibraryViewModel(private val repository: LibraryRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<Unit>?>(null)
    val uiState = _uiState.asStateFlow()

    private val _events = Channel<UiEvent>()
    val events = _events.receiveAsFlow()

    val allBooks: StateFlow<List<Books>> = repository.allBooks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allAuthors: StateFlow<List<Authors>> = repository.allAuthors
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun insertBookWithAuthors(book: Books, authorIds: List<Int>) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.insertBookWithAuthors(book, authorIds)
                .onSuccess { 
                    _uiState.value = null
                    _events.send(UiEvent.NavigateBack)
                }
                .onFailure { 
                    _uiState.value = UiState.Error(it.message ?: "Unknown Error")
                    _events.send(UiEvent.ShowSnackbar(it.message ?: "Failed to save book"))
                }
        }
    }

    fun insertBook(book: Books) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.insertBook(book)
                .onSuccess { 
                    _uiState.value = null
                    _events.send(UiEvent.NavigateBack)
                }
                .onFailure { 
                    _uiState.value = UiState.Error(it.message ?: "Unknown Error")
                    _events.send(UiEvent.ShowSnackbar(it.message ?: "Failed to insert book"))
                }
        }
    }

    fun updateBook(book: Books) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.updateBook(book)
                .onSuccess { 
                    _uiState.value = null
                    _events.send(UiEvent.NavigateBack)
                }
                .onFailure { 
                    _uiState.value = UiState.Error(it.message ?: "Unknown Error")
                    _events.send(UiEvent.ShowSnackbar(it.message ?: "Failed to update book"))
                }
        }
    }

    fun deleteBook(book: Books) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.deleteBook(book)
                .onSuccess { 
                    _uiState.value = null
                    _events.send(UiEvent.ShowSnackbar("Book deleted successfully"))
                }
                .onFailure { 
                    _uiState.value = UiState.Error(it.message ?: "Unknown Error")
                    _events.send(UiEvent.ShowSnackbar(it.message ?: "Failed to delete book"))
                }
        }
    }

    fun insertAuthor(author: Authors) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.insertAuthor(author)
                .onSuccess { 
                    _uiState.value = null
                    _events.send(UiEvent.NavigateBack)
                }
                .onFailure { 
                    _uiState.value = UiState.Error(it.message ?: "Unknown Error")
                    _events.send(UiEvent.ShowSnackbar(it.message ?: "Failed to insert author"))
                }
        }
    }
    
    fun resetUiState() {
        _uiState.value = null
    }
}
