package com.example.tpe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.tpe.Navigation.AppNavigation
import com.example.tpe.ui.theme.NotesAppUI
import com.example.tpe.ui.theme.TpeTheme
import com.example.tpe.ui.theme.screens.Detail
import com.example.tpe.ui.theme.screens.IMC
import com.example.tpe.ui.theme.screens.Inscription
import com.example.tpe.ui.theme.screens.NoteScreens
import com.example.tpe.ui.theme.screens.RechercheScreen
import com.example.tpe.ui.theme.screens.categorieScreen
import com.example.tpe.ui.theme.screens.cc
import com.example.tpe.ui.theme.screens.cc355
import com.example.tpe.ui.theme.screens.test
import com.example.tpe.view.NotesView


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TpeTheme {
                val navController = rememberNavController()
                // On récupère le même NotesView pour tous les écrans
                val notesViewModel: NotesView = viewModel()

                AppNavigation(navController = navController, notesView = notesViewModel)
            }
        }
    }
}







