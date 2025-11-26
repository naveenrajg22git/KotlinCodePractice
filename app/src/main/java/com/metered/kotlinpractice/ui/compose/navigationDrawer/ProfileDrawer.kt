    package com.metered.kotlinpractice.ui.compose.navigationDrawer


    import android.annotation.SuppressLint
    import androidx.compose.foundation.Image
    import androidx.compose.foundation.layout.Arrangement
    import androidx.compose.foundation.layout.Column
    import androidx.compose.foundation.layout.Row
    import androidx.compose.foundation.layout.fillMaxSize
    import androidx.compose.foundation.layout.fillMaxWidth
    import androidx.compose.foundation.layout.padding
    import androidx.compose.foundation.layout.wrapContentHeight
    import androidx.compose.foundation.layout.wrapContentSize
    import androidx.compose.foundation.shape.CircleShape
    import androidx.compose.material.icons.Icons
    import androidx.compose.material.icons.filled.Home
    import androidx.compose.material3.Card
    import androidx.compose.material3.CardDefaults
    import androidx.compose.material3.ExperimentalMaterial3Api
    import androidx.compose.material3.Icon
    import androidx.compose.material3.IconButton
    import androidx.compose.material3.MaterialTheme
    import androidx.compose.material3.Scaffold
    import androidx.compose.material3.Surface
    import androidx.compose.material3.Text
    import androidx.compose.material3.TopAppBar
    import androidx.compose.runtime.Composable
    import androidx.compose.ui.Alignment
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.graphics.Color
    import androidx.compose.ui.layout.ContentScale
    import androidx.compose.ui.res.painterResource
    import androidx.compose.ui.tooling.preview.Preview
    import androidx.compose.ui.unit.dp
    import androidx.navigation.NavHostController
    import androidx.navigation.compose.NavHost
    import com.metered.kotlinpractice.R
    import com.metered.kotlinpractice.ui.ui.theme.KotlinPracticeTheme
    import com.metered.kotlinpractice.utils.AppRoute


    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    @Composable
    fun ProfileDrawer(navController: NavHostController) {
        KotlinPracticeTheme{
            Scaffold (topBar = { AppBar(navController) }){
                Column(modifier = Modifier.fillMaxSize(),verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally){
                    Surface (color = Color.DarkGray, modifier = Modifier.wrapContentSize()) {
                        //            Text(text = "ProfileDrawer", Modifier.padding(10.dp))
                        ProfileScreen()
                    }
                }
            }

        }

    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun AppBar(navController: NavHostController) {
        TopAppBar(
            navigationIcon = {
                IconButton(onClick = {
                    navController.navigate(AppRoute.HomeDrawer.route) {
                        popUpTo(AppRoute.ProfileDrawer.route) { inclusive = false }
                        launchSingleTop = true}
                }) {
                    Icon(
                        Icons.Default.Home,
                        contentDescription = "",
                        modifier = Modifier.padding(horizontal = 12.dp),
                    )
                }

            },
            title = { Text("Profile Screen ") }
        )

    }

    @Composable
    fun ProfileScreen() {
        Card(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
                .wrapContentHeight(align = Alignment.Bottom),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Row(modifier = Modifier.wrapContentSize(),
                horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically){
                ProfilePicture()
                ProfileContent()
            }
        }
    }
    @Composable
    fun ProfilePicture() {
        Card(modifier = Modifier.padding(8.dp),
//            shape = RoundedCornerShape(8.dp),
            shape = CircleShape,
            elevation = CardDefaults.cardElevation(8.dp),
        ) {
            Image(painter = painterResource(
                R.drawable.profile),
                contentDescription = "Profile Card",
                modifier = Modifier.padding(10.dp),
                contentScale = ContentScale.Crop,
                )
        }

    }
    @Composable
    fun ProfileContent(){
        Column (modifier = Modifier.padding(8.dp).fillMaxWidth()) {
            Text(text = "Naveen ", modifier = Modifier.wrapContentSize(), style = MaterialTheme.typography.headlineSmall)
            Text(text = "Raj G", modifier = Modifier.wrapContentSize(),style = MaterialTheme.typography.bodyLarge)

        }
    }
    @Preview(showBackground = true)
    @Composable
    fun PreviewProfile(){
        KotlinPracticeTheme {
            ProfileScreen()
        }
    }