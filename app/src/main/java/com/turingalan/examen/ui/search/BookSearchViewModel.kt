package com.turingalan.examen.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.turingalan.examen.data.repository.BookInMemoryRepository
import com.turingalan.examen.data.repository.BookRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class BookSearchViewModel @Inject constructor(
    private val _repository: BookInMemoryRepository
): ViewModel() {
    private val _uiState = MutableStateFlow<ListUiState>(ListUiState.Empty)

    val uiState: StateFlow<ListUiState>
        get() = _uiState.asStateFlow()

    private val _search = MutableStateFlow<String>("")
    val search: StateFlow<String> = _search.asStateFlow()

    fun setSearch(newSearch: String) {
        _search.value = newSearch
    }

    fun searchBook() {
        _uiState.value = ListUiState.Searching

        if(search.value.isBlank()) {
            _uiState.value = ListUiState.Error
            return
        }

        viewModelScope.launch {
            try {
                _repository.searchBooks(search.value)
                _uiState.value = ListUiState.Succesfull
                _search.value = ""
            } catch (e: Exception) {
                _uiState.value = ListUiState.Error
            }
        }
    }


}

sealed class ListUiState() {
    object Empty : ListUiState()
    object Searching: ListUiState()
    object Succesfull: ListUiState()
    object Error: ListUiState()
}