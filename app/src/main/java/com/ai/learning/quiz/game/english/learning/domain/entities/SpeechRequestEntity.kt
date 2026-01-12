package com.ai.learning.quiz.game.english.learning.domain.entities

data class SpeechRequestEntity(val model: String = "tts-1", val input: String, val voice: String = "alloy")