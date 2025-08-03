package com.example.final_project.api

import com.example.final_project.dp.RecipeResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("search.php")
    suspend fun searchMeals(@Query("s") query: String): RecipeResponse

    @GET("search.php")
    suspend fun getAllMeals(@Query("s") emptyQuery: String = ""): RecipeResponse

}