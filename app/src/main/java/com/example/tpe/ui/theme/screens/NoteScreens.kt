package com.example.tpe.ui.theme.screens

import android.R.attr.maxHeight
import android.provider.CalendarContract
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import com.example.tpe.Navigation.Routes
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButtonDefaults.elevation
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.tpe.ui.theme.NotesAppUI
import com.example.tpe.ui.theme.components.NavigationTabs
import com.example.tpe.ui.theme.components.NoteContent
import com.example.tpe.view.NotesView

@Composable
fun NoteScreens(navController: NavController, view: NotesView) {
    val pinkBg = Color(0xFFE9D5FF)
    val darkText = Color(0xFF374151)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE1BEE7))
    ) {
        item {
            Spacer(Modifier.height(40.dp))

            // ------------ Navigation LazyRow ------------
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                val pages = listOf(
                    "Listes des Notes" to Routes.LISTE,
                    "Creer Note" to Routes.CREER,
                    "Detail" to Routes.DETAIL,
                    "Categories" to Routes.CATEGORIE,
                    "Recherche" to Routes.RECHERCHE
                )

                items(pages) { (title, route) ->
                    Box(
                        modifier = Modifier
                            .height(42.dp)
                            .widthIn(min = 100.dp, max = 150.dp)
                            .background(
                                if (title == "Listes des Notes") Color.White else Color(0xFFE6C6FF),
                                RoundedCornerShape(22.dp)
                            )
                            .clickable { navController.navigate(route) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = title,
                            fontSize = 13.sp,
                            maxLines = 1,
                            color = if (title == "Listes des Notes") Color(0xFF9C27B0) else Color.DarkGray
                        )
                    }
                }
            }

            // ------------ Carte blanche avec NoteContent ------------
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(30.dp),
                    colors = CardDefaults.cardColors(Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    NoteContent(view) // <-- Affiche toutes les notes dans la carte
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NoteScreensPreview() {
    val navController = rememberNavController()
    val view = remember { NotesView() }
    NotesAppUI {
        NoteScreens(navController, view)
    }
}

