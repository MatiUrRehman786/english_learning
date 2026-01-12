package com.ai.learning.quiz.game.english.learning.utils

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.ai.learning.quiz.game.english.learning.model_classes.LanguageModel
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.DATA_STORE_NAME
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.FROM_LANGUAGE_MODEL_KEY
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.TO_LANGUAGE_MODEL_KEY

import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

private val Context.dataStore by preferencesDataStore(DATA_STORE_NAME)

class AppDataStore @Inject constructor(private var context: Context)  {

    private val gson = Gson()


    suspend fun saveFromLanguageModelToDataStore(languageModel: LanguageModel) {
        val languageModelJson = gson.toJson(languageModel)
        context.dataStore.edit { preferences ->
            preferences[FROM_LANGUAGE_MODEL_KEY] = languageModelJson
        }
    }

    suspend fun saveToLanguageModelToDataStore(languageModel: LanguageModel) {
        val languageModelJson = gson.toJson(languageModel)
        context.dataStore.edit { preferences ->
            preferences[TO_LANGUAGE_MODEL_KEY] = languageModelJson
        }
    }

    val getFromLanguageModelFromDataStore: Flow<LanguageModel> = context.dataStore.data.map { preferences ->
        val languageModelJson = preferences[FROM_LANGUAGE_MODEL_KEY] ?: ""
        if (languageModelJson.isNotEmpty()) {
            gson.fromJson(languageModelJson, LanguageModel::class.java)
        } else {
            // Default value if no language is found
            LanguageModel("English", "en", "en-US", 21, "US")
        }
    }

    val getToLanguageModelFromDataStore: Flow<LanguageModel> = context.dataStore.data.map { preferences ->
        val languageModelJson = preferences[TO_LANGUAGE_MODEL_KEY] ?: ""
        if (languageModelJson.isNotEmpty()) {
            gson.fromJson(languageModelJson, LanguageModel::class.java)
        } else {

            LanguageModel("Spanish", "es", "es-ES", 88, "ES")
        }
    }
}
