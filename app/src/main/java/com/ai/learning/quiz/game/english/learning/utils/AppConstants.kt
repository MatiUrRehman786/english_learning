package com.ai.learning.quiz.game.english.learning.utils

import androidx.datastore.preferences.core.stringPreferencesKey

object AppConstants {


//    const val CHAT_BOT_AUTH_TOKEN = "Bearer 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"
    const val CHAT_BOT_AUTH_TOKEN = "Bearer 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"

    const val DATA_STORE_NAME = "AI_LEARNING_DATASTORE"

    val FROM_LANGUAGE_MODEL_KEY = stringPreferencesKey("FROM_LANGUAGE_MODEL_KEY")

    val TO_LANGUAGE_MODEL_KEY = stringPreferencesKey("TO_LANGUAGE_MODEL_KEY")

    const val CATEGORY_MODEL = "CATEGORY_MODEL"

    const val GRAMMAR_WORD = "GRAMMAR_WORD"

    const val GRAMMAR_PHRASE = "GRAMMAR_PHRASE"

    const val GRAMMAR_QUIZ = "GRAMMAR_QUIZ"

    const val FORMAT_CS = "UTF-8"

    var SELECTED_LANG_LOCALE = "es"

    var SELECTED_LANG_SUPPORTED_CODE = "es-ES"

    var LEVEL_NUMBER = "LEVEL_NUMBER"

    const val  DATABASE_NAME = "AI_LEARNING_DB"

    const val REQUEST_ID_MULTIPLE_PERMISSIONS = 7

    const val IS_FOR_QUIZ_LEVEL = "IS_FOR_QUIZ_LEVEL"

    const val IS_SHOW_ON_BOARDINGS = "IS_SHOW_ON_BOARDINGS"

    const val GAME_SCORE = "GAME_SCORE"

    const val QUIZ_SCORE = "QUIZ_SCORE"

    const val APP_OPEN_SPLASH_AD_CONTROLLER = "APP_OPEN_SPLASH_AD_CONTROLLER"

    const val INTERSTITIAL_AD_CONTROLLER = "INTERSTITIAL_AD_CONTROLLER"

    const val BANNER_AD_CONTROLLER = "BANNER_AD_CONTROLLER"


}