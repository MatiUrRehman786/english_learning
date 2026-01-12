package com.ai.learning.quiz.game.english.learning.ui.adapters
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.databinding.ItemGrammarQuizBinding
import com.ai.learning.quiz.game.english.learning.ui.activities.quiz.QuizActivity

class GrammarQuizOptionAdapter(private var options: List<String>, private var correctAnswer: String,
    private val onOptionSelected: (String) -> Unit) : RecyclerView.Adapter<GrammarQuizOptionAdapter.OptionViewHolder>() {

    private var selectedPosition = RecyclerView.NO_POSITION
    private var isAnswered = false

    inner class OptionViewHolder(val binding: ItemGrammarQuizBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(option: String, position: Int) {

            binding.itemText.text = option
            if (isAnswered) {

                val color = when {
                    option == correctAnswer -> R.color.green
                    position == selectedPosition -> R.color.red
                    else -> R.color.white // Default
                }
                binding.cardView.setCardBackgroundColor(
                    ContextCompat.getColor(binding.root.context, color)
                )
            } else {
                binding.cardView.setCardBackgroundColor(
                    ContextCompat.getColor(binding.root.context, R.color.white)
                )
            }

            binding.root.setOnClickListener {
                if (!isAnswered) {
                    selectedPosition = position
                    isAnswered = true
                    onOptionSelected(option)
                    notifyDataSetChanged()
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OptionViewHolder {
        val binding = ItemGrammarQuizBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return OptionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OptionViewHolder, position: Int) {
        holder.bind(options[position], position)
    }

    override fun getItemCount() = options.size

    fun updateOptions(newOptions: List<String>, newCorrectAnswer: String) {
        options = newOptions
        correctAnswer = newCorrectAnswer
        selectedPosition = RecyclerView.NO_POSITION
        isAnswered = false
        notifyDataSetChanged()
    }
}

