package com.metered.kotlinpractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.pager.ExperimentalPagerApi
import com.metered.kotlinpractice.ui.theme.KotlinPracticeTheme

//Remember is not working clicking on button
val nameList : ArrayList<String> = arrayListOf(
    "Ramu","Tiya","Raj","Priya")
@OptIn(ExperimentalMaterial3Api::class, ExperimentalPagerApi::class)

class DynamicContentExample : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GreetingList(nameList)
            /*KotlinPracticeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }*/
        }
    }
}

@Composable
fun GreetingList(names : List<String>){
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly){
        for(displayListName in names){
            Greeting(name = displayListName)
        }

        Button(onClick = {nameList.add("New Name")
        }){
            Text("Add new name")
        }
    }

}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
        Text(
            text = "Hello $name!",
            modifier = modifier,
            color = Color.Red,
            style = MaterialTheme.typography.h3
        )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    /*KotlinPracticeTheme {
        Greeting("Android")
    }*/
    GreetingList(nameList)

}