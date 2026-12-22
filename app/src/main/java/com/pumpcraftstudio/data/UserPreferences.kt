package com.pumpcraftstudio.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

//Creo un datastore: i dati finiscono in un file nella memoria privata dell'app
private val Context.datastore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class UserPreferences(private val context: Context) {
    //Chiave del tutorial
    private val tutorialSeenKey = booleanPreferencesKey("tutorial_seen")

    //Il Flow mi permette di tenere traccia se il tutorial è stato o meno visto
    val tutorialSeen: Flow<Boolean> = context.datastore.data.map { preferences ->
        preferences[tutorialSeenKey] ?: false
    }

    //Tutorial segnato come visto, visibile poi solo dalle impostazioni
    suspend fun setTutorialSeen() {
        context.datastore.edit { settings ->
            settings[tutorialSeenKey] = true
        }
    }
}