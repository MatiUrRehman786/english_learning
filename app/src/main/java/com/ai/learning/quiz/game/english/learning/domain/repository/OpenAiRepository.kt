package com.ai.learning.quiz.game.english.learning.domain.repository

import com.ai.learning.quiz.game.english.learning.data.api_request.Message
import com.ai.learning.quiz.game.english.learning.data.api_response.ChatCompletionResponse
import com.ai.learning.quiz.game.english.learning.data.api_response.SpeechToTextResponse
import com.ai.learning.quiz.game.english.learning.domain.entities.MessageEntity
import com.ai.learning.quiz.game.english.learning.enums.NetworkApiState
import kotlinx.coroutines.flow.Flow
import okhttp3.ResponseBody

interface OpenAiRepository {

    suspend fun postSpeechToText(apiKey: String, filePath: String) : Flow<NetworkApiState<SpeechToTextResponse?>>

    suspend fun postRequestChatCompletion(apiKey: String, messages: List<Message>): Flow<NetworkApiState<ChatCompletionResponse?>>

    suspend fun generateSpeechToFile(apiKey: String, text: String, outputFilePath: String): Flow<NetworkApiState<ResponseBody?>>


}