package com.kindo.carrompro.core

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import kotlinx.coroutines.flow.first

class StatsManager(private val context: Context) {
    private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "carrom_stats")

    private val winsKey = intPreferencesKey("wins")
    private val lossesKey = intPreferencesKey("losses")
    private val totalGamesKey = intPreferencesKey("total_games")

    suspend fun recordWin() {
        context.dataStore.edit { preferences ->
            preferences[winsKey] = (preferences[winsKey] ?: 0) + 1
            preferences[totalGamesKey] = (preferences[totalGamesKey] ?: 0) + 1
        }
    }

    suspend fun recordLoss() {
        context.dataStore.edit { preferences ->
            preferences[lossesKey] = (preferences[lossesKey] ?: 0) + 1
            preferences[totalGamesKey] = (preferences[totalGamesKey] ?: 0) + 1
        }
    }

    suspend fun getStats(): Pair<Int, Int> {
        val prefs = context.dataStore.data.first()
        val wins = prefs[winsKey] ?: 0
        val losses = prefs[lossesKey] ?: 0
        return Pair(wins, losses)
    }
}
