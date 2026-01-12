package com.ai.learning.quiz.game.english.learning.data.api_response

data class ChatCompletionResponse(
    val id: String,
    val `object`: String,
    val created: Long,
    val model: String,
    val choices: List<Choice>,
    val usage: Usage
)

data class Choice(
    val index: Int,
    val message: MessageResponse,
    val logprobs: Any?,
    val finish_reason: String
)

data class MessageResponse(
    val role: String,
    val content: String,
    val refusal: String?
)

data class Usage(
    val prompt_tokens: Int,
    val completion_tokens: Int,
    val total_tokens: Int,
    val prompt_tokens_details: PromptTokensDetails,
    val completion_tokens_details: CompletionTokensDetails
)

data class PromptTokensDetails(
    val cached_tokens: Int
)

data class CompletionTokensDetails(
    val reasoning_tokens: Int,
    val accepted_prediction_tokens: Int,
    val rejected_prediction_tokens: Int
)
