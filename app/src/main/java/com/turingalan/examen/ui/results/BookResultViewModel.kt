package com.turingalan.examen.ui.results

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.data.repository.BookInMemoryRepository
import dagger.hilt.android.scopes.ViewModelScoped
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

class BookResultViewModel @Inject constructor(
    private val repository: BookInMemoryRepository
): ViewModel() {
    private val _uiState = MutableStateFlow<ListUiState>(ListUiState.New)

    val uiState: StateFlow<ListUiState>
        get() =_uiState.asStateFlow()

    private val _books = MutableStateFlow<List<Book>>(emptyList())
    val books: StateFlow<List<Book>> = _books.asStateFlow()

    fun getAllBooks() {
        viewModelScope.launch {
            _uiState.value = ListUiState.New
            try {
                val books = repository.readAll()
                _books.value = books
                _uiState.value = ListUiState.Loaded
            } catch (e: Exception) {
                _uiState.value = ListUiState.Error
            }
        }
    }
}

sealed class ListUiState(){
    object New: ListUiState()
    object Error: ListUiState()
    object Loaded : ListUiState()
}
