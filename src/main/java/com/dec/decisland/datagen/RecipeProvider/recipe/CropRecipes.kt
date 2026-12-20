package com.dec.decisland.datagen.RecipeProvider.recipe

import com.dec.decisland.datagen.RecipeProvider.RecipeContext
import com.dec.decisland.datagen.RecipeProvider.RecipeDsl
import com.dec.decisland.datagen.RecipeProvider.ShapedRecipeConfig
import com.dec.decisland.item.category.Crop
import com.dec.decisland.item.category.Food
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.tags.ItemTags
import net.minecraft.world.item.Items

/** Crop recipes imported from the Bedrock behavior pack. */
object CropRecipes {
    private val RECIPE_FRITILLARY_SEEDS = ShapedRecipeConfig.Builder("bedrock/fritillary_seeds")
        .category(RecipeCategory.MISC)
        .result(Crop.FRITILLARY_SEEDS.get())
        .count(2)
        .pattern(
            "#",
        )
        .define('#', Food.FRITILLARY.get())
        .unlockedBy(Food.FRITILLARY.get())
        .build()

    fun build(context: RecipeContext) {
        RecipeDsl.save(context, RECIPE_FRITILLARY_SEEDS)
    }
}
