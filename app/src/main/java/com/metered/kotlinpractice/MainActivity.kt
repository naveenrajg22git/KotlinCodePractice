package com.metered.kotlinpractice

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Context.CONNECTIVITY_SERVICE
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Scaffold
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.*
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.google.accompanist.pager.*
import com.metered.kotlinpractice.ui.Bank.factory.BankViewModelFactory
import com.metered.kotlinpractice.ui.Bank.viewmodel.BankViewModel
import com.metered.kotlinpractice.ui.LoadingTimer
import com.metered.kotlinpractice.ui.compose.bottomCompose.BottomNavigationBar
import com.metered.kotlinpractice.ui.compose.bottomCompose.ColumnRow
import com.metered.kotlinpractice.ui.compose.bottomCompose.FeedbackScreen
import com.metered.kotlinpractice.ui.compose.bottomCompose.ProfileCompose
import com.metered.kotlinpractice.ui.compose.navigationDrawer.CameraGalleryDrawer
import com.metered.kotlinpractice.ui.compose.navigationDrawer.HomeDrawer
import com.metered.kotlinpractice.ui.compose.navigationDrawer.PaginationDrawer
import com.metered.kotlinpractice.ui.compose.navigationDrawer.ProfileDrawer
import com.metered.kotlinpractice.ui.compose.navigationDrawer.ScannerDrawer
import com.metered.kotlinpractice.ui.dialog.DialogManager
import com.metered.kotlinpractice.utils.AppRoute
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Suppress("DEPRECATION")

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPagerApi::class)
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            val list1 = intent?.getStringArrayListExtra("LoginDetails")
            for(i in 0 until list1?.size!!){
                Toast.makeText(applicationContext,list1[i],Toast.LENGTH_LONG).show()
            }

            val list = intent.getStringArrayListExtra("LoginDetails")

            list?.let {
                it.forEach { value ->
                    Toast.makeText(this, value.toString(), Toast.LENGTH_LONG).show()
                }
            } ?: run {
                Toast.makeText(this, "List is null", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        setContent { MainScreen() }
    }
    @Preview(showBackground = true)
    @Composable
    fun Previewscreen(){
        MainScreen()
    }
    @SuppressLint("CoroutineCreationDuringComposition")
    @Composable
    fun MainScreen() {
        val context = LocalContext.current
        val scope = rememberCoroutineScope()
        val drawerState = rememberDrawerState(DrawerValue.Closed)
        val navController = rememberNavController()
//        NavigationApplication()
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet {
                    //single Drawer menu and item
                    /*val purple = colorResource(id = R.color.purple_500)

                    DrawerItem(Icons.Default.Home, "Home hi", purple, onClick = {
                        scope.launch {
                            *//**
                             * 2️⃣ popUpTo("home") { inclusive = true }
                             * What is popUpTo?
                             *
                             * It clears the back stack up to a specific destination.
                             *
                             * What does "home" mean here?
                             *
                             * It tells Navigation:
                             *
                             * “Remove everything from backstack until you reach ‘home’.”
                             *
                             * What does inclusive = true mean?
                             *
                             * It also removes the "home" screen itself (if it already exists).
                            3️⃣ launchSingleTop = true
                            Meaning:

                            If the destination is already at the top of the backstack,
                            do NOT create a new instance.
                             *//*
                            drawerState.close()

                            navController.navigate(AppRoute.HomeDrawer.route) {
                                popUpTo(AppRoute.HomeDrawer.route) { inclusive = false }
                                launchSingleTop = true // preventing  creating multiple copies of Home
                            }
                            navController.navigate(AppRoute.HomeDrawer.route) {
                                popUpTo(AppRoute.HomeDrawer.route) { inclusive = false }
                                launchSingleTop = true // preventing  creating multiple copies of Home
                            }

                        }
                    })*/

//java.lang.IllegalArgumentException: Navigation destination
// that matches route scannerDrawer cannot be found in the navigation graph
// ComposeNavGraph(0x0) startDestination={Destination(0x78d845ec) route=home}
                    DrawerMenu(
                        onHome = {
                            scope.launch {
                                /**
                                 * 2️⃣ popUpTo("home") { inclusive = true }
                                 * What is popUpTo?
                                 *
                                 * It clears the back stack up to a specific destination.
                                 *
                                 * What does "home" mean here?
                                 *
                                 * It tells Navigation:
                                 *
                                 * “Remove everything from backstack until you reach ‘home’.”
                                 *
                                 * What does inclusive = true mean?
                                 *
                                 * It also removes the "home" screen itself (if it already exists).
                                3️⃣ launchSingleTop = true
                                Meaning:

                                If the destination is already at the top of the backstack,
                                do NOT create a new instance.
                                 */
                                drawerState.close()
                                navController.navigate(AppRoute.HomeDrawer.route) {
                                    popUpTo(AppRoute.HomeDrawer.route) { inclusive = true }
                                    launchSingleTop = true // preventing  creating multiple copies of Home
                                }
                            }
                        },
                        onProfile = {
                            scope.launch {
                                navController.navigate(AppRoute.ProfileDrawer.route) { launchSingleTop = true }
                                drawerState.close()
                            }
                        },
                        onFeedback = {
                            navController.navigate(AppRoute.PaginationDrawer.route)
                            Toast.makeText(context, "Feedback clicked", Toast.LENGTH_SHORT).show()
                            scope.launch { drawerState.close() }
                        },
                        onScanner = {
                            navController.navigate(AppRoute.ScannerDrawer.route)
                            Toast.makeText(context, "scanner clicked", Toast.LENGTH_SHORT).show()
                            scope.launch { drawerState.close() }
                        },
                        onCamera = {
                            navController.navigate(AppRoute.CameraDrawer.route)
                            Toast.makeText(context, "Camera clicked", Toast.LENGTH_SHORT).show()
                            scope.launch { drawerState.close() }
                        },
                        onLogout = {
                            DialogManager.showExitDialog(
                                onConfirm = { (context as? Activity)?.finish() },
                                onDismiss = { DialogManager.hideDialog() }
                            )
                        }
                    )
                }
            }
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text("Metered App", fontWeight = FontWeight.Bold) },
                        navigationIcon = {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(Icons.Default.Menu, contentDescription = "Menu")
                            }
                        },
                        actions = {
                            IconButton(onClick = {
                                Toast.makeText(context, "Search", Toast.LENGTH_SHORT).show()
                            }) {
                                Icon(Icons.Default.Search, contentDescription = "Search")
                            }
                        }
                    )
                },
                bottomBar = {
                    BottomNavigationBar(navController)
                }



            ) { padding ->
                Box(modifier = Modifier.padding(padding)) {
                    AppNavHost(navController)
                }
                DoubleBackToExit() // 👈 Add this here
               /* NavHost(
                    navController = navController,
                    startDestination = AppRoute.HomeDrawer.route,
                    modifier = Modifier.padding(padding)
                ) {
                    composable(AppRoute.HomeDrawer.route) { HomeScreen() }
                    composable(AppRoute.ProfileDrawer.route) { ProfileDrawer() }
                    composable(AppRoute.PaginationDrawer.route) { PaginationDrawer() }
                    composable(AppRoute.ScannerDrawer.route) { ScannerDrawer() }
                    composable(AppRoute.CameraDrawer.route) { CameraGalleryDrawer() }
                }*/
            }

            // ✅ Global exit dialog observer
            GlobalConfirmationDialog(
                showDialog = DialogManager.showExitDialog,
                title = "Logout",
                message = "Are you sure you want to logout?",
                confirmText = "Logout",
                dismissText = "Cancel",
                onConfirm = {
                    DialogManager.onConfirm?.invoke()
                    DialogManager.hideDialog()
                },
                onDismiss = {
                    DialogManager.onDismiss?.invoke()
                    DialogManager.hideDialog()
                }
            )
        }
    }

    @Composable
    fun NavigationApplication(){
        val navController = rememberNavController() // this navigation controller actually navigation remember state and composable remember actual state.
        NavHost(navController = navController, startDestination = "home") {//A container that displays the current destination.
            composable("home"){
                HomeDrawer()
            }
        }
    }
    @Composable
    fun DoubleBackToExit() {
        val context = LocalContext.current
        var backPressedOnce by remember { mutableStateOf(false) }

        // ✅ this is a composable
        BackHandler {

            if (backPressedOnce) {
                (context as? Activity)?.finish()
            } else {
                backPressedOnce = true
                Toast.makeText(context, "Press back again to exit", Toast.LENGTH_SHORT).show()

                // ✅ Delay must be inside a LaunchedEffect (Composable)

            }

        }
        // ✅ Reset backPressedOnce after 2 seconds if it's true
        if (backPressedOnce) {
            LaunchedEffect(key1 = backPressedOnce) {
                delay(2000)
                backPressedOnce = false
            }
        }
    }


}

    // 🔹 Drawer Menu
    @Composable
    fun DrawerMenu(
        /**
         * callback is a function argument
         * () -> Unit is the type
         * Takes no parameters
         * Returns Unit (nothing)
         */
        onHome: () -> Unit,
        onProfile: () -> Unit,
        onFeedback: () -> Unit,
        onScanner : () -> Unit,
        onCamera : () -> Unit,
        onLogout: () -> Unit,
    ) {
        val purple = colorResource(id = R.color.purple_500)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "Main Menu",
                color = MaterialTheme.colorScheme.primary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 20.dp)
            )

            DrawerItem(Icons.Default.Home, "Home", purple, onHome)
            DrawerItem(Icons.Default.Person, "Profile", purple, onProfile)
            DrawerItem(Icons.Default.ShoppingCart, "Feedback", purple, onFeedback)
            DrawerItem(Icons.Default.ShoppingCart, "Scanner", purple, onScanner)
            DrawerItem(Icons.Default.ShoppingCart, "onCamera", purple, onCamera)

            Spacer(modifier = Modifier.weight(1f))
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 8.dp),
                thickness = DividerDefaults.Thickness,
                color = DividerDefaults.color
            )
            DrawerItem(Icons.AutoMirrored.Filled.ExitToApp, "Logout", Color.Red, onLogout)
        }
    }

    @Composable
    fun DrawerItem(icon: ImageVector, label: String, color: Color, onClick: () -> Unit) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() }
                .padding(vertical = 12.dp, horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = icon, contentDescription = label, tint = color, modifier = Modifier.size(22.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = label, color = color, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
    }

    // 🔹 Navigation setup
    @Composable
    fun AppNavHost(navController: NavHostController) {
        NavHost(navController = navController, startDestination = "home") {
            composable("home") { HomeScreen() }
            composable("profile") { ProfileCompose() }
            composable("demo") { ColumnRow() }
            composable("feedback") { FeedbackScreen() }
            composable("settings") { SettingsScreen() }
            composable("settings") { SettingsScreen() }

            composable(AppRoute.HomeDrawer.route) { HomeDrawer() }
            composable(AppRoute.ProfileDrawer.route) { ProfileDrawer(navController) }
            composable(AppRoute.PaginationDrawer.route) { PaginationDrawer() }
            composable(AppRoute.ScannerDrawer.route) { ScannerDrawer() }
            composable(AppRoute.CameraDrawer.route) { CameraGalleryDrawer(navController) }
        }

    }

    // 🔹 Home Screen with timer loader
    @Composable
    fun HomeScreen(vm: BankViewModel = viewModel(factory = BankViewModelFactory("demo"))) {
        val uiState by vm.state.collectAsState()
        val stations = uiState.data?.data?.stations ?: emptyList()
        val scope = rememberCoroutineScope()
        val pagerState = rememberPagerState()
        var selectedTab by remember { mutableIntStateOf(0) }

        Box(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            if (stations.isEmpty()) {
                InternetChecker()
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    LoadingTimer(
                        durationMillis = 6000,
                        size = 100.dp,
                        strokeWidth = 6.dp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.height(16.dp))
                    Text(
                        "Fetching stations...",
                        fontSize = 16.sp,
                        color = Color.Gray,
                        fontWeight = FontWeight.Medium
                    )
                }
            } else {
                Column(Modifier.fillMaxSize()) {
                    ScrollableTabRow(selectedTabIndex = selectedTab) {
                        stations.forEachIndexed { index, station ->
                            Tab(
                                selected = selectedTab == index,
                                onClick = {
                                    selectedTab = index
                                    scope.launch { pagerState.animateScrollToPage(index) }
                                }
                            ) { Text(station.name, Modifier.padding(10.dp)) }
                        }
                    }

                    HorizontalPager(
                        count = stations.size,
                        state = pagerState,
                        modifier = Modifier.fillMaxWidth().height(160.dp).padding(top = 8.dp)
                    ) { page -> GradientCard(text = stations[page].name) }

                    Text(
                        "Stations",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(10.dp)
                    )

                    LazyColumn {
                        items(stations) { station ->
                            Card(Modifier.fillMaxWidth().padding(8.dp)) {
                                Row(
                                    Modifier.padding(16.dp).fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(station.name, fontSize = 16.sp)
                                }
                            }
                        }
                    }
                }
            }
        }
    }


