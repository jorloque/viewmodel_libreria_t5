package com.lopez_jorge.viewmodel_libreria_t5.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.lopez_jorge.viewmodel_libreria_t5.viewmodel.BookViewModel
import com.lopez_jorge.viewmodel_libreria_t5.screens.BookInfo
import com.lopez_jorge.viewmodel_libreria_t5.screens.MainScreen


@Composable
fun Navigation(bookViewModel: BookViewModel) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Routes.MainScreen.route,
    ) {
        composable(Routes.MainScreen.route) {
            MainScreen(navController, bookViewModel)
        }

        composable(Routes.BookInfo.route) {
            BookInfo(navController, bookViewModel)
        }
    }
}