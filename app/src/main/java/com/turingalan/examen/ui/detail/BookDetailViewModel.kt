package com.turingalan.examen.ui.detail

import androidx.lifecycle.SavedStateHandle
import com.turingalan.examen.data.repository.BookInMemoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

class BookDetailViewModel @Inject constructor(
    private val repository: BookInMemoryRepository,
    savedStateHandle: SavedStateHandle
) {
    private val bookId: Int = checkNotNull(savedStateHandle["id"]).toString().toInt()

    private val _uiState = MutableStateFlow<ListUiState>(ListUiState.Loading)

    val uiState: StateFlow<ListUiState> = _uiState.asStateFlow()
}

sealed class ListUiState{
    object Loading : ListUiState()
    object Success : ListUiState()
    object Error : ListUiState()
}
