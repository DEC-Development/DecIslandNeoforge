package com.dec.decisland.datagen.RecipeProvider.recipe

import com.dec.decisland.block.ModBlocks
import com.dec.decisland.datagen.RecipeProvider.RecipeContext
import com.dec.decisland.datagen.RecipeProvider.RecipeDsl
import com.dec.decisland.datagen.RecipeProvider.ShapedRecipeConfig
import com.dec.decisland.item.ModItems
import com.dec.decisland.item.category.Crop
import com.dec.decisland.item.category.Food
import com.dec.decisland.item.category.Material
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.tags.ItemTags
import net.minecraft.world.item.Items

object FoodRecipes {
    private val A_BOWL_OF_RICE: ShapedRecipeConfig = ShapedRecipeConfig.Builder("a_bowl_of_rice")
        .category(RecipeCategory.FOOD)
        .result(ModItems.A_BOWL_OF_RICE.get())
        .pattern(
            "###",
            " X ",
        )
        .define('#', ModItems.RICE.get())
        .define('X', Items.BOWL)
        .unlockedBy(ModItems.RICE.get())
        .build()

    private val RICE_WINE: ShapedRecipeConfig = ShapedRecipeConfig.Builder("rice_wine")
        .category(RecipeCategory.FOOD)
        .result(Food.RICE_WINE.get())
        .pattern(
            "X ",
            "# ",
        )
        .define('X', ModItems.RICE.get())
        .define('#', Material.WINE_GLASS.get())
        .unlockedBy(ModItems.RICE.get())
        .build()

    private val RICE: ShapedRecipeConfig = ShapedRecipeConfig.Builder("rice")
        .category(RecipeCategory.FOOD)
        .result(ModItems.RICE.get())
        .pattern("#")
        .define('#', Crop.RICE_SEEDS.get())
        .unlockedBy(Crop.RICE_SEEDS.get())
        .build()

    private val RECIPE_A_PIECE_OF_SALMON = ShapedRecipeConfig.Builder("bedrock/a_piece_of_salmon")
        .category(RecipeCategory.FOOD)
        .result(ModItems.A_PIECE_OF_SALMON.get())
        .count(3)
        .pattern(
            "#",
        )
        .define('#', Items.SALMON)
        .unlockedBy(Items.SALMON)
        .build()

    private val RECIPE_APPLE_PIE = ShapedRecipeConfig.Builder("bedrock/apple_pie")
        .category(RecipeCategory.FOOD)
        .result(ModItems.APPLE_PIE.get())
        .pattern(
            "# ",
            "X ",
        )
        .define('#', Items.APPLE)
        .define('X', Items.PUMPKIN_PIE)
        .unlockedBy(Items.APPLE)
        .build()

    private val RECIPE_BRAIN_RICE = ShapedRecipeConfig.Builder("bedrock/brain_rice")
        .category(RecipeCategory.FOOD)
        .result(Food.BRAIN_RICE.get())
        .pattern(
            "AXA",
            "#  ",
        )
        .define('#', ModItems.A_BOWL_OF_RICE.get())
        .define('X', Food.COOKED_BRAIN.get())
        .define('A', Food.TOFU.get())
        .unlockedBy(ModItems.A_BOWL_OF_RICE.get())
        .build()

    private val RECIPE_CANDY = ShapedRecipeConfig.Builder("bedrock/candy")
        .category(RecipeCategory.FOOD)
        .result(ModItems.CANDY.get())
        .count(9)
        .pattern(
            "XXX",
            "XAX",
            "XXX",
        )
        .define('X', Items.SUGAR)
        .define('A', Items.PAPER)
        .unlockedBy(Items.SUGAR)
        .build()

    private val RECIPE_CANDY_BY_BLOCK = ShapedRecipeConfig.Builder("bedrock/candy_by_block")
        .category(RecipeCategory.FOOD)
        .result(ModItems.CANDY.get())
        .count(9)
        .pattern(
            "#",
        )
        .define('#', ModBlocks.CANDY_BLOCK.get().asItem())
        .unlockedBy(ModBlocks.CANDY_BLOCK.get().asItem())
        .build()

