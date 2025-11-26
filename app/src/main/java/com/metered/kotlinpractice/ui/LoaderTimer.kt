package com.metered.kotlinpractice.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun LoadingTimer(
    durationMillis: Int = 5000,
    size: Dp = 80.dp,
    strokeWidth: Dp = 6.dp,
    color: Color = MaterialTheme.colorScheme.primary,
) {
    var progress by remember { mutableStateOf(0f) }
    var seconds by remember { mutableStateOf(0) }

    // Smooth animation state
    val animatedProgress by animateFloatAsState(targetValue = progress, label = "progress")

    LaunchedEffect(Unit) {
        val frameDelay = 100L
        val totalSteps = durationMillis / frameDelay
        for (i in 1..totalSteps) {
            progress = i / totalSteps.toFloat()
            seconds = (i * frameDelay / 1000).toInt()
            delay(frameDelay)
        }
    }

    Box(
        modifier = Modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            progress = animatedProgress,
            color = color,
            strokeWidth = strokeWidth,
            modifier = Modifier.size(size)
        )
        Text(
            text = "${seconds}s",
            color = color,
            fontSize = 18.sp
        )
    }
}
