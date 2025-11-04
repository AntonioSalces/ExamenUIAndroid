package com.turingalan.examen.ui.navigation

sealed class Routes(val route: String){
    data object BookSearch: Routes("book_search")
    data object BookResult: Routes("book_result")
    data object BookDetail: Routes("book_detail/{id}") {
        fun createRoute(id: Int): String = "book_detail/$id"
    }
}