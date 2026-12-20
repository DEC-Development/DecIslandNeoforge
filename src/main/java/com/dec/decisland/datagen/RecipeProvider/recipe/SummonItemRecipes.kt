package com.dec.decisland.datagen.RecipeProvider.recipe

import com.dec.decisland.block.ModBlocks
import com.dec.decisland.datagen.RecipeProvider.RecipeContext
import com.dec.decisland.datagen.RecipeProvider.RecipeDsl
import com.dec.decisland.datagen.RecipeProvider.ShapedRecipeConfig
import com.dec.decisland.datagen.RecipeProvider.ShapelessRecipeConfig
import com.dec.decisland.item.category.Food
import com.dec.decisland.item.category.Material
import com.dec.decisland.item.category.SummonItem
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.tags.ItemTags
import net.minecraft.world.item.Items

object SummonItemRecipes {
    private val FROZEN_POWER: ShapelessRecipeConfig =
        ShapelessRecipeConfig.Builder("frozen_power")
            .category(RecipeCategory.MISC)
            .result(SummonItem.FROZEN_POWER.get())
            .require(Material.FROZEN_POWER_DEBRIS.get(), 7)
            .unlockedBy(Material.FROZEN_POWER_DEBRIS.get())
            .build()

    private val RECIPE_BAT_BAIT = ShapedRecipeConfig.Builder("bedrock/bat_bait")
        .category(RecipeCategory.MISC)
        .result(SummonItem.BAT_BAIT.get())
        .count(10)
        .pattern(
            " A ",
            "X#X",
            " A ",
        )
        .define('A', Items.LEATHER)
        .define('#', ModBlocks.ROTTEN_FLESH_BLOCK.get().asItem())
        .define('X', Material.COMPLETE_BAT_WING.get())
        .unlockedBy(Items.LEATHER)
        .build()

    private val RECIPE_BOOK_OF_DEEP = ShapedRecipeConfig.Builder("bedrock/book_of_deep")
        .category(RecipeCategory.MISC)
        .result(SummonItem.BOOK_OF_DEEP.get())
        .count(10)
        .pattern(
            " B ",
            "AXA",
        )
        .define('B', Items.NETHERITE_SCRAP)
        .define('X', Items.BOOK)
        .define('A', Items.CRIMSON_FUNGUS)
        .unlockedBy(Items.NETHERITE_SCRAP)
        .build()

    private val RECIPE_CHALLENGE_OF_ASH = ShapedRecipeConfig.Builder("bedrock/challenge_of_ash")
        .category(RecipeCategory.MISC)
        .result(SummonItem.CHALLENGE_OF_ASH.get())
        .count(10)
        .pattern(
            "AXA",
            "XBX",
            "AXA",
        )
        .define('B', Items.NETHERITE_SCRAP)
        .define('X', ModBlocks.ASH.get().asItem())
        .define('A', Items.GOLD_INGOT)
        .unlockedBy(Items.NETHERITE_SCRAP)
        .build()

    private val RECIPE_DARK_PEARL = ShapedRecipeConfig.Builder("bedrock/dark_pearl")
        .category(RecipeCategory.MISC)
        .result(SummonItem.DARK_PEARL.get())
        .count(10)
        .pattern(
            "#A#",
            "AXA",
            "#A#",
        )
        .define('#', Food.POLLUTION_ALGAE.get())
        .define('X', Items.ENDER_PEARL)
        .define('A', Material.BLUE_GEM_DEBRIS.get())
        .unlockedBy(Food.POLLUTION_ALGAE.get())
        .build()

    private val RECIPE_DARK_STONE = ShapedRecipeConfig.Builder("bedrock/dark_stone")
        .category(RecipeCategory.MISC)
        .result(SummonItem.DARK_STONE.get())
        .count(10)
        .pattern(
            "XXX",
            "XAX",
            "XXX",
        )
        .define('X', Food.POLLUTION_ALGAE.get())
        .define('A', Material.STREAM_STONE.get())
        .unlockedBy(Food.POLLUTION_ALGAE.get())
        .build()

    private val RECIPE_ENTITY_SOUL = ShapedRecipeConfig.Builder("bedrock/entity_soul")
        .category(RecipeCategory.MISC)
        .result(SummonItem.ENTITY_SOUL.get())
        .count(10)
        .pattern(
            " X ",
            "X#X",
            " X ",
        )
        .define('X', Material.SOUL.get())
        .define('#', Material.ICE_HEART.get())
        .unlockedBy(Material.SOUL.get())
        .build()

    private val RECIPE_MYSTERIOUS_KEY = ShapedRecipeConfig.Builder("bedrock/mysterious_key")
        .category(RecipeCategory.MISC)
        .result(SummonItem.MYSTERIOUS_KEY.get())
        .pattern(
            " #",
            "#A",
        )
        .define('#', Material.MYSTERIOUS_KEY_DEBRIS.get())
        .define('A', Material.IRON_KEY.get())
        .unlockedBy(Material.MYSTERIOUS_KEY_DEBRIS.get())
        .build()

    private val RECIPE_NATURE_ESSENCE = ShapedRecipeConfig.Builder("bedrock/nature_essence")
        .category(RecipeCategory.MISC)
        .result(SummonItem.NATURE_ESSENCE.get())
        .count(5)
        .pattern(
            "  #",
            " # ",
            "X  ",
        )
        .define('#', ItemTags.LEAVES)
        .define('X', Items.IRON_INGOT)
        .unlockedBy(ItemTags.LEAVES)
        .build()

    fun build(context: RecipeContext) {
        RecipeDsl.save(context, FROZEN_POWER)
        RecipeDsl.save(context, RECIPE_BAT_BAIT)
        RecipeDsl.save(context, RECIPE_BOOK_OF_DEEP)
        RecipeDsl.save(context, RECIPE_CHALLENGE_OF_ASH)
        RecipeDsl.save(context, RECIPE_DARK_PEARL)
        RecipeDsl.save(context, RECIPE_DARK_STONE)
        RecipeDsl.save(context, RECIPE_ENTITY_SOUL)
        RecipeDsl.save(context, RECIPE_MYSTERIOUS_KEY)
        RecipeDsl.save(context, RECIPE_NATURE_ESSENCE)
    }
}
