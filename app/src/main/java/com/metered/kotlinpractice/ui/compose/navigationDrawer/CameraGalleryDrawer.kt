package com.metered.kotlinpractice.ui.compose.navigationDrawer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.metered.kotlinpractice.utils.AppRoute

@Composable
fun CameraGalleryDrawer(navController : NavHostController){
    /*IconButton(onClick = { navController.navigateUp() }) {
        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
    }*/

    IconButton(onClick = {
//        navController.navigateUp()
        navController.navigate("feedback") {
            popUpTo(AppRoute.CameraDrawer.route) { inclusive = false }
            launchSingleTop = true
        }
    }) {
        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
    }

    Column(modifier = Modifier.fillMaxSize(),verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
        Surface (color = Color.White, modifier = Modifier.fillMaxSize().wrapContentSize(align = Alignment.Center)) {
            Text(text = "CameraGalleryDrawer", Modifier.padding(10.dp))
        }

    }
/*
    navController.navigate("feedback") {
        popUpTo(AppRoute.CameraDrawer.route) { inclusive = false }
        launchSingleTop = true
    }*/

}