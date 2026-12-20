package com.dec.decisland.datagen.RecipeProvider.recipe

import com.dec.decisland.block.ModBlocks
import com.dec.decisland.datagen.RecipeProvider.RecipeContext
import com.dec.decisland.datagen.RecipeProvider.RecipeDsl
import com.dec.decisland.datagen.RecipeProvider.ShapedRecipeConfig
import com.dec.decisland.item.category.Material
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.tags.ItemTags
import net.minecraft.world.item.Items

/** Vanilla recipes imported from the Bedrock behavior pack. */
object VanillaRecipes {
    private val RECIPE_APPLEENCHANTED = ShapedRecipeConfig.Builder("bedrock/appleenchanted")
        .category(RecipeCategory.MISC)
        .result(Items.ENCHANTED_GOLDEN_APPLE)
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', Items.GOLD_BLOCK)
        .define('X', Items.APPLE)
        .unlockedBy(Items.GOLD_BLOCK)
        .build()

    private val RECIPE_BUCKET_BY_COPPER = ShapedRecipeConfig.Builder("bedrock/bucket_by_copper")
        .category(RecipeCategory.MISC)
        .result(Items.BUCKET)
        .pattern(
            "# #",
            " # ",
        )
        .define('#', Items.COPPER_INGOT)
        .unlockedBy(Items.COPPER_INGOT)
        .build()

    private val RECIPE_BUCKET_BY_STEEL = ShapedRecipeConfig.Builder("bedrock/bucket_by_steel")
        .category(RecipeCategory.MISC)
        .result(Items.BUCKET)
        .pattern(
            "# #",
            " # ",
        )
        .define('#', Material.STEEL_INGOT.get())
        .unlockedBy(Material.STEEL_INGOT.get())
        .build()

    private val RECIPE_COAL_BY_NUGGET = ShapedRecipeConfig.Builder("bedrock/coal_by_nugget")
        .category(RecipeCategory.MISC)
        .result(Items.COAL)
        .pattern(
            "###",
            "###",
            "###",
        )
        .define('#', Material.COAL_NUGGET.get())
        .unlockedBy(Material.COAL_NUGGET.get())
        .build()

    private val RECIPE_COBBLESTONE_BY_SMALL_STONE = ShapedRecipeConfig.Builder("bedrock/cobblestone_by_small_stone")
        .category(RecipeCategory.MISC)
        .result(Items.COBBLESTONE)
        .pattern(
            "##",
            "##",
        )
        .define('#', Material.SMALL_STONE.get())
        .unlockedBy(Material.SMALL_STONE.get())
        .build()

    private val RECIPE_DIAMOND_BY_NUGGET = ShapedRecipeConfig.Builder("bedrock/diamond_by_nugget")
        .category(RecipeCategory.MISC)
        .result(Items.DIAMOND)
        .pattern(
            "###",
            "###",
            "###",
        )
        .define('#', Material.DIAMOND_NUGGET.get())
        .unlockedBy(Material.DIAMOND_NUGGET.get())
        .build()

    private val RECIPE_DIAMOND_HORSE_ARMOR = ShapedRecipeConfig.Builder("bedrock/diamond_horse_armor")
        .category(RecipeCategory.MISC)
        .result(Items.DIAMOND_HORSE_ARMOR)
        .pattern(
            "# #",
            "#A#",
            "# #",
        )
        .define('#', Items.DIAMOND)
        .define('A', Items.LEATHER)
        .unlockedBy(Items.DIAMOND)
        .build()

    private val RECIPE_ELYTRA = ShapedRecipeConfig.Builder("bedrock/elytra")
        .category(RecipeCategory.MISC)
        .result(Items.ELYTRA)
        .pattern(
            "CEC",
            "A#A",
            "XDX",
        )
        .define('E', Material.ENDER_SUBSTANCE.get())
        .define('C', Material.ENDER_BREATH.get())
        .define('D', Material.ENDER_CORE.get())
        .define('#', Material.HEMP_ROPE.get())
        .define('A', Material.COMPLETE_BAT_WING.get())
        .define('X', Items.PHANTOM_MEMBRANE)
        .unlockedBy(Material.ENDER_SUBSTANCE.get())
        .build()

