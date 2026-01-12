package com.ai.learning.quiz.game.english.learning.ui.adapters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.databinding.ItemSelectLangBinding
import com.ai.learning.quiz.game.english.learning.model_classes.LanguageModel
import com.ai.learning.quiz.game.english.learning.utils.AppDataStore
import com.bumptech.glide.Glide
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Locale

@SuppressLint("NotifyDataSetChanged")
class SelectSourceLanguageAdapter(private val languageList: ArrayList<LanguageModel>, private val appDataStore: AppDataStore,
    private val languageType : String, private val onItemClick: (LanguageModel) -> Unit)
    : RecyclerView.Adapter<SelectSourceLanguageAdapter.LanguageViewHolder>() {

    private var filteredDataList = languageList
    private var selectedLanguageCode: String? = null

    init {
        CoroutineScope(Dispatchers.IO).launch {
            if (languageType == "source"){
                appDataStore.getFromLanguageModelFromDataStore.collect { languageModel ->
                    withContext(Dispatchers.Main) {
                        selectedLanguageCode = languageModel.languageCode
                        notifyDataSetChanged()
                    }
                }
            }else {
                appDataStore.getToLanguageModelFromDataStore.collect { languageModel ->
                    withContext(Dispatchers.Main) {
                        selectedLanguageCode = languageModel.languageCode
                        notifyDataSetChanged()
                    }
                }
            }
        }

    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LanguageViewHolder {
        val binding = ItemSelectLangBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return LanguageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LanguageViewHolder, position: Int) {
        val languageModel = filteredDataList[position]
        holder.bind(languageModel)
    }

    override fun getItemCount(): Int {
        return filteredDataList.size
    }


    inner class LanguageViewHolder(private val binding: ItemSelectLangBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(languageModel: LanguageModel) {

            binding.fromText.text = languageModel.languageName
            Glide.with(binding.root.context)
                .load("https://flagsapi.com/${languageModel.countryCode}/flat/64.png")
                .into(binding.fromImg)

            if (languageModel.languageCode == selectedLanguageCode) {
                binding.checkBtn.setImageResource(R.drawable.dot_selected)
            } else {
                binding.checkBtn.setImageResource(R.drawable.dot_unselected)
            }

            binding.root.setOnClickListener {
                onItemClick(languageModel)
                selectedLanguageCode = languageModel.languageCode
                notifyDataSetChanged()
            }
        }
    }

    fun filter(query: String) {
        val searchQuery = query.lowercase(Locale.getDefault())
        filteredDataList = if (searchQuery.isEmpty()) {
            ArrayList(languageList)
        } else {
            val resultList = ArrayList<LanguageModel>()
            for (language in languageList) {
                if (language.languageName.lowercase(Locale.getDefault()).contains(searchQuery)) {
                    resultList.add(language)
                }
            }
            resultList
        }
        notifyDataSetChanged()
    }

}
