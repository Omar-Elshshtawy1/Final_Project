package com.example.final_project.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.final_project.R
import com.example.final_project.databinding.ItemRecipeCardBinding
import com.example.final_project.dp.Recipe

class RecipeAdapter ( private val onItemClick: (Recipe) -> Unit,
                      private val onLoveClick: (Recipe) -> Unit,
): ListAdapter<Recipe, RecipeAdapter.RecipeViewHolder>(DIFF_CALLBACK) {

    inner class RecipeViewHolder(
        private val binding: ItemRecipeCardBinding,
        ) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(recipe: Recipe) {
            binding.recipeName.text = recipe.name
            binding.recipeCategory.text = recipe.category ?: "No Category"
            binding.recipeArea.text = recipe.area ?: "No Area"

            binding.loveButton.setOnClickListener {
                onLoveClick(recipe)
                binding.loveButton.setImageResource(R.drawable.ic_heart_filled)
            }

            Glide.with(binding.root.context)
                .load(recipe.imageUrl)
                .into(binding.recipeImage)


            binding.root.setOnClickListener {
                onItemClick(recipe)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecipeViewHolder {
        val binding = ItemRecipeCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RecipeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecipeViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Recipe>() {
            override fun areItemsTheSame(oldItem: Recipe, newItem: Recipe): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: Recipe, newItem: Recipe): Boolean {
                return oldItem == newItem
            }
        }
    }
}