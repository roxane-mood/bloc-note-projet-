package com.example.tpe.Navigation


import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.tpe.ui.theme.screens.Detail
import com.example.tpe.ui.theme.screens.NoteScreens
import com.example.tpe.ui.theme.screens.RechercheScreen
import com.example.tpe.ui.theme.screens.categorieScreen
import com.example.tpe.ui.theme.screens.createScreen
import com.example.tpe.view.NotesView

@Composable
fun AppNavigation(navController: NavHostController, notesView: NotesView) { // <-- NotesView en paramètre

    NavHost(
        navController = navController,
        startDestination = Routes.LISTE
    ) {
        composable(Routes.LISTE) {
            NoteScreens(navController, view = notesView) // <-- on passe le même NotesView
        }
        composable(Routes.CREER) {
            createScreen(navController, view = notesView) // <-- même NotesView
        }
        composable(Routes.CATEGORIE) {
            categorieScreen(navController)
        }
        composable(Routes.DETAIL) {
            Detail(navController)
        }
        composable(Routes.RECHERCHE) {
            RechercheScreen(navController, view = notesView) // <-- on passe NotesView ici aussi
        }
    }
}
