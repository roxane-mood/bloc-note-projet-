package com.example.tpe.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.EmojiEmotions
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.tpe.Navigation.Routes
import com.example.tpe.view.NotesView

@Composable
fun createScreen(navController: NavController ,view: NotesView) {
    var titre by remember { mutableStateOf("") }
    var contenu by remember { mutableStateOf("") }
    var categorie by remember { mutableStateOf("Idee") }
    // Couleurs
    val pinkBg = Color(0xFFE9D5FF)
    val purple = Color(0xFF8B5CF6)
    val lightPurple = Color(0xFFF3E8FF)
    val darkText = Color(0xFF374151)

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

                // ---------------- LazyRow navigation -----------------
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
                                    if (title == "Creer Note") Color.White else Color(0xFFE6C6FF),
                                    RoundedCornerShape(22.dp)
                                )
                                .clickable { navController.navigate(route) }, // <-- navigation
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = title,
                                fontSize = 13.sp,
                                maxLines = 1,
                                color = if (title == "Creer Note") Color(0xFF9C27B0) else Color.DarkGray
                            )
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))

                // ---------------- Carte blanche -----------------
                Card(
                    modifier = Modifier.fillMaxWidth(0.92f),
                    shape = RoundedCornerShape(36.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(10.dp)
                ) {
                    Column(modifier = Modifier.padding(22.dp)) {

                        // -------- Header de la carte --------
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Bouton retour
                            Icon(
                                Icons.Default.ArrowBack, contentDescription = "Retour",
                                tint = Color.Black,
                                modifier = Modifier.clickable { navController.popBackStack() } // <-- navigation retour
                            )

                            Text(
                                text = "Nouvelle Note",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = darkText
                            )

                            Button(
                                onClick = {
                                    if (titre.isNotBlank() && contenu.isNotBlank()) {
                                        view.ajouterNote(
                                            titre = titre,
                                            contenu = contenu,
                                            categorie = categorie
                                        )
                                        navController.navigate(Routes.LISTE)
                                    }
                                },
                                shape = RoundedCornerShape(14.dp),
                                enabled = titre.isNotBlank() && contenu.isNotBlank(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = purple,
                                    disabledContainerColor = purple.copy(alpha = 0.5f)
                                )
                            ) {
                                Text("Sauver", color = Color.White)
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        // -------- Section catégories --------
                        Text(
                            text = "Categories",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = darkText,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        val categories = listOf("Idee", "Travail", "Personnel")
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(categories) { cat ->
                                val isSelected = cat == categorie
                                Surface(
                                    color = if (isSelected) purple else lightPurple,
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.clickable { categorie = cat }
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = when (cat) {
                                                "Idee" -> Icons.Default.Lightbulb
                                                "Travail" -> Icons.Default.Work
                                                "Personnel" -> Icons.Default.Favorite
                                                else -> Icons.Default.Star
                                            },
                                            contentDescription = null,
                                            tint = if (isSelected) Color.White else Color.Black
                                        )
                                        Spacer(Modifier.width(6.dp))
                                        Text(cat, color = if (isSelected) Color.White else darkText)
                                    }
                                }
                            }
                        }

                        Spacer(Modifier.height(14.dp))

                        // -------- Champs texte --------
                        OutlinedTextField(
                            value = titre,
                            onValueChange = {titre=it},
                            placeholder = { Text("Titre de la note",
                                color = Color.Black) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = lightPurple,
                                unfocusedContainerColor = lightPurple,
                                focusedBorderColor = Color.Transparent,
                                unfocusedBorderColor = Color.Transparent,
                                focusedTextColor = Color.Blue,
                                unfocusedTextColor = Color.Blue
                            )
                        )

                        Spacer(Modifier.height(12.dp))

                        OutlinedTextField(
                            value = contenu,
                            onValueChange = {contenu=it},
                            placeholder = { Text("Commencez à écrire...",
                                color = Color.Black) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 140.dp),
                            shape = RoundedCornerShape(20.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = lightPurple,
                                unfocusedContainerColor = lightPurple,
                                focusedBorderColor = Color.Transparent,
                                unfocusedBorderColor = Color.Transparent,
                                focusedTextColor = Color.Blue,
                                unfocusedTextColor = Color.Blue
                            )
                        )

                        Spacer(Modifier.height(18.dp))

                        // -------- Barre d'icones bas --------
                        Surface(
                            color = lightPurple,
                            shape = RoundedCornerShape(26.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceAround
                            ) {
                                Icon(Icons.Default.Palette, null, tint = Color.Black)
                                Icon(Icons.Default.Image, null, tint = Color.Black)
                                Icon(Icons.Default.Mic, null, tint = Color.Black)
                                Icon(Icons.Default.EmojiEmotions, null, tint = Color.Black)
                            }
                        }

                    }
                }
            }
        }
    }
}


// ---------------- Preview ----------------
@Preview(showBackground = true)
@Composable
fun CreateScreenPreview() {
    val navController = rememberNavController()
    createScreen(navController,
        view = viewModel()
    )
}
