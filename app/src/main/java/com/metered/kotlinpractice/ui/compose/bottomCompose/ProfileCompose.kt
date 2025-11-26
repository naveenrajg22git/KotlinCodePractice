package com.metered.kotlinpractice.ui.compose.bottomCompose

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.IntentFilter
import android.content.IntentSender
import android.location.LocationManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority
import com.metered.kotlinpractice.ui.receiver.GpsStatusReceiver
import kotlinx.coroutines.delay

@Composable
fun ProfileCompose() {
    Surface(color = Color.White, modifier = Modifier.fillMaxSize()) { // Surface about the background color
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Surface(color = Color.Blue, modifier = Modifier.wrapContentSize(align = Alignment.BottomEnd)) {
                Text("👤 Profile", style = MaterialTheme.typography.headlineLarge, modifier = Modifier.wrapContentSize())
                LocationPermissionAndGPS()
            }

        }
    }
}

@Composable
fun LocationPermissionAndGPS() {
    val context = LocalContext.current
    val activity = context as? Activity
    val locationPermission = Manifest.permission.ACCESS_FINE_LOCATION
    var gpsEnabled by remember { mutableStateOf(isGPSEnabled(context)) }

    val gpsReceiver = remember {
        GpsStatusReceiver { enabled ->
            gpsEnabled = enabled
            if (!enabled) {
                // GPS turned OFF
                activity?.let { checkAndEnableLocation(it) }
            } else {
                Toast.makeText(context, "✅ GPS turned ON", Toast.LENGTH_SHORT).show()
            }
        }
    }

    DisposableEffect(Unit) {
        val filter = IntentFilter(LocationManager.PROVIDERS_CHANGED_ACTION)
        context.registerReceiver(gpsReceiver, filter)
        onDispose { context.unregisterReceiver(gpsReceiver) }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            Toast.makeText(context, "✅ Permission granted", Toast.LENGTH_SHORT).show()
            activity?.let { checkAndEnableLocation(it) }
        } else {
            Toast.makeText(context, "❌ Permission denied", Toast.LENGTH_SHORT).show()
        }
    }

    // 🔁 Keep monitoring GPS status (poll every 2 seconds)
    LaunchedEffect(Unit) {
        while (true) {
            val enabled = isGPSEnabled(context)
            if (!enabled && gpsEnabled != enabled) {
                gpsEnabled = false
                activity?.let { checkAndEnableLocation(it) } // show dialog if turned off
            } else if (enabled && gpsEnabled != enabled) {
                gpsEnabled = true
                Toast.makeText(context, "✅ GPS turned ON", Toast.LENGTH_SHORT).show()
            }
            delay(2000)
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = { permissionLauncher.launch(locationPermission) }) {
            Text("Request Location Permission")
        }
    }
}

fun checkAndEnableLocation(activity: Activity) {
    val locationRequest = try {
        LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY,
            1000L
        ).build()
    } catch (e: NoSuchMethodError) {
        @Suppress("DEPRECATION")
        com.google.android.gms.location.LocationRequest.create().apply {
            priority = com.google.android.gms.location.LocationRequest.PRIORITY_HIGH_ACCURACY
            interval = 1000L
        }
    }

    val builder = LocationSettingsRequest.Builder()
        .addLocationRequest(locationRequest)
        .setAlwaysShow(true)

    val client = LocationServices.getSettingsClient(activity)
    val task = client.checkLocationSettings(builder.build())

    task.addOnSuccessListener {
        Toast.makeText(activity, "✅ Location already ON", Toast.LENGTH_SHORT).show()
    }

    task.addOnFailureListener { exception ->
        if (exception is ResolvableApiException) {
            try {
                exception.startResolutionForResult(activity, 123)
            } catch (e: IntentSender.SendIntentException) {
                e.printStackTrace()
            }
        } else {
            Toast.makeText(activity, "⚠️ Location unavailable", Toast.LENGTH_SHORT).show()
        }
    }
}

// Utility to check GPS state
fun isGPSEnabled(context: Context): Boolean {
    val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
    return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)
}

@Preview(showBackground = true)
@Composable
fun PreviewProfile() {
    ProfileCompose()
}
