package com.ai.learning.quiz.game.english.learning.ui.adapters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.lifecycle.viewModelScope
import androidx.recyclerview.widget.RecyclerView
import com.ai.learning.quiz.game.english.learning.databinding.ItemGrammarTranslationBinding
import com.ai.learning.quiz.game.english.learning.generic_classes.DataTranslationState
import com.ai.learning.quiz.game.english.learning.ui.view_models.AiLearningTranslationViewModel
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.SELECTED_LANG_LOCALE
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.SELECTED_LANG_SUPPORTED_CODE
import com.ai.learning.quiz.game.english.learning.utils.TextToSpeechHelper
import kotlinx.coroutines.launch

class GrammarDataTranslationAdapter(private val itemList: ArrayList<String>, private val viewModel: AiLearningTranslationViewModel,
                                    var textToSpeechHelper: TextToSpeechHelper) : RecyclerView.Adapter<GrammarDataTranslationAdapter.ViewHolder>() {

    private val translatedList = MutableList(itemList.size) { "" }

    private val isSwapped = MutableList(itemList.size) { false }

    private var fromLangSupportedCode = "en-US"

    private var toLangSupportedCode = SELECTED_LANG_SUPPORTED_CODE

    inner class ViewHolder(private val binding: ItemGrammarTranslationBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: String, swapped: Boolean) {
            with(binding) {
                fromLangText.text = if (swapped) translatedList[adapterPosition] else item
                toLangText.text = if (swapped) item else translatedList[adapterPosition]

                viewModel.viewModelScope.launch {
                    viewModel.translateText(item, SELECTED_LANG_LOCALE, "en").collect { state ->
                        when (state) {
                            DataTranslationState.Loading -> {
                                // Show loading indicator if necessary
                            }

                            is DataTranslationState.Success -> {
                                translatedList[adapterPosition] = state.data
                                if (!swapped) {
                                    toLangText.text = state.data
                                }
                            }

                            is DataTranslationState.Error -> {
                                // Handle error
                            }

                            DataTranslationState.Empty -> {
                                // Handle empty state if necessary
                            }
                        }
                    }
                }

                fromLangSpeaker.setOnClickListener {
                    textToSpeechHelper.speak(fromLangText.text.toString())
                }

                toLangSpeaker.setOnClickListener {
                    textToSpeechHelper.speak(toLangText.text.toString())
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemGrammarTranslationBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(itemList[position], isSwapped[position])
    }

    override fun getItemCount(): Int = itemList.size

    @SuppressLint("NotifyDataSetChanged")
    fun swapAllTexts() {
        for (i in isSwapped.indices) {
            isSwapped[i] = !isSwapped[i]
        }
        val temp = fromLangSupportedCode
        fromLangSupportedCode = toLangSupportedCode
        toLangSupportedCode = temp
        notifyDataSetChanged()
    }
}

