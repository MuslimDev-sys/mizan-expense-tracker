package com.finflow.expensetracker.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.preferencesDataStoreFile
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

/**
 * Builds the Preferences DataStore that holds the user settings.
 */
object SettingsDataStore {

    const val FILE_NAME = "user_settings"

    fun create(context: Context, scope: CoroutineScope): DataStore<Preferences> =
        PreferenceDataStoreFactory.create(
            scope = scope,
            produceFile = { context.preferencesDataStoreFile(FILE_NAME) }
        )

    fun scope(): CoroutineScope = CoroutineScope(Dispatchers.IO + SupervisorJob())
}
