package com.dec.decisland.datagen.RecipeProvider.recipe

import com.dec.decisland.datagen.RecipeProvider.RecipeContext
import com.dec.decisland.datagen.RecipeProvider.RecipeDsl
import com.dec.decisland.datagen.RecipeProvider.ShapedRecipeConfig
import com.dec.decisland.datagen.RecipeProvider.ShapelessRecipeConfig
import com.dec.decisland.item.ModItems
import com.dec.decisland.item.category.Material
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.tags.ItemTags
import net.minecraft.world.item.Items

/** Misc recipes imported from the Bedrock behavior pack. */
object MiscRecipes {
    private val RECIPE_BLUE_GEM = ShapedRecipeConfig.Builder("bedrock/blue_gem")
        .category(RecipeCategory.MISC)
        .result(ModItems.BLUE_GEM.get())
        .pattern(
            "XX",
            "XX",
        )
        .define('X', Material.BLUE_GEM_DEBRIS.get())
        .unlockedBy(Material.BLUE_GEM_DEBRIS.get())
        .build()

    private val RECIPE_CRYSTAL_NUCLEUS = ShapedRecipeConfig.Builder("bedrock/crystal_nucleus")
        .category(RecipeCategory.MISC)
        .result(ModItems.CRYSTAL_NUCLEUS.get())
        .count(16)
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', Material.MAGIC_POWDER.get())
        .define('X', Items.LAPIS_LAZULI)
        .unlockedBy(Material.MAGIC_POWDER.get())
        .build()

    private val RECIPE_DIAMOND_CRYSTAL_NUCLEUS = ShapedRecipeConfig.Builder("bedrock/diamond_crystal_nucleus")
        .category(RecipeCategory.MISC)
        .result(ModItems.DIAMOND_CRYSTAL_NUCLEUS.get())
        .count(6)
        .pattern(
            "#A#",
            "AXA",
            "#A#",
        )
        .define('#', Material.MAGIC_POWDER.get())
        .define('X', Material.DIAMOND_NUGGET.get())
        .define('A', ModItems.CRYSTAL_NUCLEUS.get())
        .unlockedBy(Material.MAGIC_POWDER.get())
        .build()

    private val RECIPE_ENDER_CRYSTAL_NUCLEUS = ShapedRecipeConfig.Builder("bedrock/ender_crystal_nucleus")
        .category(RecipeCategory.MISC)
        .result(ModItems.ENDER_CRYSTAL_NUCLEUS.get())
        .count(6)
        .pattern(
            "#A#",
            "AXA",
            "#A#",
        )
        .define('#', Material.ENDER_POWDER.get())
        .define('X', Material.ENDER_CORE.get())
        .define('A', ModItems.DIAMOND_CRYSTAL_NUCLEUS.get())
        .unlockedBy(Material.ENDER_POWDER.get())
        .build()

    private val RECIPE_ENDER_EGG = ShapedRecipeConfig.Builder("bedrock/ender_egg")
        .category(RecipeCategory.MISC)
        .result(ModItems.ENDER_EGG.get())
        .pattern(
            "XAX",
            "A#A",
            "XAX",
        )
        .define('X', Material.ENDER_SUBSTANCE.get())
        .define('#', ModItems.SPURT_EGG.get())
        .define('A', Material.ENDER_BREATH.get())
        .unlockedBy(Material.ENDER_SUBSTANCE.get())
        .build()

    private val RECIPE_EXPERIENCE_BOOK_EMPTY = ShapedRecipeConfig.Builder("bedrock/experience_book_empty")
        .category(RecipeCategory.MISC)
        .result(ModItems.EXPERIENCE_BOOK_EMPTY.get())
        .pattern(
            "XXX",
            "XAX",
            "XXX",
        )
        .define('X', Items.GLASS_PANE)
        .define('A', Items.BOOK)
        .unlockedBy(Items.GLASS_PANE)
        .build()

    private val RECIPE_EXPERIENCE_BOOK_PRO_EMPTY = ShapedRecipeConfig.Builder("bedrock/experience_book_pro_empty")
        .category(RecipeCategory.MISC)
        .result(ModItems.EXPERIENCE_BOOK_PRO_EMPTY.get())
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', Items.GLASS_PANE)
        .define('A', ModItems.EXPERIENCE_BOOK_EMPTY.get())
        .unlockedBy(Items.GLASS_PANE)
        .build()

    private val RECIPE_FINAL_CRYSTAL_NUCLEUS = ShapedRecipeConfig.Builder("bedrock/final_crystal_nucleus")
        .category(RecipeCategory.MISC)
        .result(ModItems.FINAL_CRYSTAL_NUCLEUS.get())
        .pattern(
            "#A#",
            "AXA",
            "#A#",
        )
        .define('X', ModItems.INFINITE_CRYSTAL_NUCLEUS_3.get())
        .define('#', Material.ENDER_BREATH.get())
        .define('A', Material.ENDER_CORE.get())
        .unlockedBy(ModItems.INFINITE_CRYSTAL_NUCLEUS_3.get())
        .build()

