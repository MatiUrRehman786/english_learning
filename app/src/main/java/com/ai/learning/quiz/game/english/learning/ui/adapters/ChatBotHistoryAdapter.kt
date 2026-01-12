package com.ai.learning.quiz.game.english.learning.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ai.learning.quiz.game.english.learning.databinding.ItemChatBotHistoryBinding
import com.ai.learning.quiz.game.english.learning.domain.entities.ChatBotHistory

class ChatBotHistoryAdapter(private val chatBotHistoryList: List<ChatBotHistory>) : RecyclerView.Adapter<ChatBotHistoryAdapter.ChatBotHistoryViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatBotHistoryViewHolder {
        val binding = ItemChatBotHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ChatBotHistoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChatBotHistoryViewHolder, position: Int) {
        val chatBotHistory = chatBotHistoryList[position]
        holder.bind(chatBotHistory)
    }

    override fun getItemCount(): Int = chatBotHistoryList.size

    inner class ChatBotHistoryViewHolder(private val binding: ItemChatBotHistoryBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(chatBotHistory: ChatBotHistory) {
            binding.inputText.text = chatBotHistory.input
            binding.outputText.text = chatBotHistory.output

            binding.root.setOnClickListener {

            }
        }
    }
}