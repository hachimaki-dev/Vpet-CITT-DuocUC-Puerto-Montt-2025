package com.cittduocucpmontt.vpet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
          mainLayout()
        }
    }
}

@Composable
fun mostrarTexto(){
    Text(text = "V-PET",
        fontSize = 50.sp,
        color = Color.White
    )
}

@Preview
@Composable
fun mainLayout(){
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxHeight().background(Color.Blue) ) {
        Row( modifier = Modifier.
        background(Color.Red).
        fillMaxWidth() ,
            horizontalArrangement = Arrangement.Center
        ) {
            mostrarTexto()
        }
    }


}