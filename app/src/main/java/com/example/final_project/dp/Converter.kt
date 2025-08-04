package com.example.final_project.dp

fun FavoriteRecipes.toRecipe(): Recipe {
    return Recipe(
        id = this.id,
        name = this.name,
        imageUrl = this.image,
        category = this.category,
        area = this.area,
        instructions = this.instructions,
        tags = this.tags,
        youtubeLink = this.video,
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
