package com.ai.learning.quiz.game.english.learning.ui.view_models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ai.learning.quiz.game.english.learning.domain.entities.ChatBotHistory
import com.ai.learning.quiz.game.english.learning.domain.use_case.GetChatBotHistoryUseCase
import com.ai.learning.quiz.game.english.learning.domain.use_case.SaveChatBotHistoryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatBotViewModel @Inject constructor(private val saveChatbotHistoryUseCase: SaveChatBotHistoryUseCase,
                                           private val getChatbotHistoryUseCase: GetChatBotHistoryUseCase) : ViewModel() {

     fun saveHistory(chatBotHistory: ChatBotHistory){
         viewModelScope.launch {
             saveChatbotHistoryUseCase(chatBotHistory)
         }
     }

    val getAllHistory: StateFlow<List<ChatBotHistory>> =
        getChatbotHistoryUseCase().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())


}