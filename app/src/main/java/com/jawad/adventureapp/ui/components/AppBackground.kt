package com.jawad.adventureapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import com.jawad.adventureapp.ui.theme.AppBackgroundBottom
import com.jawad.adventureapp.ui.theme.AppBackgroundTop

@Composable
fun AppBackground(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(AppBackgroundTop, AppBackgroundBottom)
                )
            )
    ) {
        content()
    }
}