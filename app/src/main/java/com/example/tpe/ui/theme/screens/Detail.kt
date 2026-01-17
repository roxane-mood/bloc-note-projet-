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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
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
fun Detail(navController: NavController) {
    val pinkBackground = Brush.verticalGradient(
        colors = listOf(Color(0xFFEFD7FF), Color(0xFFF9ECFF))
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(pinkBackground)
            .statusBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Spacer(Modifier.height(40.dp))

            // --------- LazyRow navigation ----------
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
                                if (title == "Detail") Color.White else Color(0xFFE6C6FF),
                                RoundedCornerShape(22.dp)
                            )
                            .clickable { navController.navigate(route) }, // <-- navigation
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = title,
                            fontSize = 13.sp,
                            maxLines = 1,
                            color = if (title == "Detail") Color(0xFF9C27B0) else Color.DarkGray
                        )
                    }
                }
            }

            // -------- Carte blanche avec contenu --------
            Card(
                modifier = Modifier
                    .fillMaxWidth(0.94f)
                    .padding(bottom = 24.dp),
                shape = RoundedCornerShape(36.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Header avec bouton retour
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Outlined.ArrowBack,
                            contentDescription = "Retour",
                            modifier = Modifier.clickable { navController.popBackStack() } // <-- retour
                        )
                        Icon(Icons.Outlined.Star, null, tint = Color(0xFF9C27B0))
                    }
                    Row(
                        modifier = Modifier
                            .background(
                                Color(0xFFFFF3C4),
                                RoundedCornerShape(20.dp)
                            )
                            .padding(horizontal =
                            14.dp, vertical = 6.dp),
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Outlined.Lightbulb,
                            null,
                            tint = Color(0xFFFFA000),
                            modifier =
                                Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Idee", fontSize = 13.sp)
                    }
                    Text(
                        text = "Idees de projet mobile",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = "14Nov 2024 - 15:30 - Modifie il ya 2h",
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                    Card(
                        shape =
                            RoundedCornerShape(24.dp),
                        colors =
                            CardDefaults.cardColors(
                                containerColor = Color(0xFFF8F5FF)
                            )
                    ) {
                        Column(
                            modifier =
                                Modifier.padding(20.dp),
                            verticalArrangement =
                                Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text =
                                    "Developper une application mobile pour" +
                                            "la gestion des taches quotidiennes avec " +
                                            "les fonctionnalites suivantes:",
                                fontSize = 14.sp
                            )
                            Spacer(Modifier.height(3.dp))
                            listOf(
                                "Interface intuitive et moderne avec" +
                                        "animations fluides",
                                "Synchronisation cloud sur tous les appareils",
                                "Notifications intelligentes",
                                "Categories avec couleurs et icones",
                                "Statistiques de productivite"
                            ).forEach {
                                Row{
                                    Text(
                                        ".", color = Color(0xFF9C27B0)
                                    )
                                    Spacer(modifier=
                                    Modifier.width(8.dp))
                                    Text(it, fontSize = 14.sp)
                                }
                            }
                            Text(
                                text = "Technologies a considerer :" +
                                        "React Native,Firebase,Redux.",
                                fontSize = 13.sp,
                                color = Color.DarkGray
                            )
                        }
                    }
                    LazyRow(
                        horizontalArrangement =
                            Arrangement.spacedBy(8.dp)
                    ) {
                        items(listOf(
                            "#mobile","#developpement","#productivite"
                        )){
                            tag->
                            Box(
                                modifier = Modifier
                                    .background(
                                        Color(0xFFF0E1FF),
                                        RoundedCornerShape(18.dp)
                                    )
                                    .padding(horizontal = 14.dp,
                                        vertical = 6.dp)){
                                        Text(
                                            text = tag,
                                            fontSize = 13.sp,
                                            color=Color(0xFF9C27B0)
                                        )
                                    }

                        }
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement =
                            Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = {},
                            modifier =
                                Modifier.weight(1f),
                            shape=
                                RoundedCornerShape(22.dp),
                            colors =
                                ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF9C27B0)
                                )
                        ) {
                            Icon(Icons.Outlined.Edit,null)
                            Spacer(modifier =
                            Modifier.width(6.dp))
                            Text("Modifier")
                        }
                        OutlinedButton(
                            onClick = {},
                            modifier =
                                Modifier.weight(1f),
                            shape = RoundedCornerShape(22.dp)
                        ) {
                            Icon(Icons.Outlined.Share,null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Partager")
                        }
                    }
                }
            }
        }
    }
}
@Preview
@Composable
fun DetailPreview(){
    val navController= rememberNavController()
    Detail(navController)
}