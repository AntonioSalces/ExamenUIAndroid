package com.turingalan.examen.ui.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle


// TODO Implementar Composable(s) con pantalla de busqueda
@Composable
fun BookSearchScreen(
    modifier: Modifier = Modifier,
    viewModel: BookSearchViewModel = hiltViewModel(),
    onNavigateBack: Boolean
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val search by viewModel.search.collectAsStateWithLifecycle()

    Scaffold {
        paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            Box {
                Text("Turing Bookstore")
                OutlinedTextField(
                    value = search,
                    onValueChange = { viewModel.setSearch(it) },
                    label = { Text("Título, autor, ISBN...") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Button(
                    onClick = { viewModel.searchBook() },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = true
                ) { }
            }
        }
    }

}
