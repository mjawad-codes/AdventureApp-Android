package com.jawad.adventureapp.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.jawad.adventureapp.data.loadAdventures
import com.jawad.adventureapp.data.saveAdventures
import com.jawad.adventureapp.model.Adventure
import com.jawad.adventureapp.ui.components.AppBackground
import kotlinx.coroutines.launch

@Composable
fun AdventureApp() {
    var currentScreen by remember { mutableStateOf("welcome") }
    var selectedAdventure by remember { mutableStateOf<Adventure?>(null) }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val adventures = remember { mutableStateListOf<Adventure>() }

    LaunchedEffect(Unit) {
        val savedAdventures = loadAdventures(context)

        if (savedAdventures.isNotEmpty()) {
            adventures.clear()
            adventures.addAll(savedAdventures)
        } else {
            adventures.addAll(
                listOf(
                    Adventure(
                        title = "Forest Walk",
                        emoji = "🌲",
                        minutes = 30,
                        description = "Take a peaceful walk among the trees."
                    ),
                    Adventure(
                        title = "Coffee Break",
                        emoji = "☕",
                        minutes = 20,
                        description = "Visit a cozy cafe and enjoy a warm drink."
                    ),
                    Adventure(
                        title = "Beach Sunset",
                        emoji = "🌅",
                        minutes = 45,
                        description = "Watch the sunset and relax by the water."
                    )
                )
            )
        }
    }

    AppBackground {
        when (currentScreen) {
            "welcome" -> WelcomeScreen(
                onStartClick = { currentScreen = "list" }
            )

            "list" -> AdventureListScreen(
                adventures = adventures,
                onAddClick = { currentScreen = "add" },
                onAdventureClick = { adventure ->
                    selectedAdventure = adventure
                    currentScreen = "detail"
                }
            )

            "add" -> AddAdventureScreen(
                onBackClick = { currentScreen = "list" },
                onSaveClick = { newAdventure ->
                    adventures.add(newAdventure)

                    scope.launch {
                        saveAdventures(context, adventures.toList())
                    }

                    currentScreen = "list"
                }
            )

            "detail" -> selectedAdventure?.let { adventure ->
                AdventureDetailScreen(
                    adventure = adventure,
                    onBackClick = { currentScreen = "list" },
                    onToggleCompleted = {
                        val index = adventures.indexOf(adventure)

                        if (index != -1) {
                            val updated = adventure.copy(
                                completed = !adventure.completed
                            )

                            adventures[index] = updated
                            selectedAdventure = updated

                            scope.launch {
                                saveAdventures(context, adventures.toList())
                            }
                        }
                    },
                    onDeleteClick = {
                        adventures.remove(adventure)

                        scope.launch {
                            saveAdventures(context, adventures.toList())
                        }

                        selectedAdventure = null
                        currentScreen = "list"
                    }
                )
            }
        }
    }
}