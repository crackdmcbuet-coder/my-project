package com.alquranicruqyahhealing.poralekha.feature.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * Stub — owned by the onboarding feature. Shown instead of the app while the `onboardingDone`
 * setting is false. Save what the student enters (name, exam, goal…) through SettingsRepository,
 * then call [onDone]: the activity sets `onboardingDone` and switches to the app.
 */
@Composable
fun OnboardingScreen(onDone: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("পড়ালেখা", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = onDone) { Text("শুরু করো") }
    }
}
