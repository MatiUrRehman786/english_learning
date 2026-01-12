package com.ai.learning.quiz.game.english.learning.data.repository

import android.util.Log
import com.ai.learning.quiz.game.english.learning.data.api_request.ChatRequest
import com.ai.learning.quiz.game.english.learning.data.api_request.Message
import com.ai.learning.quiz.game.english.learning.data.api_request.SpeechRequest
import com.ai.learning.quiz.game.english.learning.data.api_response.ChatCompletionResponse
import com.ai.learning.quiz.game.english.learning.data.api_response.SpeechToTextResponse
import com.ai.learning.quiz.game.english.learning.data.mapper.ChatRequestMapper
import com.ai.learning.quiz.game.english.learning.data.mapper.SpeechRequestMapper
import com.ai.learning.quiz.game.english.learning.data.network.OpenAiService
import com.ai.learning.quiz.game.english.learning.domain.entities.MessageEntity
import com.ai.learning.quiz.game.english.learning.domain.repository.OpenAiRepository
import com.ai.learning.quiz.game.english.learning.enums.NetworkApiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.ResponseBody
import java.io.File
import javax.inject.Inject

class OpenAIRepositoryImplementation @Inject constructor(private val openAiService: OpenAiService,
                                                         private val speechRequestMapper : SpeechRequestMapper,
                                                         private val chatRequestMapper : ChatRequestMapper) : OpenAiRepository{


    override suspend fun postSpeechToText(apiKey: String, filePath: String) : Flow<NetworkApiState<SpeechToTextResponse?>> {
        return flow {
            val filePart = prepareFilePart(filePath)
            val modelPart = createModelPart("whisper-1")

            // Call API
            val response = openAiService.transcribeAudio(
                authToken = apiKey,
                file = filePart,
                model = modelPart
            )

            if (response.isSuccessful) {
                if (response.body() != null) {
                    emit(NetworkApiState.Success(response.body()))
                } else {
                    emit(NetworkApiState.Error("No data found"))
                }
            } else {
                Log.e("DEV TAG", "postTextToSpeech: NetworkRepo Not Success ${response.code()}: ${response.message()} " )
                emit(NetworkApiState.Error("Error ${response.code()}: ${response.message()}"))
            }
        }.catch {
            emit(NetworkApiState.Error(it.localizedMessage?.toString() ?: ""))
        }.flowOn(Dispatchers.IO)

    }

    override suspend fun postRequestChatCompletion(apiKey: String, messages: List<Message>): Flow<NetworkApiState<ChatCompletionResponse?>> {
        return flow {
            val request = chatRequestMapper.toEntity(ChatRequest(model = "gpt-4o", messages = messages))

            // Make the API call
            val response = openAiService.getChatCompletion(
                authToken = apiKey,
                request = request
            )

            // Check for success or failure
            if (response.isSuccessful) {
                response.body()?.let { responseBody ->

                    emit(NetworkApiState.Success(responseBody))
                } ?: emit(NetworkApiState.Error("No response data available"))
            } else {
                // Handle API error
                val errorMsg = "Error ${response.code()}: ${response.message()}"
                println("Error: $errorMsg")
                emit(NetworkApiState.Error(errorMsg))
            }
        }.catch { exception ->
            // Handle exceptions and emit error state
            emit(NetworkApiState.Error(exception.localizedMessage ?: "Unknown Error"))
        }.flowOn(Dispatchers.IO)
    }

    override suspend fun generateSpeechToFile(apiKey: String, text: String, outputFilePath: String): Flow<NetworkApiState<ResponseBody?>> {
        return flow {
            val request = speechRequestMapper.toEntity(SpeechRequest(model = "tts-1", input = text, voice = "alloy"))

            val response = openAiService.generateSpeech(authToken = apiKey, request = request)

            if (response.isSuccessful) {

                emit(NetworkApiState.Success(response.body()))
                response.body()?.let { _ ->
                } ?: emit(NetworkApiState.Error("No audio data found"))
            } else {
                emit(NetworkApiState.Error("Error ${response.code()}: ${response.message()}"))
            }
        }.catch { exception ->
            emit(NetworkApiState.Error(exception.localizedMessage ?: "Unknown error"))
        }.flowOn(Dispatchers.IO)
    }


    private fun prepareFilePart(filePath: String): MultipartBody.Part {
        val file = File(filePath)
        val requestFile = RequestBody.create("audio/mpeg".toMediaTypeOrNull(), file)
        return MultipartBody.Part.createFormData("file", file.name, requestFile)
    }

    private fun createModelPart(modelName: String): RequestBody {
        return RequestBody.create("text/plain".toMediaTypeOrNull(), modelName)
    }

}
