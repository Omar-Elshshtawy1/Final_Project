package com.example.final_project.dp

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "favorite_recipes")
data class FavoriteRecipes(
    @PrimaryKey val id:String,
    val name: String,
    val category: String?,
    val area: String?,
    val instructions: String?,
    val image: String?,
    val tags: String?,
    val video: String?,
    val ingredient1: String?,
    val ingredient2: String?,
    val ingredient3: String?,
    val ingredient4: String?,
    val measure1: String?,
    val measure2: String?,
    val measure3: String?,
    val measure4: String?,
)

fun Recipe.toFavorite(): FavoriteRecipes {
    return FavoriteRecipes(

        id = this.id ?: "",
        name = this.name ?: "No Title",
        image = this.imageUrl ?: "",
        category = this.category,
        area = this.area,
        instructions = this.instructions,
        tags = this.tags,
        video = this.youtubeLink,
        ingredient1 = this.ingredient1,
        ingredient2 = this.ingredient2,
        ingredient3 = this.ingredient3,
        ingredient4 = this.ingredient4,
        measure1 = this.measure1,
        measure2 = this.measure2,
        measure3 = this.measure3,
        measure4 = this.measure4
    )
}