package com.example.tpe.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.tpe.Navigation.Routes
import com.example.tpe.model.Note
import com.example.tpe.view.NotesView

@Composable
fun RechercheScreen(navController: NavController, view: NotesView) {
    val pinkBg = Color(0xFFE9D5FF)
    val darkText = Color(0xFF374151)

    var query by remember { mutableStateOf("") } // texte recherché
    var searchResults by remember { mutableStateOf(listOf<Note>()) } // notes filtrées après clic sur icône

    // Initialiser avec quelques recherches récentes par défaut
    val recentSearchesList = remember {
        mutableStateListOf("projet mobile", "reunion", "recettes", "cours kotlin")
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(pinkBg)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            contentPadding = PaddingValues(16.dp)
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
                                    if (title == "Recherche") Color.White else Color(0xFFE6C6FF),
                                    RoundedCornerShape(22.dp)
                                )
                                .clickable { navController.navigate(route) },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = title,
                                fontSize = 13.sp,
                                maxLines = 1,
                                color = if (title == "Recherche") Color(0xFF9C27B0) else Color.DarkGray
                            )
                        }
                    }
                }

                Spacer(Modifier.height(20.dp))

                // ------------ Carte blanche ------------
                Card(
                    modifier = Modifier.fillMaxWidth(0.92f),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(10.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .padding(22.dp)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Header avec bouton retour
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.ArrowBack,
                                contentDescription = "Retour",
                                modifier = Modifier.clickable { navController.popBackStack() }
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "Rechercher",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = darkText
                            )
                        }

                        // -------- Champ de recherche --------
                        OutlinedTextField(
                            value = query,
                            onValueChange = { query = it },
                            placeholder = { Text("Rechercher dans vos notes", color = Color.Black) },
                            leadingIcon = {
                                Icon(Icons.Default.Search, contentDescription = null, tint = Color.Black)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(50),
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedBorderColor = Color.Transparent,
                                focusedBorderColor = Color.Transparent,
                                unfocusedContainerColor = Color(0xFFF6F6F6),
                                focusedContainerColor = Color(0xFFF6F6F6),
                                focusedTextColor = Color.Blue,
                                unfocusedTextColor = Color.Blue
                            )
                        )

                        // -------- Recherches récentes --------
                        Text(
                            text = "Recherches récentes",
                            fontWeight = FontWeight.Medium,
                            color = Color.Gray
                        )

                        recentSearchesList.forEach { item ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFF6F6F6), RoundedCornerShape(14.dp))
                                    .padding(14.dp)
                            ) {
                                Icon(Icons.Default.History, contentDescription = null, tint = Color.Gray)
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(text = item)
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // -------- Résultats de recherche --------
                        searchResults.forEach { note ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFF6F6F6), RoundedCornerShape(14.dp))
                                    .padding(14.dp)
                            ) {
                                Column {
                                    Text(note.titre, fontWeight = FontWeight.Bold, color = Color.Black)
                                    Text(note.contenu, maxLines = 1, overflow = TextOverflow.Ellipsis, color = Color.Gray)
                                    Text("Catégorie : ${note.categorie}", fontSize = 12.sp, color = Color.Gray)
                                }
                            }
                            Spacer(Modifier.height(8.dp))
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // -------- Icône de recherche en bas --------
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(70.dp)
                                    .background(Color(0xFFEDE7FF), RoundedCornerShape(50))
                                    .clickable {
                                        // Exécuter la recherche
                                        searchResults = view.notes.filter {
                                            it.titre.contains(query, ignoreCase = true) ||
                                                    it.contenu.contains(query, ignoreCase = true) ||
                                                    it.categorie.contains(query, ignoreCase = true)
                                        }
                                        // Ajouter aux recherches récentes
                                        if (query.isNotBlank() && !recentSearchesList.contains(query)) {
                                            recentSearchesList.add(0, query)
                                        }
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = null,
                                    tint = Color(0xFF9C27B0),
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                            Text(text = "Trouvez vos notes", fontWeight = FontWeight.Bold)
                            Text(
                                text = "Par titre, contenu ou catégorie",
                                fontSize = 13.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun RechercheScreenPreview() {
    val navController = rememberNavController()
    val view = remember { NotesView() }
    RechercheScreen(navController, view)
}

