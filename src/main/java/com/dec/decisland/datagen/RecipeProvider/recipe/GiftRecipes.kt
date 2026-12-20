package com.dec.decisland.datagen.RecipeProvider.recipe

import com.dec.decisland.datagen.RecipeProvider.RecipeContext
import com.dec.decisland.datagen.RecipeProvider.RecipeDsl
import com.dec.decisland.datagen.RecipeProvider.ShapedRecipeConfig
import com.dec.decisland.item.category.Gift
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.tags.ItemTags
import net.minecraft.world.item.Items

/** Gift recipes imported from the Bedrock behavior pack. */
object GiftRecipes {
    private val RECIPE_GHOST_DIRT_WALL = ShapedRecipeConfig.Builder("bedrock/ghost_dirt_wall")
        .category(RecipeCategory.MISC)
        .result(Gift.GHOST_DIRT_WALL.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', ItemTags.LEAVES)
        .define('X', Items.DIRT)
        .unlockedBy(ItemTags.LEAVES)
        .build()

    private val RECIPE_GOLDEN_FENCE = ShapedRecipeConfig.Builder("bedrock/golden_fence")
        .category(RecipeCategory.MISC)
        .result(Gift.GOLDEN_FENCE.get())
        .count(6)
        .pattern(
            "XAX",
            "X#X",
            "XAX",
        )
        .define('#', Items.GOLD_NUGGET)
        .define('X', Items.NETHER_BRICK_FENCE)
        .define('A', Items.RED_DYE)
        .unlockedBy(Items.GOLD_NUGGET)
        .build()

    private val RECIPE_MAGIC_MASK_BAG = ShapedRecipeConfig.Builder("bedrock/magic_mask_bag")
        .category(RecipeCategory.MISC)
        .result(Gift.MAGIC_MASK_BAG.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', ItemTags.WOOL)
        .define('X', Items.ECHO_SHARD)
        .unlockedBy(ItemTags.WOOL)
        .build()

    private val RECIPE_PATTERNED_VASE_RED = ShapedRecipeConfig.Builder("bedrock/patterned_vase_red")
        .category(RecipeCategory.MISC)
        .result(Gift.PATTERNED_VASE_RED.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', Items.BRICK)
        .define('X', Items.RED_DYE)
        .unlockedBy(Items.BRICK)
        .build()

    fun build(context: RecipeContext) {
        RecipeDsl.save(context, RECIPE_GHOST_DIRT_WALL)
        RecipeDsl.save(context, RECIPE_GOLDEN_FENCE)
        RecipeDsl.save(context, RECIPE_MAGIC_MASK_BAG)
        RecipeDsl.save(context, RECIPE_PATTERNED_VASE_RED)
    }
}
