package com.example.final_project.dp

import com.google.gson.annotations.SerializedName
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Recipe(

    @SerializedName("idMeal")
    val id: String,

    @SerializedName("strMeal")
    val name: String,

    @SerializedName("strCategory")
    val category: String?,

    @SerializedName("strArea")
    val area: String?,

    @SerializedName("strInstructions")
    val instructions: String?,

    @SerializedName("strMealThumb")
    val imageUrl: String?,

    @SerializedName("strTags")
    val tags: String?,

    @SerializedName("strYoutube")
    val youtubeLink: String?,

    @SerializedName("strIngredient1") val ingredient1: String?,
    @SerializedName("strIngredient2") val ingredient2: String?,
    @SerializedName("strIngredient3") val ingredient3: String?,
    @SerializedName("strIngredient4") val ingredient4: String?,

    @SerializedName("strMeasure1") val measure1: String?,
    @SerializedName("strMeasure2") val measure2: String?,
    @SerializedName("strMeasure3") val measure3: String?,
    @SerializedName("strMeasure4") val measure4: String?,
) : Parcelable {
    fun getIngredientsList(): List<String> {
        val ingredients = listOf(
            ingredient1 to measure1,
            ingredient2 to measure2,
            ingredient3 to measure3,
            ingredient4 to measure4,
        )

        return ingredients.filter { !it.first.isNullOrBlank() }
            .map { "${it.first} - ${it.second ?: ""}" }
    }


}


data class RecipeResponse(
    @SerializedName("meals")
    val meals: List<Recipe>?
)
