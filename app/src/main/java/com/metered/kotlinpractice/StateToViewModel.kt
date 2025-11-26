package com.metered.kotlinpractice

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.metered.kotlinpractice.ui.theme.KotlinPracticeTheme
import com.metered.kotlinpractice.ui.viewmodel.MainViewModel

class StateToViewModel : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StateToViewModelScreen()
        }
    }
}

@Composable
fun StateToViewModelScreen(viewModel: MainViewModel = MainViewModel()){ //viewmodel default value as MainViewmodel
//    val greetingListState = viewModel.textFieldState.observeAsState("") // observeAsState this transform livedata into state
    /*val greetingListState = remember {
        mutableStateListOf<String>("John", "Amanda")
    }*/
    val newNameStateContent = viewModel.textFieldState.observeAsState("")
//    val newNameStateContent = remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
//        GreetingList(greetingListState,
//            { greetingListState.add(newNameStateContent.value) },
//            newNameStateContent.value,
//            { newName -> newNameStateContent.value = newName })

        GreetingList(
            newNameStateContent.value,
            { newName -> viewModel.onTextChanged(newName) }) //we dont want to update and we want send event to viewmodel
    }
   /* Column(modifier = Modifier.wrapContentSize(align = Alignment.Center),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally){

        Surface(color = Color.White,
            modifier = Modifier.wrapContentSize(align = Alignment.Center)
        ) {
//            Text("Suface Area", Modifier.padding(10.dp))
            GreetingList(greetingListState,
                { greetingListState.add(newNameStateContent.value) },
                newNameStateContent.value,
                { newName -> newNameStateContent.value = newName })
        }
    }*/
}
@SuppressLint("RememberReturnType")
@Composable
fun GreetingList(textFieldValue: String,
                 textFieldUpdate: (newName: String) -> Unit) { //
//    val greetingListState1 = remember { mutableStateListOf<String>("Raj","Tiya","Priya")
       /* for (name in namesList) {
            Greeting(name = name)
        }
    Column(modifier = Modifier.wrapContentSize(align = Alignment.Center)) {
        TextField(value = textFieldValue, onValueChange = textFieldUpdate)

        Button(onClick = buttonClick) {
            Text("Add new name")
        }*/
//    for (name in namesList) {
//        Greeting(name = name)
//    }

    TextField(value = textFieldValue, onValueChange = textFieldUpdate)

    Button(onClick = {  }) {
        Text(textFieldValue)
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview4() {
    StateToViewModelScreen()
}