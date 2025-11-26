package com.metered.kotlinpractice

import android.R.attr.button
import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.metered.kotlinpractice.ui.theme.KotlinPracticeTheme
import kotlinx.coroutines.flow.MutableStateFlow
import org.intellij.lang.annotations.JdkConstants

class RecomposeToStateHosting : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreenState()
        }
    }
}

@SuppressLint("UnrememberedMutableState")
@Composable
fun MainScreenState(){ // main entry point and update for the state and this MainScreenState know about the recomposition
    val greetingListState = /*remember { */mutableStateListOf<String>("Raj","Tiya","Priya")

    Column (modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally){
        GreetingListState(greetingListState,{greetingListState.add("Govinda Raj")}) //Lamda function
    }
}
@Composable //this will responsible only for showing list
fun GreetingListState(greetingListState : List<String>,button: () -> Unit){
    for(nameList in greetingListState){
        GreetingState(nameList)
    }
    Button(onClick = button) {
        Text(text = "Add New Name")
    }
}
@Composable
fun GreetingState(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier,
        style = MaterialTheme.typography.headlineLarge
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreviewList() {
    MainScreen()
}