    private val RECIPE_EMERALD_BY_NUGGET = ShapedRecipeConfig.Builder("bedrock/emerald_by_nugget")
        .category(RecipeCategory.MISC)
        .result(Items.EMERALD)
        .pattern(
            "###",
            "###",
            "###",
        )
        .define('#', Material.EMERALD_NUGGET.get())
        .unlockedBy(Material.EMERALD_NUGGET.get())
        .build()

    private val RECIPE_FIRE_CHARGE_BY_LAVA_ESSENCE = ShapedRecipeConfig.Builder("bedrock/fire_charge_by_lava_essence")
        .category(RecipeCategory.MISC)
        .result(Items.FIRE_CHARGE)
        .count(3)
        .pattern(
            "C",
            "B",
        )
        .define('C', Items.GUNPOWDER)
        .define('B', Material.LAVA_ESSENCE.get())
        .unlockedBy(Items.GUNPOWDER)
        .build()

    private val RECIPE_GOLD_HORSE_ARMOR = ShapedRecipeConfig.Builder("bedrock/gold_horse_armor")
        .category(RecipeCategory.MISC)
        .result(Items.GOLDEN_HORSE_ARMOR)
        .pattern(
            "# #",
            "#A#",
            "# #",
        )
        .define('#', Items.GOLD_INGOT)
        .define('A', Items.LEATHER)
        .unlockedBy(Items.GOLD_INGOT)
        .build()

    private val RECIPE_IRON_HORSE_ARMOR = ShapedRecipeConfig.Builder("bedrock/iron_horse_armor")
        .category(RecipeCategory.MISC)
        .result(Items.IRON_HORSE_ARMOR)
        .pattern(
            "# #",
            "#A#",
            "# #",
        )
        .define('#', Items.IRON_INGOT)
        .define('A', Items.LEATHER)
        .unlockedBy(Items.IRON_INGOT)
        .build()

    private val RECIPE_LAPIS_BY_NUGGET = ShapedRecipeConfig.Builder("bedrock/lapis_by_nugget")
        .category(RecipeCategory.MISC)
        .result(Items.LAPIS_LAZULI)
        .pattern(
            "###",
            "###",
            "###",
        )
        .define('#', Material.LAPIS_NUGGET.get())
        .unlockedBy(Material.LAPIS_NUGGET.get())
        .build()

    private val RECIPE_MAGMA_CREAM_BY_LAVA_ESSENCE = ShapedRecipeConfig.Builder("bedrock/magma_cream_by_lava_essence")
        .category(RecipeCategory.MISC)
        .result(Items.FIRE_CHARGE)
        .count(4)
        .pattern(
            "C",
            "B",
        )
        .define('C', Material.LAVA_NUGGET.get())
        .define('B', Material.LAVA_ESSENCE.get())
        .unlockedBy(Material.LAVA_NUGGET.get())
        .build()

    private val RECIPE_MINECART_BY_COPPER = ShapedRecipeConfig.Builder("bedrock/minecart_by_copper")
        .category(RecipeCategory.MISC)
        .result(Items.MINECART)
        .pattern(
            "# #",
            "###",
        )
        .define('#', Items.COPPER_INGOT)
        .unlockedBy(Items.COPPER_INGOT)
        .build()

    private val RECIPE_MINECART_BY_STEEL = ShapedRecipeConfig.Builder("bedrock/minecart_by_steel")
        .category(RecipeCategory.MISC)
        .result(Items.MINECART)
        .pattern(
            "# #",
            "###",
        )
        .define('#', Material.STEEL_INGOT.get())
        .unlockedBy(Material.STEEL_INGOT.get())
        .build()

