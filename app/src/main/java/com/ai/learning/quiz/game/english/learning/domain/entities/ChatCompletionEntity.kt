package com.ai.learning.quiz.game.english.learning.domain.entities


data class ChatCompletionEntity(
    val id: String,
    val `object`: String,
    val created: Long,
    val model: String,
    val choices: List<ChoiceEntity>,
    val usage: UsageEntity
)

data class ChoiceEntity(
    val index: Int,
    val message: MessageEntity,
    val logprobs: Any?,
    val finish_reason: String
)

data class MessageEntity(
    val role: String,
    val content: String,
)

data class UsageEntity(
    val prompt_tokens: Int,
    val completion_tokens: Int,
    val total_tokens: Int,
    val prompt_tokens_details: PromptTokensDetailsEntity,
    val completion_tokens_details: CompletionTokensDetailsEntity
)

data class PromptTokensDetailsEntity(
    val cached_tokens: Int
)

data class CompletionTokensDetailsEntity(
    val reasoning_tokens: Int,
    val accepted_prediction_tokens: Int,
    val rejected_prediction_tokens: Int
)