    private val RECIPE_CHOCOLATE_COOKIE = ShapedRecipeConfig.Builder("bedrock/chocolate_cookie")
        .category(RecipeCategory.FOOD)
        .result(ModItems.CHOCOLATE_COOKIE.get())
        .pattern(
            "#",
            "X",
        )
        .define('#', Items.COCOA_BEANS)
        .define('X', Items.COOKIE)
        .unlockedBy(Items.COCOA_BEANS)
        .build()

    private val RECIPE_CHOCOLATES = ShapedRecipeConfig.Builder("bedrock/chocolates")
        .category(RecipeCategory.FOOD)
        .result(ModItems.CHOCOLATES.get())
        .count(4)
        .pattern(
            "###",
            "#A#",
            " X ",
        )
        .define('#', Items.COCOA_BEANS)
        .define('X', Items.PAPER)
        .define('A', Items.SUGAR)
        .unlockedBy(Items.COCOA_BEANS)
        .build()

    private val RECIPE_DIAMOND_APPLE = ShapedRecipeConfig.Builder("bedrock/diamond_apple")
        .category(RecipeCategory.FOOD)
        .result(Food.DIAMOND_APPLE.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', Items.DIAMOND)
        .define('X', Items.APPLE)
        .unlockedBy(Items.DIAMOND)
        .build()

    private val RECIPE_DIAMOND_APPLE_ENCHANTED = ShapedRecipeConfig.Builder("bedrock/diamond_apple_enchanted")
        .category(RecipeCategory.FOOD)
        .result(Food.DIAMOND_APPLE_ENCHANTED.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', Items.DIAMOND_BLOCK)
        .define('X', Items.APPLE)
        .unlockedBy(Items.DIAMOND_BLOCK)
        .build()

    private val RECIPE_EMERALD_APPLE = ShapedRecipeConfig.Builder("bedrock/emerald_apple")
        .category(RecipeCategory.FOOD)
        .result(Food.EMERALD_APPLE.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', Items.EMERALD)
        .define('X', Items.APPLE)
        .unlockedBy(Items.EMERALD)
        .build()

    private val RECIPE_EMERALD_APPLE_ENCHANTED = ShapedRecipeConfig.Builder("bedrock/emerald_apple_enchanted")
        .category(RecipeCategory.FOOD)
        .result(Food.EMERALD_APPLE_ENCHANTED.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', Items.EMERALD_BLOCK)
        .define('X', Items.APPLE)
        .unlockedBy(Items.EMERALD_BLOCK)
        .build()

    private val RECIPE_IRON_APPLE = ShapedRecipeConfig.Builder("bedrock/iron_apple")
        .category(RecipeCategory.FOOD)
        .result(Food.IRON_APPLE.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', Items.IRON_INGOT)
        .define('X', Items.APPLE)
        .unlockedBy(Items.IRON_INGOT)
        .build()

    private val RECIPE_IRON_APPLE_ENCHANTED = ShapedRecipeConfig.Builder("bedrock/iron_apple_enchanted")
        .category(RecipeCategory.FOOD)
        .result(Food.IRON_APPLE_ENCHANTED.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', Items.IRON_BLOCK)
        .define('X', Items.APPLE)
        .unlockedBy(Items.IRON_BLOCK)
        .build()

    private val RECIPE_MELON_PIECE = ShapedRecipeConfig.Builder("bedrock/melon_piece")
        .category(RecipeCategory.FOOD)
        .result(Food.MELON_PIECE.get())
        .count(6)
        .pattern(
            "###",
        )
        .define('#', Items.MELON)
        .unlockedBy(Items.MELON)
        .build()

    private val RECIPE_POTATO_RICE = ShapedRecipeConfig.Builder("bedrock/potato_rice")
        .category(RecipeCategory.FOOD)
        .result(Food.POTATO_RICE.get())
        .pattern(
            "X ",
            "# ",
        )
        .define('#', ModItems.A_BOWL_OF_RICE.get())
        .define('X', Items.BAKED_POTATO)
        .unlockedBy(ModItems.A_BOWL_OF_RICE.get())
        .build()

    private val RECIPE_REDSTONE_APPLE = ShapedRecipeConfig.Builder("bedrock/redstone_apple")
        .category(RecipeCategory.FOOD)
        .result(Food.REDSTONE_APPLE.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', Items.REDSTONE)
        .define('X', Items.APPLE)
        .unlockedBy(Items.REDSTONE)
        .build()

    private val RECIPE_REDSTONE_APPLE_ENCHANTED = ShapedRecipeConfig.Builder("bedrock/redstone_apple_enchanted")
        .category(RecipeCategory.FOOD)
        .result(Food.REDSTONE_APPLE_ENCHANTED.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', Items.REDSTONE_BLOCK)
        .define('X', Items.APPLE)
        .unlockedBy(Items.REDSTONE_BLOCK)
        .build()

    private val RECIPE_TOFU = ShapedRecipeConfig.Builder("bedrock/tofu")
        .category(RecipeCategory.FOOD)
        .result(Food.TOFU.get())
        .pattern(
            "XX",
        )
        .define('X', Crop.SOYBEAN.get())
        .unlockedBy(Crop.SOYBEAN.get())
        .build()

    private val RECIPE_URANIUM_APPLE = ShapedRecipeConfig.Builder("bedrock/uranium_apple")
        .category(RecipeCategory.FOOD)
        .result(Food.URANIUM_APPLE.get())
        .pattern(
            "###",
            "#X#",
            "#A#",
        )
        .define('#', Material.HIGH_CONCENTRATION_URANIUM.get())
        .define('X', Food.IRON_APPLE.get())
        .define('A', Items.WITHER_ROSE)
        .unlockedBy(Material.HIGH_CONCENTRATION_URANIUM.get())
        .build()

    fun build(context: RecipeContext) {
        RecipeDsl.save(context, A_BOWL_OF_RICE)
        RecipeDsl.save(context, RICE_WINE)
        RecipeDsl.save(context, RICE)
        RecipeDsl.save(context, RECIPE_A_PIECE_OF_SALMON)
        RecipeDsl.save(context, RECIPE_APPLE_PIE)
        RecipeDsl.save(context, RECIPE_BRAIN_RICE)
        RecipeDsl.save(context, RECIPE_CANDY)
        RecipeDsl.save(context, RECIPE_CANDY_BY_BLOCK)
        RecipeDsl.save(context, RECIPE_CHOCOLATE_COOKIE)
        RecipeDsl.save(context, RECIPE_CHOCOLATES)
        RecipeDsl.save(context, RECIPE_DIAMOND_APPLE)
        RecipeDsl.save(context, RECIPE_DIAMOND_APPLE_ENCHANTED)
        RecipeDsl.save(context, RECIPE_EMERALD_APPLE)
        RecipeDsl.save(context, RECIPE_EMERALD_APPLE_ENCHANTED)
        RecipeDsl.save(context, RECIPE_IRON_APPLE)
        RecipeDsl.save(context, RECIPE_IRON_APPLE_ENCHANTED)
        RecipeDsl.save(context, RECIPE_MELON_PIECE)
        RecipeDsl.save(context, RECIPE_POTATO_RICE)
        RecipeDsl.save(context, RECIPE_REDSTONE_APPLE)
        RecipeDsl.save(context, RECIPE_REDSTONE_APPLE_ENCHANTED)
        RecipeDsl.save(context, RECIPE_TOFU)
        RecipeDsl.save(context, RECIPE_URANIUM_APPLE)
    }
}
