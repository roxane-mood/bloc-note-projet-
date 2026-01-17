package com.example.tpe.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun cc355(){
    var distance  by remember { mutableStateOf("") }
    var temps by remember { mutableStateOf("") }
    var resultat by remember { mutableStateOf("") }
    var erreurd by remember { mutableStateOf(false) }
    var erreurt by remember { mutableStateOf(false) }
    var msgd by remember { mutableStateOf("") }
    var msgt by remember { mutableStateOf("") }
    val boutonActif=!erreurd && !erreurt&& distance.isNotBlank()&&temps.isNotBlank()


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "calcule vitesse moyenne",
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White
        )
        Spacer(Modifier.height(16.dp))
        TextField(
            value = distance,
            onValueChange = {distance =it
            val d = it.toIntOrNull()
            when{
                it.isBlank()->{
                    erreurd=true
                    msgd="La distance est obligatoire"
                }
                d==null->{
                    erreurd=true
                    msgd="valeur numerique invalide"
                }
                d< 0->{
                    erreurd=true
                    msgd="la distance doit etre superieur a 0"
                }
                else->{
                    erreurd=false
                    msgd=""
                }
            }
            },
            label = {Text("distance(km)")},
            isError = erreurd,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )
        if (erreurd){
            Text(
                text = msgd,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }
        Spacer(Modifier.height(16.dp))
        TextField(
            value = temps,
            onValueChange = {temps =it
                val t = it.toIntOrNull()
                when{
                    it.isBlank()->{
                        erreurt=true
                        msgt="Le temps est obligatoire"
                    }
                    t==null->{
                        erreurt=true
                        msgt="valeur numerique invalide"
                    }
                    t< 0->{
                        erreurt=true
                        msgt="le temps doit etre superieur a 0"
                    }
                    else->{
                        erreurt=false
                        msgt=""
                    }
                }
            },
            label = {Text("temps(min)")},
            isError = erreurt,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )
        if (erreurt){
            Text(
                text = msgt,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                val d=distance.toDouble()
                val t=temps.toDouble()
                var temp=temps.toDouble()/60
                if (d != null && t != null && t > 0&&d>0) {
                    val v = d / temp
                    resultat= "vitesse=$v km/h"
                }else{
                    resultat="veuillez entrer les valeurs valides"
                }
            },
            enabled = boutonActif,
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text("Calculer vitesse")
        }
        Spacer(Modifier.height(25.dp))
        Text(
            text = resultat,
            color = Color.White,
            style = MaterialTheme.typography.bodyLarge
        )

    }

}
@Preview
@Composable
fun cc355Preview(){
    cc355()
}