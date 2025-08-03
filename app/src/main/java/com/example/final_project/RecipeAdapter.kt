package com.example.final_project

import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RecipeAdapter : RecyclerView.Adapter<RecipeAdapter.MyViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
        TODO("Not yet implemented")
    }

    override fun onBindViewHolder(
        holder: MyViewHolder,
        position: Int
    ) {
        TODO("Not yet implemented")
    }

    override fun getItemCount(): Int {
        TODO("Not yet implemented")
    }

    class MyViewHolder(recipeView: View): RecyclerView.ViewHolder(recipeView){
        val recipeName=recipeView.findViewById<TextView>(R.id.recipe_name)
        val recipeImage=recipeView.findViewById<ImageView>(R.id.recipe_image)
        val recipeCategory=recipeView.findViewById<TextView>(R.id.recipe_category)
        val recipeArea=recipeView.findViewById<TextView>(R.id.recipe_area)
    }
}