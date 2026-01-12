package com.ai.learning.quiz.game.english.learning.domain.entities

data class ChatRequestEntity(  val model: String, val messages: List<ChatMessageEntity>)

data class ChatMessageEntity(
    val role: String,
    val content: String
)