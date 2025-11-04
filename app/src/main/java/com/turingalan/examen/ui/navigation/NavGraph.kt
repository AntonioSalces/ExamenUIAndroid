package com.turingalan.examen.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.turingalan.examen.ui.detail.BookDetailScreen
import com.turingalan.examen.ui.detail.BookDetailViewModel
import com.turingalan.examen.ui.results.BookResultScreen
import com.turingalan.examen.ui.search.BookSearchScreen

@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()
    val startDestination = Routes.BookSearch.route
    Scaffold(
        modifier = modifier
    ) {
        innerPadding ->
        Modifier.padding(innerPadding)

        NavHost(
            navController = navController,
            startDestination = startDestination
        ) {
            composable(Routes.BookSearch.route) {
                BookSearchScreen(
                    onNavigateBack = navController.popBackStack()
                )
            }

            composable(Routes.BookResult.route) {
                BookResultScreen(
                    onNavigateToDetail = { id ->
                        navController.navigate("book_result/$id")
                    }
                )
            }

            composable(
                Routes.BookDetail.route,
                arguments =listOf(
                    navArgument("id"){
                        type = NavType.IntType
                    }
                )
            ) {
                val viewModel: BookDetailViewModel = hiltViewModel()
                BookDetailScreen(
                    viewModel = viewModel,
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

