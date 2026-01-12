package com.ai.learning.quiz.game.english.learning.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ai.learning.quiz.game.english.learning.databinding.ItemCategoriesBinding
import com.ai.learning.quiz.game.english.learning.model_classes.CategoriesModel

class CategoriesAdapter(private val categories: List<CategoriesModel>, private val onItemClick: (CategoriesModel) -> Unit
) : RecyclerView.Adapter<CategoriesAdapter.CategoriesViewHolder>() {


    inner class CategoriesViewHolder(private val binding: ItemCategoriesBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(category: CategoriesModel) {

            category.categoryImage?.let { binding.fromImg.setImageResource(it) }

            binding.fromText.text = category.categoryTitle

            binding.root.setOnClickListener {
                onItemClick(category)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoriesViewHolder {
        val binding = ItemCategoriesBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoriesViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoriesViewHolder, position: Int) {
        holder.bind(categories[position])
    }

    override fun getItemCount(): Int = categories.size
}
