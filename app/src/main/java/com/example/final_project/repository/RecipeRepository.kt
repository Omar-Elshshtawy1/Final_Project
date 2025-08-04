package com.example.final_project.repository

import com.example.final_project.api.ApiService
import com.example.final_project.dp.FavoriteRecipeDao
import com.example.final_project.dp.FavoriteRecipes
import com.example.final_project.dp.Recipe
import kotlinx.coroutines.flow.Flow

class RecipeRepository (
    private val api: ApiService,
    private val dao: FavoriteRecipeDao
) {
    suspend fun searchMeals(query: String) = api.searchMeals(query)
    suspend fun saveRecipe(recipe: FavoriteRecipes) = dao.insertRecipe(recipe)
    suspend fun deleteRecipe(recipe: FavoriteRecipes)=dao.deleteRecipe(recipe)
    fun getAllSavedRecipes(): Flow<List<FavoriteRecipes>> {
        return dao.getAllFavorites()
    }
}