package com.ai.learning.quiz.game.english.learning.data.api_request

data class SpeechRequest(
    val model: String = "tts-1",
    val input: String,
    val voice: String = "alloy"
)
