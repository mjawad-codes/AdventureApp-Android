package com.jawad.adventureapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.jawad.adventureapp.ui.screens.AdventureApp
import com.jawad.adventureapp.ui.theme.AppColors

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme(colorScheme = AppColors) {
                AdventureApp()
            }
        }
    }
}