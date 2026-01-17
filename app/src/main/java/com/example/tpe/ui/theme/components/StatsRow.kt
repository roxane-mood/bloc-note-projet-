package com.example.tpe.ui.theme.components

import android.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StatRow(){
    Row(
        modifier =
            Modifier.fillMaxWidth(),
        horizontalArrangement =
            Arrangement.SpaceBetween
    ) {
        StatBox("6","Total Notes", )
        StatBox("5","Catégories")
    }
}
@Composable
fun StatBox(number: String , label: String){
    Card(
        shape = RoundedCornerShape(16.dp),
        colors =
            CardDefaults.cardColors(Color(0xFFF8BBD0)),
        modifier = Modifier
            .width(130.dp)
            .height(80.dp)
    ) {
        Column(
            modifier =
                Modifier.fillMaxSize(),
            verticalArrangement =
                Arrangement.Center,
            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {
            Text(number,
                fontSize = 25.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
            Text(label,
                color = Color.Black,
                fontSize = 12.sp)
        }
    }
}