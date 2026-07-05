package com.example.booksmanagementsystem.presentation.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.booksmanagementsystem.data.database.BooksManagementDB
import com.example.booksmanagementsystem.data.repo.BorrowerRepository
import com.example.booksmanagementsystem.data.repo.LibraryRepository
import com.example.booksmanagementsystem.presentation.viewmodal.*
import kotlinx.serialization.Serializable

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val database = BooksManagementDB.getDatabase(context)

    // Repositories
    val libraryRepo = LibraryRepository(database.bookDao(), database.authorDao(), database.authorBookDao())
    val borrowerRepo = BorrowerRepository(database.borrowerDao(), database.borrowRecordDao())

    // ViewModels
    val libraryViewModel: LibraryViewModel = viewModel(factory = LibraryViewModelFactory(libraryRepo))
    val borrowerViewModel: BorrowerViewModel = viewModel(factory = BorrowerViewModelFactory(borrowerRepo))

    NavHost(navController = navController, startDestination = AppRoutes.Dashboard) {
        composable<AppRoutes.Dashboard> {
            DashboardScreen(
                onBooksClick = { navController.navigate(AppRoutes.BooksList) },
                onAuthorsClick = { navController.navigate(AppRoutes.AuthorsList) },
                onBorrowersClick = { navController.navigate(AppRoutes.BorrowersList) },
                onRecordsClick = { navController.navigate(AppRoutes.RecordsList) }
            )
        }
        composable<AppRoutes.BooksList> {
            BooksListScreen(
                viewModel = libraryViewModel,
                onBookClick = { /* Handle book detail if needed */ }
            )
        }
        composable<AppRoutes.AuthorsList> {
            AuthorsListScreen(
                viewModel = libraryViewModel
            )
        }
        composable<AppRoutes.BorrowersList> {
            BorrowersListScreen(
                viewModel = borrowerViewModel,
                onBorrowerClick = { /* Handle borrower detail */ }
            )
        }
        composable<AppRoutes.RecordsList> {
            BorrowRecordsScreen(
                viewModel = borrowerViewModel,
                libraryViewModel = libraryViewModel
            )
        }
    }
}


sealed interface AppRoutes{
    @Serializable
    object Dashboard : AppRoutes

    @Serializable
    object BooksList : AppRoutes
    @Serializable
    object AuthorsList : AppRoutes
    @Serializable
    object BorrowersList : AppRoutes
    @Serializable
    object RecordsList : AppRoutes
}
