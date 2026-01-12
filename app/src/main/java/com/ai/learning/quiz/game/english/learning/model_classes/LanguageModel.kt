package com.ai.learning.quiz.game.english.learning.model_classes

data class LanguageModel(
    val languageName: String,
    val languageCode: String,
    val supportedCode: String,
    val position: Int,
    val countryCode: String,
)