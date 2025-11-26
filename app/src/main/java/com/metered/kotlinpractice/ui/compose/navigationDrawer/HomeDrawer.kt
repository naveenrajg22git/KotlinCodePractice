package com.metered.kotlinpractice.ui.compose.navigationDrawer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.metered.kotlinpractice.utils.AppRoute

@Composable
fun HomeDrawer(){
    Column(modifier = Modifier.fillMaxSize(),verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
        Surface (color = Color.White, modifier = Modifier.fillMaxSize().wrapContentSize(align = Alignment.Center)) {
            Text(text = "HomeDrawer", Modifier.padding(10.dp))
        }
    }
   /* val navController = rememberNavController()
    IconButton(onClick = { navController.navigateUp() }) {
        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
    }
    navController.navigate("Profile") {
        popUpTo(AppRoute.HomeDrawer.route) { inclusive = false }
        launchSingleTop = true
    }*/

}
@Preview(showBackground = true)
@Composable
fun PreviewHome(){
    HomeDrawer()
}