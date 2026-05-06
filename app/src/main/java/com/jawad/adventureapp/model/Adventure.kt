package com.jawad.adventureapp.model

data class Adventure(
    val title: String,
    val emoji: String,
    val minutes: Int,
    val description: String,
    val completed: Boolean = false
)