//    @Composable fun ProfileScreen() { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("👤 Profile Screen", style = MaterialTheme.typography.headlineSmall) } }
//    @Composable fun FeedbackScreen() { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("💬 Feedback Screen", style = MaterialTheme.typography.headlineSmall) } }
    @Composable fun SettingsScreen() { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("⚙️ Settings Screen", style = MaterialTheme.typography.headlineSmall) } }

    @Composable
    fun GradientCard(text: String) {
        Box(
            modifier = Modifier.fillMaxWidth().height(150.dp).padding(horizontal = 12.dp, vertical = 8.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Brush.verticalGradient(colors = listOf(Color(0xFFFF5722), Color(0xFF890639), Color(0xFF430505))))
                .padding(16.dp)
        ) { Text(text, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp) }
    }

    // 🔹 Global Dialog
    @Composable
    fun GlobalConfirmationDialog(
        showDialog: Boolean,
        title: String = "Exit App",
        message: String = "Are you sure you want to exit?",
        confirmText: String = "Yes",
        dismissText: String = "Cancel",
        onConfirm: () -> Unit,
        onDismiss: () -> Unit
    ) {
        if (showDialog) {
            AlertDialog(
                onDismissRequest = onDismiss,
                title = { Text(title, style = MaterialTheme.typography.titleMedium) },
                text = { Text(message, style = MaterialTheme.typography.bodyMedium) },
                confirmButton = { TextButton(onClick = onConfirm) { Text(confirmText, color = Color.Red) } },
                dismissButton = { TextButton(onClick = onDismiss) { Text(dismissText) } },
                shape = RoundedCornerShape(16.dp),
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 6.dp
            )
        }
    }

    @Composable
    fun currentRoute(navController: NavHostController): String? {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        return navBackStackEntry?.destination?.route
    }

    @Composable
    fun InternetChecker() {
        val context = LocalContext.current
        var isConnected by remember { mutableStateOf(hasInternet(context)) }

        // Auto check network every 2 seconds
        LaunchedEffect(Unit) {
            while (true) {
                isConnected = hasInternet(context)
                delay(2000)
            }
        }

        if (!isConnected) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Red)
                    .padding(8.dp)
            ) {
                Text(
                    text = "No Internet Connection",
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

    }

    fun hasInternet(context: Context): Boolean {
        val connectivityManager =
            context.getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

@Composable
fun SnackbarExample() {
    // Step 1: Remember Snackbar state
    val snackbarHostState = remember { SnackbarHostState() }

    // Step 2: Use Scaffold with snackbarHost
    Scaffold(
        snackbarHost = {
            SnackbarHost(snackbarHostState){
                snackbarData ->Snackbar(
                    snackbarData,
                    shape = RoundedCornerShape(12),
                    containerColor = colorResource(R.color.purple_500),
                    contentColor = colorResource(R.color.teal_200),
                    actionColor = colorResource(R.color.red)
                )

            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            // Step 3: Button to show snackbar
            Button(onClick = {
                // Show snackbar inside a coroutine
                CoroutineScope(Dispatchers.Main).launch {
                    snackbarHostState.showSnackbar(
                        message = "Hello from Snackbar 👋",
                        actionLabel = "OK"
                    )
                }
            }) {
                Text("Show Snackbar")
            }
        }
    }
}


