package com.example.splashscreen

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {
    // Alpha state for fade-in animation
    var alpha by remember { mutableStateOf(0f) }

    // Animate alpha from 0f to 1f in 1.5 seconds
    val animatedAlpha = animateFloatAsState(
        targetValue = alpha,
        animationSpec = tween(durationMillis = 1500)
    )

    // Launch effect for animation and navigation
    LaunchedEffect(Unit) {
        alpha = 1f           // start fade-in
        delay(3000)          // wait 3 seconds total
        navController.navigate("main_screen") {
            popUpTo("splash_screen") { inclusive = true }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center

    ) {
    }


    }


