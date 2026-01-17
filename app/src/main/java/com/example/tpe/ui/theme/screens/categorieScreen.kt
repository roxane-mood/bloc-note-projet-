package com.example.tpe.ui.theme.screens

import android.R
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
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.Work
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.tpe.Navigation.Routes

@Composable
fun categorieScreen(navController: NavController) {
    val backgroundPink = Brush.verticalGradient(
        colors = listOf(Color(0xFFF6D6FF), Color(0xFFFDEBFF))
    )
    val darkText = Color(0xFF374151)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundPink),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Spacer(Modifier.height(40.dp))

            // ------------- LazyRow navigation -------------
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
                                if (title == "Categories") Color.White else Color(0xFFE6C6FF),
                                RoundedCornerShape(22.dp)
                            )
                            .clickable{ navController.navigate(route) }, // <-- navigation
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = title,
                            fontSize = 13.sp,
                            maxLines = 1,
                            color = if (title == "Categories") Color(0xFF9C27B0) else Color.DarkGray
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // -------- Carte blanche et contenu --------
            Card(
                modifier = Modifier
                    .fillMaxWidth(0.92f)
                    .padding(bottom = 24.dp),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {

                    // Header avec flèche retour
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Retour",
                            modifier = Modifier.clickable { navController.popBackStack() } // <-- retour
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Categories",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = darkText
                        )
                    }

                    Spacer(Modifier.height(16.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp)
                            .background(
                                Brush.horizontalGradient(
                                    listOf(
                                        Color(0xFF9C27B0),
                                        Color(0xFFE040FB)
                                    )
                                ),
                                RoundedCornerShape(24.dp)
                            )
                            .padding(20.dp)
                    ) {
                        Column {
                            Text(
                                "8",
                                color = Color.White,
                                fontSize = 36.sp
                            )
                            Text(
                                "notes au total",
                                color = Color.White
                            )
                            Text(
                                "Reparties en Categories",
                                color = Color.White
                            )
                        }
                    }
                    Spacer(
                        modifier =
                            Modifier.height(20.dp)
                    )
                    val categories =
                        listOf(
                            Triple(
                                "Idees",
                                Icons.Default.Lightbulb,
                                Color(0xFFFFF9C4)
                            ),
                            Triple(
                                "Travail",
                                Icons.Outlined.Work,
                                Color(0xFFE3F2FD)
                            ),
                            Triple(
                                "Personnel",
                                Icons.Outlined.Favorite,
                                Color(0xFFFCE4EC)
                            ),
                            Triple(
                                "Objectifs",
                                Icons.Outlined.Star,
                                Color(0xFFE8F5E9)
                            ),
                            Triple(
                                "Lecture",
                                Icons.Outlined.MenuBook,
                                Color(0xFFF3E5F5)
                            ),
                            Triple(
                                "Musique",
                                Icons.Outlined.MusicNote,
                                Color(0xFFFFF3E0)
                            ),
                            Triple(
                                "Recettes",
                                Icons.Outlined.Restaurant,
                                Color(0xFFFBE9E7)
                            ),
                            Triple(
                                "Sport",
                                Icons.Outlined.FitnessCenter,
                                Color(0xFFE0F2F1)
                            )
                        )
                    categories.chunked(2).forEach { row ->
                        Row(
                            modifier =
                                Modifier.fillMaxWidth(),
                            horizontalArrangement =
                                Arrangement.spacedBy(12.dp)
                        ) {
                            row.forEach { (title, icon, bgColor) ->
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(120.dp)
                                        .background(
                                            bgColor,
                                            RoundedCornerShape(
                                                24.dp
                                            )
                                        )
                                        .padding(16.dp)
                                ) {
                                    Column {
                                        Box(
                                            modifier = Modifier
                                                .size(40.dp)
                                                .background(
                                                    Color.White,
                                                    RoundedCornerShape(12.dp)
                                                ),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                icon,
                                                contentDescription = null,
                                                tint = Color.Black
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            title, fontSize = 16.sp, color =
                                                Color.Black
                                        )
                                        Text(
                                            "notes", fontSize = 16.sp, color =
                                                Color.DarkGray
                                        )
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun CategorieScreenPreview(){
    val navController= rememberNavController()
    categorieScreen(navController)
}