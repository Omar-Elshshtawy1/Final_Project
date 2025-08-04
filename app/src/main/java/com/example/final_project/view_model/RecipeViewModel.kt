package com.example.final_project.view_model

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import androidx.lifecycle.viewModelScope
import com.example.final_project.dp.FavoriteRecipes
import com.example.final_project.dp.Recipe
import com.example.final_project.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class RecipeViewModel(private val repository: RecipeRepository) : ViewModel() {

    val searchResults = MutableLiveData<List<Recipe>>()

    fun searchMeals(query: String) {
        viewModelScope.launch {
            val response = repository.searchMeals(query)
            searchResults.value = response.meals ?: emptyList()
        }
    }

    fun saveFavoriteRecipe(recipe: FavoriteRecipes) {
        viewModelScope.launch {
            repository.saveRecipe(recipe)
        }
    }

    fun deleteFavorite(recipe: FavoriteRecipes) {
        viewModelScope.launch {
            repository.deleteRecipe(recipe)
        }
    }


    fun getSavedRecipes(): Flow<List<FavoriteRecipes>> {
        return repository.getAllSavedRecipes()
    }
}