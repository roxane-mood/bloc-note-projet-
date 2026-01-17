package com.example.tpe.ui.theme.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tpe.view.NotesView


@Composable
fun NoteContent(view: NotesView? = null) {
    Column(modifier = Modifier.padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.GridView, contentDescription = "vue grille", tint = Color.Black, modifier = Modifier.size(22.dp))
            Spacer(Modifier.weight(1f))
            Text(
                "Mes Notes",
                fontSize = 22.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
        StatRow()
        Spacer(modifier = Modifier.height(16.dp))

        // Épinglées par défaut
        Text("Épinglées", color = Color.Black, fontWeight = FontWeight.Bold)
        NoteCard(category = "Idea", title = "Idées de projet", description = "Développer une application mobile...", date ="14Nov", cardColor = Color(0xFFFFF9C4), pinned = true)
        Spacer(modifier = Modifier.height(8.dp))
        NoteCard(category = "Personal", title = "Liste de courses", description = "Lait,pain,fruits,legumes,poulet...", date = "12Nov", cardColor = Color(0xFFFCE4EC), pinned = true)

        Spacer(modifier = Modifier.height(16.dp))
        Text("Récentes", style = MaterialTheme.typography.titleMedium, color = Color.Black, fontWeight = FontWeight.Bold)

        // Notes récentes par défaut
        NoteCard(category = "Work", title = "Réunion client", description = "Budget,timeline,fontionnalites...", date = "13Nov", cardColor = Color(0xFF90CAF9))
        Spacer(modifier = Modifier.height(1.dp))
        NoteCard(category = "Goals", title = "Objectifs mensuels", description = "Terminer 3 projets , faire du sport4x/semaine...", date = "11Nov", cardColor = Color(0xFFA5D6A7))
        Spacer(modifier = Modifier.height(1.dp))
        NoteCard(category = "Idea", title = "Note de lecture", description = "Atomic Habits-Chapitre 3; la meilleure facon de changer..", date = "10Nov", cardColor = Color(0xFFFFF59D))

        // -------- Notes dynamiques de NotesView --------
        view?.notes?.forEach { note ->
            Spacer(modifier = Modifier.height(8.dp))
            NoteCard(
                category = note.categorie,
                title = note.titre,
                description = note.contenu,
                date = "Aujourd'hui", // ou note.date si tu stockes la date
                cardColor = Color(0xFFFCE4EC), // couleur identique aux notes par défaut
                pinned = false
            )
            // Bouton supprimer
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 16.dp),
                horizontalArrangement = Arrangement.End
            ) {
                IconButton(onClick = { view.supprimerNote(note) }) {
                    Icon(Icons.Default.Delete, contentDescription = "Supprimer", tint = Color.Red)
                }
            }
        }
    }
}