    private val RECIPE_ROTTEN_FLESH_BY_BLOCK = ShapedRecipeConfig.Builder("bedrock/rotten_flesh_by_block")
        .category(RecipeCategory.MISC)
        .result(Items.ROTTEN_FLESH)
        .count(9)
        .pattern(
            "#",
        )
        .define('#', ModBlocks.ROTTEN_FLESH_BLOCK.get().asItem())
        .unlockedBy(ModBlocks.ROTTEN_FLESH_BLOCK.get().asItem())
        .build()

    private val RECIPE_SADDLE = ShapedRecipeConfig.Builder("bedrock/saddle")
        .category(RecipeCategory.MISC)
        .result(Items.SADDLE)
        .pattern(
            "###",
            "XAX",
        )
        .define('#', Items.LEATHER)
        .define('A', Material.HEMP_ROPE.get())
        .define('X', Items.IRON_INGOT)
        .unlockedBy(Items.LEATHER)
        .build()

    private val RECIPE_SHULKER_SHELL = ShapedRecipeConfig.Builder("bedrock/shulker_shell")
        .category(RecipeCategory.MISC)
        .result(Items.SHULKER_SHELL)
        .pattern(
            "XX",
            "XX",
        )
        .define('X', Material.ENDER_SUBSTANCE.get())
        .unlockedBy(Material.ENDER_SUBSTANCE.get())
        .build()

    private val RECIPE_SKULL1 = ShapedRecipeConfig.Builder("bedrock/skull1")
        .category(RecipeCategory.MISC)
        .result(Items.WITHER_SKELETON_SKULL)
        .pattern(
            " X ",
            "X#X",
            " X ",
        )
        .define('#', Material.WITHER_SUBSTANCE.get())
        .define('X', Items.COAL)
        .unlockedBy(Material.WITHER_SUBSTANCE.get())
        .build()

    private val RECIPE_SWEET_BERRIES_BY_BLOCK = ShapedRecipeConfig.Builder("bedrock/sweet_berries_by_block")
        .category(RecipeCategory.MISC)
        .result(Items.SWEET_BERRIES)
        .count(9)
        .pattern(
            "#",
        )
        .define('#', ModBlocks.SWEET_BERRIES_BLOCK.get().asItem())
        .unlockedBy(ModBlocks.SWEET_BERRIES_BLOCK.get().asItem())
        .build()

    fun build(context: RecipeContext) {
        RecipeDsl.save(context, RECIPE_APPLEENCHANTED)
        RecipeDsl.save(context, RECIPE_BUCKET_BY_COPPER)
        RecipeDsl.save(context, RECIPE_BUCKET_BY_STEEL)
        RecipeDsl.save(context, RECIPE_COAL_BY_NUGGET)
        RecipeDsl.save(context, RECIPE_COBBLESTONE_BY_SMALL_STONE)
        RecipeDsl.save(context, RECIPE_DIAMOND_BY_NUGGET)
        RecipeDsl.save(context, RECIPE_DIAMOND_HORSE_ARMOR)
        RecipeDsl.save(context, RECIPE_ELYTRA)
        RecipeDsl.save(context, RECIPE_EMERALD_BY_NUGGET)
        RecipeDsl.save(context, RECIPE_FIRE_CHARGE_BY_LAVA_ESSENCE)
        RecipeDsl.save(context, RECIPE_GOLD_HORSE_ARMOR)
        RecipeDsl.save(context, RECIPE_IRON_HORSE_ARMOR)
        RecipeDsl.save(context, RECIPE_LAPIS_BY_NUGGET)
        RecipeDsl.save(context, RECIPE_MAGMA_CREAM_BY_LAVA_ESSENCE)
        RecipeDsl.save(context, RECIPE_MINECART_BY_COPPER)
        RecipeDsl.save(context, RECIPE_MINECART_BY_STEEL)
        RecipeDsl.save(context, RECIPE_ROTTEN_FLESH_BY_BLOCK)
        RecipeDsl.save(context, RECIPE_SADDLE)
        RecipeDsl.save(context, RECIPE_SHULKER_SHELL)
        RecipeDsl.save(context, RECIPE_SKULL1)
        RecipeDsl.save(context, RECIPE_SWEET_BERRIES_BY_BLOCK)
    }
}
