package com.metered.kotlinpractice.ui.compose.bottomCompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ColumnRow (){
    Surface (color = Color.DarkGray,
        modifier = Modifier.fillMaxSize()){
        Column(modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.SpaceAround,
            horizontalAlignment = Alignment.CenterHorizontally){

            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically) {
                HorizantalColoredBar(Color.Red)
                HorizantalColoredBar(Color.Magenta)
                HorizantalColoredBar(Color.Blue)
            }

            ColumnColoredBar(Color.Red)
            ColumnColoredBar(Color.Magenta)
            ColumnColoredBar(Color.Blue)

        }
    }
}

@Composable
fun ColumnColoredBar(color: Color){
    Surface (color = color, modifier = Modifier.fillMaxWidth()){
        Text(text = "Hi useless")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewScreen(){
    ColumnRow()
}
