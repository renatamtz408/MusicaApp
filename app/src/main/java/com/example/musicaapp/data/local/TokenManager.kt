package com.example.musicaapp.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "musica_session")

class TokenManager(private val context: Context) {
    private val tokenKey = stringPreferencesKey("jwt_token")

    val token: Flow<String?> = context.dataStore.data.map {it[tokenKey] }

    suspend fun saveToken(token: String) {
        context.dataStore.edit {
            it[tokenKey] = token
        }
    }

    suspend fun clearToken() {
        context.dataStore.edit { it.clear()
        }
    }
}