package com.ai.learning.quiz.game.english.learning.ui.view_models
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ai.learning.quiz.game.english.learning.data.repository.AiLearningTranslationRepository
import com.ai.learning.quiz.game.english.learning.generic_classes.DataTranslationState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AiLearningTranslationViewModel @Inject constructor(private val translationRepository: AiLearningTranslationRepository) : ViewModel() {

    fun translateText(text: String, toLanguage: String, fromLanguage: String) : StateFlow<DataTranslationState<String>> {

         val translationResult = MutableStateFlow<DataTranslationState<String>>(DataTranslationState.Loading)

            viewModelScope.launch {
                translationRepository.getAiTranslatedText(text, toLanguage, fromLanguage)
                    .catch { e ->
                        translationResult.emit(DataTranslationState.Error(e.message ?: "Unknown error"))
                    }
                    .collect { result ->
                        Log.e("DEV TAG", "translateText: TranslationViewModel $result")
                        translationResult.emit(result)
                    }
            }

        return translationResult
    }

}
