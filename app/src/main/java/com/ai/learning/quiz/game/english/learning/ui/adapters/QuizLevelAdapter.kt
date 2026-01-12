package com.ai.learning.quiz.game.english.learning.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.databinding.ItemQuizLevelBinding
import com.ai.learning.quiz.game.english.learning.model_classes.QuizLevel

class QuizLevelAdapter(private val levels: ArrayList<QuizLevel>, private val onItemClick: (QuizLevel) -> Unit)
    : RecyclerView.Adapter<QuizLevelAdapter.QuizLevelViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuizLevelViewHolder {
        val binding = ItemQuizLevelBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return QuizLevelViewHolder(binding)
    }

    override fun onBindViewHolder(holder: QuizLevelViewHolder, position: Int) {
        val quizLevel = levels[position]
        holder.bind(quizLevel)
    }

    override fun getItemCount(): Int = levels.size

    inner class QuizLevelViewHolder(private val binding: ItemQuizLevelBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(quizLevel: QuizLevel) {

            binding.levelText.text = quizLevel.level
            binding.lockImmage.setImageResource(
                if (quizLevel.isLocked) R.drawable.lock else R.drawable.tick_bg
            )
            binding.root.setOnClickListener {
                if (!quizLevel.isLocked) {
                    onItemClick(quizLevel)
                }
            }
        }

    }

}