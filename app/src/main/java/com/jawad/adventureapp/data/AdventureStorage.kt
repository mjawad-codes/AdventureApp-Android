package com.jawad.adventureapp.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.jawad.adventureapp.model.Adventure
import kotlinx.coroutines.flow.first

val Context.dataStore by preferencesDataStore(name = "adventure_prefs")

val ADVENTURES_KEY = stringPreferencesKey("adventures_json")

suspend fun saveAdventures(context: Context, adventures: List<Adventure>) {
    val jsonString = Gson().toJson(adventures)

    context.dataStore.edit { preferences ->
        preferences[ADVENTURES_KEY] = jsonString
    }
}

suspend fun loadAdventures(context: Context): List<Adventure> {
    val preferences = context.dataStore.data.first()
    val jsonString = preferences[ADVENTURES_KEY]

    return if (jsonString != null) {
        try {
            val type = object : TypeToken<List<Adventure>>() {}.type
            Gson().fromJson(jsonString, type) ?: emptyList()
        } catch (_: Exception) {
            emptyList()
        }
    } else {
        emptyList()
    }
}