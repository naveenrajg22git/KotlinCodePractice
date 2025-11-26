package com.metered.kotlinpractice.ui.compose.bottomCompose

import ads_mobile_sdk.h4
import android.graphics.Paint
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.intellij.lang.annotations.JdkConstants

//@Composable fun FeedbackScreen() { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("💬 Feedback Screen", style = MaterialTheme.typography.headlineSmall) } }

@Composable
fun FeedbackScreen(){
    val context = LocalContext.current
    /**
     * Surface (color = Color.DarkGray, modifier = Modifier.fillMaxSize()){
     *         Surface (color = Color.Magenta, modifier = Modifier.wrapContentSize(align = Alignment.Center)){
     *             //Surface is nothing but adding color to background and Surface can host only one composable
     *             //If you need multiple items, you must use Column / Row / Box.
     *             Text(text = "Naveen", style = MaterialTheme.typography.headlineLarge)
     *             Text(text = "Raj Navenn ", style = MaterialTheme.typography.headlineLarge, textAlign = TextAlign.Right)
     *             Button(onClick = { Toast.makeText(context,"Feedback Screen",Toast.LENGTH_LONG).show() },
     *             ) {
     *                 Text(text = "Naveen FeedBack")
     *             }
     *         }
     *
     *     }
     */

    Row(modifier = Modifier.fillMaxSize(), horizontalArrangement = Arrangement.Center) {
        HorizantalColoredBar(Color.Red)
        HorizantalColoredBar(Color.Magenta)
        HorizantalColoredBar(Color.Blue)
        HorizantalColoredBar(Color.Green)
    }

}

@Composable
fun HorizantalColoredBar(color: Color){
    Surface(color = color, modifier = Modifier.height(600.dp).width(60.dp)) {
        Text(text = "Raj")
    }
}

@Preview(showBackground = true)
@Composable
fun Preview(){
    FeedbackScreen()
}