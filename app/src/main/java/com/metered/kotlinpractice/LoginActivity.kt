package com.metered.kotlinpractice

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.util.trace
import com.metered.kotlinpractice.ui.theme.KotlinPracticeTheme
import org.intellij.lang.annotations.JdkConstants

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                LoginScreenCompose()

//            }

        }
    }
}

@Composable
fun LoginScreenCompose(){
    val context = LocalContext.current
    var text by remember { mutableStateOf("")  }
    var EmialText by remember { mutableStateOf("")  }
    var EmailTextKeyboard by remember { mutableStateOf("")  }
    var password by remember { mutableStateOf("") }
    var isvisible by remember { mutableStateOf(false) }
    val arraylist = ArrayList<String>()

    Column(modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
        Surface(color = Color.White, modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally){
                TextField(
                    value = text,
                    onValueChange = { text = it
                        arraylist.add(text)
                        },
                    label = { Text("Enter the User Name Naveen Raj G")}
                )
                OutlinedTextField(
                    value = EmialText,
                    onValueChange = {EmialText = it
                        arraylist.add(EmialText)
                     },
                    label = {Text("Enter the Mail Id naveenraj@gmail.com")},
                    singleLine = true
                )

                OutlinedTextField(
                    value = EmailTextKeyboard,
                    onValueChange = {EmailTextKeyboard = it
                        arraylist.add(EmailTextKeyboard)

                                    },
                    label = {Text("Enter the Email KeyBoard")},
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Unspecified,
                        autoCorrectEnabled = true,
                        imeAction = ImeAction.Done
                    )
                )

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = {Text("Password")
                        arraylist.add(password)},
                    visualTransformation = if (isvisible) VisualTransformation.None
                    else PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = {isvisible =  !isvisible}) {
                            Icon(
                                imageVector = if (isvisible) Icons.Default.Face
                                else Icons.Default.Person,
                                contentDescription = null
                            )
                        }
                    }
                )

                Button(onClick = {
                    Toast.makeText(context,text, Toast.LENGTH_LONG).show()
                    val intent = Intent(context, MainActivity::class.java)
                    intent.putStringArrayListExtra("LoginDetails",arraylist)
                    context.startActivity(intent)
                }) {
                    Text("Login")
                }
            }
        }
    }
}

@Composable
fun Greeting3(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview3() {
    LoginScreenCompose()
}