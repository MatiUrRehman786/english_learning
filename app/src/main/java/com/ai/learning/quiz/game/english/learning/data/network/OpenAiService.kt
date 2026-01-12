package com.ai.learning.quiz.game.english.learning.data.network

import com.ai.learning.quiz.game.english.learning.data.api_request.ChatRequest
import com.ai.learning.quiz.game.english.learning.data.api_request.SpeechRequest
import com.ai.learning.quiz.game.english.learning.data.api_response.ChatCompletionResponse
import com.ai.learning.quiz.game.english.learning.data.api_response.SpeechToTextResponse
import com.ai.learning.quiz.game.english.learning.domain.entities.ChatRequestEntity
import com.ai.learning.quiz.game.english.learning.domain.entities.SpeechRequestEntity
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface OpenAiService {


    @Headers("Content-Type: application/json")
    @POST("v1/audio/speech")
    suspend fun generateSpeech(
        @Header("Authorization") authToken: String,  // Pass the token here
        @Body request: SpeechRequestEntity,
    ): Response<ResponseBody?>


    @Multipart
    @POST("v1/audio/transcriptions")
    suspend fun transcribeAudio(
        @Header("Authorization") authToken: String, // Pass the token here
        @Part file: MultipartBody.Part, // Audio file
        @Part("model") model: RequestBody // Model name
    ): Response<SpeechToTextResponse>

    @Headers("Content-Type: application/json")
    @POST("v1/chat/completions")
    suspend fun getChatCompletion(
        @Header("Authorization") authToken: String,
        @Body request: ChatRequestEntity
    ): Response<ChatCompletionResponse>


}