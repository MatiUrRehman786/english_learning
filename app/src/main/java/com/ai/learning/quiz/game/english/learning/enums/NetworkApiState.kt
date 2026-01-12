package com.ai.learning.quiz.game.english.learning.enums

sealed class NetworkApiState<out T> {
    data object Loading : NetworkApiState<Nothing>()
    data class Success<out T>(val data : T) : NetworkApiState<T>()
    data class Error(val error: String) : NetworkApiState<Nothing>()
}