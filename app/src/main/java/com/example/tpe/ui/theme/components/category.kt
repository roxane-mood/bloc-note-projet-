package com.example.tpe.ui.theme.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Work
import androidx.compose.material.icons.filled.Note


@Composable
fun categoryIcon(category: String):
        ImageVector{
    return when (category){
        "Idea"-> Icons.Default.Lightbulb
        "Work"-> Icons.Default.Work
        "Goals"-> Icons.Default.Star
        "Personal"-> Icons.Default.Favorite
        else -> Icons.Default.Note
    }
}
