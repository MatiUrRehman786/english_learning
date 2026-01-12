package com.ai.learning.quiz.game.english.learning.generic_classes

sealed class DataTranslationState<out T>  {

    data object Loading : DataTranslationState<Nothing>()
    data object Empty : DataTranslationState<Nothing>()
    data class Success<out T>(val data : T) : DataTranslationState<T>()
    data class Error(val error: String) : DataTranslationState<Nothing>()

}