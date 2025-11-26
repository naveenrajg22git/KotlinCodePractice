package com.metered.kotlinpractice.utils

sealed class AppRoute(val route : String){
    object HomeDrawer : AppRoute("home")
    object ProfileDrawer : AppRoute("profileDrawer")
    object PaginationDrawer : AppRoute("paginationDrawer")
    object ScannerDrawer : AppRoute("scannerDrawer")
    object CameraDrawer : AppRoute("cameraDrawer")
}