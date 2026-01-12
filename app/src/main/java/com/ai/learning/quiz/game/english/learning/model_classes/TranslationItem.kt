package com.ai.learning.quiz.game.english.learning.model_classes

data class TranslationItem(val fromLanguageText: String, val toLanguageText: String,
                           val fromLangSpeakerResId: Int, val toLangSpeakerResId: Int,
                           val onFromSpeakerClicked: () -> Unit, val onToSpeakerClicked: () -> Unit)