    private val RECIPE_HEART_EGG = ShapedRecipeConfig.Builder("bedrock/heart_egg")
        .category(RecipeCategory.MISC)
        .result(ModItems.HEART_EGG.get())
        .pattern(
            "XXX",
            "X#X",
            "XXX",
        )
        .define('#', Material.HEALTH_STONE.get())
        .define('X', Items.EGG)
        .unlockedBy(Material.HEALTH_STONE.get())
        .build()

    private val RECIPE_INFINITE_CRYSTAL_NUCLEUS_1 = ShapedRecipeConfig.Builder("bedrock/infinite_crystal_nucleus_1")
        .category(RecipeCategory.MISC)
        .result(ModItems.INFINITE_CRYSTAL_NUCLEUS_1.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', ModItems.CRYSTAL_NUCLEUS.get())
        .define('X', Items.DIAMOND)
        .unlockedBy(ModItems.CRYSTAL_NUCLEUS.get())
        .build()

    private val RECIPE_INFINITE_CRYSTAL_NUCLEUS_2 = ShapedRecipeConfig.Builder("bedrock/infinite_crystal_nucleus_2")
        .category(RecipeCategory.MISC)
        .result(ModItems.INFINITE_CRYSTAL_NUCLEUS_2.get())
        .pattern(
            "#A#",
            "AXA",
            "#A#",
        )
        .define('X', ModItems.INFINITE_CRYSTAL_NUCLEUS_1.get())
        .define('#', Items.DIAMOND)
        .define('A', Items.NETHERITE_SCRAP)
        .unlockedBy(ModItems.INFINITE_CRYSTAL_NUCLEUS_1.get())
        .build()

    private val RECIPE_INFINITE_CRYSTAL_NUCLEUS_3 = ShapedRecipeConfig.Builder("bedrock/infinite_crystal_nucleus_3")
        .category(RecipeCategory.MISC)
        .result(ModItems.INFINITE_CRYSTAL_NUCLEUS_3.get())
        .pattern(
            "#A#",
            "AXA",
            "#A#",
        )
        .define('X', ModItems.INFINITE_CRYSTAL_NUCLEUS_2.get())
        .define('#', Material.GHOST_ESSENCE.get())
        .define('A', Material.GHOST_INGOT.get())
        .unlockedBy(ModItems.INFINITE_CRYSTAL_NUCLEUS_2.get())
        .build()

    private val RECIPE_RED_GEM = ShapedRecipeConfig.Builder("bedrock/red_gem")
        .category(RecipeCategory.MISC)
        .result(ModItems.RED_GEM.get())
        .pattern(
            "XX",
            "XX",
        )
        .define('X', Material.RED_GEM_DEBRIS.get())
        .unlockedBy(Material.RED_GEM_DEBRIS.get())
        .build()

    private val RECIPE_SPURT_EGG = ShapelessRecipeConfig.Builder("bedrock/spurt_egg")
        .category(RecipeCategory.MISC)
        .result(ModItems.SPURT_EGG.get())
        .require(Material.LAVA_NUGGET.get())
        .require(ModItems.HEART_EGG.get())
        .unlockedBy(Material.LAVA_NUGGET.get())
        .build()

    fun build(context: RecipeContext) {
        RecipeDsl.save(context, RECIPE_BLUE_GEM)
        RecipeDsl.save(context, RECIPE_CRYSTAL_NUCLEUS)
        RecipeDsl.save(context, RECIPE_DIAMOND_CRYSTAL_NUCLEUS)
        RecipeDsl.save(context, RECIPE_ENDER_CRYSTAL_NUCLEUS)
        RecipeDsl.save(context, RECIPE_ENDER_EGG)
        RecipeDsl.save(context, RECIPE_EXPERIENCE_BOOK_EMPTY)
        RecipeDsl.save(context, RECIPE_EXPERIENCE_BOOK_PRO_EMPTY)
        RecipeDsl.save(context, RECIPE_FINAL_CRYSTAL_NUCLEUS)
        RecipeDsl.save(context, RECIPE_HEART_EGG)
        RecipeDsl.save(context, RECIPE_INFINITE_CRYSTAL_NUCLEUS_1)
        RecipeDsl.save(context, RECIPE_INFINITE_CRYSTAL_NUCLEUS_2)
        RecipeDsl.save(context, RECIPE_INFINITE_CRYSTAL_NUCLEUS_3)
        RecipeDsl.save(context, RECIPE_RED_GEM)
        RecipeDsl.save(context, RECIPE_SPURT_EGG)
    }
}
