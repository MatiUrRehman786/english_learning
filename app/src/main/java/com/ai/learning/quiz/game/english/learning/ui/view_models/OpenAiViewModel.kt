package com.ai.learning.quiz.game.english.learning.ui.view_models

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ai.learning.quiz.game.english.learning.data.api_request.Message
import com.ai.learning.quiz.game.english.learning.data.api_response.ChatCompletionResponse
import com.ai.learning.quiz.game.english.learning.data.api_response.SpeechToTextResponse
import com.ai.learning.quiz.game.english.learning.domain.use_case.ChatCompletionUseCase
import com.ai.learning.quiz.game.english.learning.domain.use_case.GenerateSpeechToFileUseCase
import com.ai.learning.quiz.game.english.learning.domain.use_case.SpeechToTextUseCase
import com.ai.learning.quiz.game.english.learning.enums.NetworkApiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import okhttp3.ResponseBody
import javax.inject.Inject

@HiltViewModel
class OpenAiViewModel @Inject constructor(private val speechToTextUseCase: SpeechToTextUseCase,
                                          private val chatCompletionUseCase: ChatCompletionUseCase,
                                          private val generateSpeechToFileUseCase: GenerateSpeechToFileUseCase): ViewModel() {

    fun postSpeechToText(apiKey: String, filePath: String) : StateFlow<NetworkApiState<SpeechToTextResponse>?> {
        val _stateOpenApi = MutableStateFlow<NetworkApiState<SpeechToTextResponse>?>(null)

        viewModelScope.launch {
            _stateOpenApi.value = NetworkApiState.Loading
            speechToTextUseCase(apiKey,filePath)
                .catch { e ->
                    // Handle or log the exception here
                    Log.e("TAG", "postTextToSpeech: Viewmodel exception $e")
                    _stateOpenApi.value = NetworkApiState.Error(e.message ?: "Unknown error")

                }.collect {
                    Log.e("TAG", "postTextToSpeech: Viewmodel data  $it")
                    _stateOpenApi.value = it as NetworkApiState<SpeechToTextResponse>
                }
        }
        return _stateOpenApi
    }
    fun postRequestChatCompletion(apiKey: String, messages: ArrayList<Message>) : StateFlow<NetworkApiState<ChatCompletionResponse>?>{
        val _stateChatOpenApi = MutableStateFlow<NetworkApiState<ChatCompletionResponse>?>(null)
        viewModelScope.launch {
            _stateChatOpenApi.value = NetworkApiState.Loading
            chatCompletionUseCase(apiKey,messages).catch { e ->
                    // Handle or log the exception here
                    Log.e("TAG", "postTextToSpeech: Viewmodel exception $e")
                    _stateChatOpenApi.value = NetworkApiState.Error(e.message ?: "Unknown error")

                }.collect {
                    Log.e("TAG", "postTextToSpeech: Viewmodel data  $it")
                    _stateChatOpenApi.value = it as NetworkApiState<ChatCompletionResponse>
                }
        }

        return _stateChatOpenApi
    }

    fun generateSpeechToFile(apiKey: String, text: String) : StateFlow<NetworkApiState<ResponseBody>?>{
        val _stateSpeechApi = MutableStateFlow<NetworkApiState<ResponseBody>?>(null)

        viewModelScope.launch {
            generateSpeechToFileUseCase(apiKey, text, "path/to/speech.mp3").catch { e ->
                Log.e("TAG", "postTextToSpeech: Viewmodel exception $e")
                _stateSpeechApi.value = NetworkApiState.Error(e.message ?: "Unknown error")

            }.collect{
                Log.e("TAG", "postTextToSpeech: Viewmodel data  $it")
                _stateSpeechApi.value = it as NetworkApiState<ResponseBody>
            }

        }
        return _stateSpeechApi
    }

}