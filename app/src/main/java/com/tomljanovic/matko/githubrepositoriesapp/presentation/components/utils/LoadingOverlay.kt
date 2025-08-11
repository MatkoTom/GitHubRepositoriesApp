package com.tomljanovic.matko.githubrepositoriesapp.presentation.components.utils

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

// A custom loading dialog composable.
@Composable
fun LoadingDialog() {
    Dialog(
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        ),
        onDismissRequest = {}
    ) {
        LoadingScreen()
    }
}

@Composable
fun LoadingScreen(
    modifier: Modifier = Modifier,
    circularProgressIndicatorModifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            modifier = circularProgressIndicatorModifier
                .size(50.dp),
            color = MaterialTheme.colorScheme.onBackground,
            strokeWidth = 5.dp
        )
    }
}