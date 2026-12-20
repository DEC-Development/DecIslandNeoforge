package com.dec.decisland.datagen.RecipeProvider.recipe

import com.dec.decisland.block.ModBlocks
import com.dec.decisland.datagen.RecipeProvider.RecipeContext
import com.dec.decisland.datagen.RecipeProvider.RecipeDsl
import com.dec.decisland.datagen.RecipeProvider.ShapedRecipeConfig
import com.dec.decisland.datagen.RecipeProvider.ShapelessRecipeConfig
import com.dec.decisland.item.ModItems
import com.dec.decisland.item.category.Food
import com.dec.decisland.item.category.Material
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.tags.ItemTags
import net.minecraft.world.item.Items

object MaterialRecipes {
    private val COPPER_NUGGET_FROM_INGOT = ShapelessRecipeConfig.Builder("copper_nugget_from_ingot")
        .category(RecipeCategory.MISC)
        .result(ModItems.COPPER_NUGGET.get())
        .count(9)
        .require(Items.COPPER_INGOT)
        .unlockedBy(Items.COPPER_INGOT)
        .build()

    private val COPPER_INGOT_FROM_NUGGETS = ShapedRecipeConfig.Builder("copper_ingot_from_nuggets")
        .category(RecipeCategory.MISC)
        .result(Items.COPPER_INGOT)
        .pattern(
            "NNN",
            "NNN",
            "NNN",
        )
        .define('N', ModItems.COPPER_NUGGET.get())
        .unlockedBy(ModItems.COPPER_NUGGET.get())
        .build()

    private val EVERLASTING_WINTER_STICK: ShapelessRecipeConfig =
        ShapelessRecipeConfig.Builder("everlasting_winter_stick")
            .category(RecipeCategory.MISC)
            .result(Material.EVERLASTING_WINTER_STICK.get())
            .require(Material.ICE_ROD.get())
            .require(Material.EVERLASTING_WINTER_INGOT.get())
            .unlockedBy(Material.EVERLASTING_WINTER_INGOT.get())
            .build()

    private val RECIPE_COAL_NUGGET_BY_INGOT = ShapedRecipeConfig.Builder("bedrock/coal_nugget_by_ingot")
        .category(RecipeCategory.MISC)
        .result(Material.COAL_NUGGET.get())
        .count(9)
        .pattern(
            "#",
        )
        .define('#', Items.COAL)
        .unlockedBy(Items.COAL)
        .build()

    private val RECIPE_COMPLETE_BAT_WING = ShapedRecipeConfig.Builder("bedrock/complete_bat_wing")
        .category(RecipeCategory.MISC)
        .result(Material.COMPLETE_BAT_WING.get())
        .pattern(
            "XX",
            "XX",
        )
        .define('X', Material.BAT_WING.get())
        .unlockedBy(Material.BAT_WING.get())
        .build()

    private val RECIPE_DARK_DEBRIS = ShapedRecipeConfig.Builder("bedrock/dark_debris")
        .category(RecipeCategory.MISC)
        .result(Material.DARK_DEBRIS.get())
        .pattern(
            "XXX",
            "XAX",
            "XXX",
        )
        .define('X', Food.POLLUTION_ALGAE.get())
        .define('A', Material.STAR_DEBRIS.get())
        .unlockedBy(Food.POLLUTION_ALGAE.get())
        .build()

    private val RECIPE_DIAMOND_NUGGET_BY_INGOT = ShapedRecipeConfig.Builder("bedrock/diamond_nugget_by_ingot")
        .category(RecipeCategory.MISC)
        .result(Material.DIAMOND_NUGGET.get())
        .count(9)
        .pattern(
            "#",
        )
        .define('#', Items.DIAMOND)
        .unlockedBy(Items.DIAMOND)
        .build()

    private val RECIPE_EMERALD_NUGGET_BY_EMERALD = ShapedRecipeConfig.Builder("bedrock/emerald_nugget_by_emerald")
        .category(RecipeCategory.MISC)
        .result(Material.EMERALD_NUGGET.get())
        .count(9)
        .pattern(
            "#",
        )
        .define('#', Items.EMERALD)
        .unlockedBy(Items.EMERALD)
        .build()

    private val RECIPE_EMPTY_TOTEM = ShapedRecipeConfig.Builder("bedrock/empty_totem")
        .category(RecipeCategory.MISC)
        .result(Material.EMPTY_TOTEM.get())
        .pattern(
            " # ",
            "AXA",
            " A ",
        )
        .define('#', Items.GOLD_INGOT)
        .define('A', Items.GOLD_NUGGET)
        .define('X', Items.GOLDEN_APPLE)
        .unlockedBy(Items.GOLD_INGOT)
        .build()

    private val RECIPE_EMPTY_TOTEM_BY_TOTEM = ShapedRecipeConfig.Builder("bedrock/empty_totem_by_totem")
        .category(RecipeCategory.MISC)
        .result(Material.EMPTY_TOTEM.get())
        .pattern(
            "#",
            "X",
        )
        .define('#', Items.IRON_INGOT)
        .define('X', Items.TOTEM_OF_UNDYING)
        .unlockedBy(Items.IRON_INGOT)
        .build()

    private val RECIPE_ENDER_BREATH = ShapedRecipeConfig.Builder("bedrock/ender_breath")
        .category(RecipeCategory.MISC)
        .result(Material.ENDER_BREATH.get())
        .pattern(
            "X ",
            "# ",
        )
        .define('#', Items.DRAGON_BREATH)
        .define('X', Material.ENDER_POWDER.get())
        .unlockedBy(Items.DRAGON_BREATH)
        .build()

    private val RECIPE_ENDER_CORE = ShapedRecipeConfig.Builder("bedrock/ender_core")
        .category(RecipeCategory.MISC)
        .result(Material.ENDER_CORE.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('X', Items.ENDER_EYE)
        .define('#', Material.ENDER_STONE.get())
        .unlockedBy(Items.ENDER_EYE)
        .build()

    private val RECIPE_ENDER_STONE = ShapedRecipeConfig.Builder("bedrock/ender_stone")
        .category(RecipeCategory.MISC)
        .result(Material.ENDER_STONE.get())
        .pattern(
            "###",
            "###",
            "###",
        )
        .define('#', Material.ENDER_POWDER.get())
        .unlockedBy(Material.ENDER_POWDER.get())
        .build()

    private val RECIPE_ENRICHED_URANIUM = ShapedRecipeConfig.Builder("bedrock/enriched_uranium")
        .category(RecipeCategory.MISC)
        .result(Material.ENRICHED_URANIUM.get())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Material.HIGH_CONCENTRATION_URANIUM.get())
        .unlockedBy(Material.HIGH_CONCENTRATION_URANIUM.get())
        .build()

    private val RECIPE_HEALTH_STONE = ShapedRecipeConfig.Builder("bedrock/health_stone")
        .category(RecipeCategory.MISC)
        .result(Material.HEALTH_STONE.get())
        .pattern(
            "#X",
        )
        .define('#', Material.HEALTH_NUGGET.get())
        .define('X', Material.SMALL_STONE.get())
        .unlockedBy(Material.HEALTH_NUGGET.get())
        .build()

    private val RECIPE_ICE_INGOT = ShapedRecipeConfig.Builder("bedrock/ice_ingot")
        .category(RecipeCategory.MISC)
        .result(Material.ICE_INGOT.get())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Material.ICE_NUGGET.get())
        .unlockedBy(Material.ICE_NUGGET.get())
        .build()

    private val RECIPE_ICE_NUGGET = ShapedRecipeConfig.Builder("bedrock/ice_nugget")
        .category(RecipeCategory.MISC)
        .result(Material.ICE_NUGGET.get())
        .count(9)
        .pattern(
            "#",
        )
        .define('#', Material.ICE_INGOT.get())
        .unlockedBy(Material.ICE_INGOT.get())
        .build()

    private val RECIPE_IRON_KEY = ShapedRecipeConfig.Builder("bedrock/iron_key")
        .category(RecipeCategory.MISC)
        .result(Material.IRON_KEY.get())
        .pattern(
            "X",
            "X",
            "X",
        )
        .define('X', Items.IRON_NUGGET)
        .unlockedBy(Items.IRON_NUGGET)
        .build()

    private val RECIPE_IRON_STICK = ShapedRecipeConfig.Builder("bedrock/iron_stick")
        .category(RecipeCategory.MISC)
        .result(Material.IRON_STICK.get())
        .count(2)
        .pattern(
            "#",
            "#",
        )
        .define('#', Items.IRON_INGOT)
        .unlockedBy(Items.IRON_INGOT)
        .build()

    private val RECIPE_LAPIS_NUGGET_BY_EMERALD = ShapedRecipeConfig.Builder("bedrock/lapis_nugget_by_emerald")
        .category(RecipeCategory.MISC)
        .result(Material.LAPIS_NUGGET.get())
        .count(9)
        .pattern(
            "#",
        )
        .define('#', Items.LAPIS_LAZULI)
        .unlockedBy(Items.LAPIS_LAZULI)
        .build()

    private val RECIPE_LAVA_INGOT = ShapedRecipeConfig.Builder("bedrock/lava_ingot")
        .category(RecipeCategory.MISC)
        .result(Material.LAVA_INGOT.get())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Material.LAVA_NUGGET.get())
        .unlockedBy(Material.LAVA_NUGGET.get())
        .build()

    private val RECIPE_LAVA_INGOT_BY_BLOCK = ShapedRecipeConfig.Builder("bedrock/lava_ingot_by_block")
        .category(RecipeCategory.MISC)
        .result(Material.LAVA_INGOT.get())
        .count(9)
        .pattern(
            "#",
        )
        .define('#', ModBlocks.SOLIDIFIED_LAVA_BLOCK.get().asItem())
        .unlockedBy(ModBlocks.SOLIDIFIED_LAVA_BLOCK.get().asItem())
        .build()

    private val RECIPE_LAVA_INGOT_BY_NUGGET = ShapedRecipeConfig.Builder("bedrock/lava_ingot_by_nugget")
        .category(RecipeCategory.MISC)
        .result(Material.LAVA_INGOT.get())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Material.LAVA_NUGGET.get())
        .unlockedBy(Material.LAVA_NUGGET.get())
        .build()

    private val RECIPE_LAVA_NUGGET = ShapedRecipeConfig.Builder("bedrock/lava_nugget")
        .category(RecipeCategory.MISC)
        .result(Material.LAVA_NUGGET.get())
        .count(9)
        .pattern(
            "#",
        )
        .define('#', Material.LAVA_INGOT.get())
        .unlockedBy(Material.LAVA_INGOT.get())
        .build()

    private val RECIPE_LIGHTNING_STONE = ShapedRecipeConfig.Builder("bedrock/lightning_stone")
        .category(RecipeCategory.MISC)
        .result(Material.LIGHTNING_STONE.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('X', Material.STREAM_STONE.get())
        .define('#', Items.LAPIS_LAZULI)
        .unlockedBy(Material.STREAM_STONE.get())
        .build()

    private val RECIPE_MAGIC_ARTICLE = ShapedRecipeConfig.Builder("bedrock/magic_article")
        .category(RecipeCategory.MISC)
        .result(Material.MAGIC_ARTICLE.get())
        .count(2)
        .pattern(
            "X",
            "#",
        )
        .define('#', Items.IRON_NUGGET)
        .define('X', Material.MAGIC_POWDER.get())
        .unlockedBy(Items.IRON_NUGGET)
        .build()

    private val RECIPE_MAGIC_POWDER_BY_BLUE_GEM_DEBRIS = ShapedRecipeConfig.Builder("bedrock/magic_powder_by_blue_gem_debris")
        .category(RecipeCategory.MISC)
        .result(Material.MAGIC_POWDER.get())
        .count(32)
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', Items.LAPIS_LAZULI)
        .define('X', Material.BLUE_GEM_DEBRIS.get())
        .unlockedBy(Items.LAPIS_LAZULI)
        .build()

    private val RECIPE_MAGIC_POWDER_BY_RED_GEM_DEBRIS = ShapedRecipeConfig.Builder("bedrock/magic_powder_by_red_gem_debris")
        .category(RecipeCategory.MISC)
        .result(Material.MAGIC_POWDER.get())
        .count(64)
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', Items.LAPIS_LAZULI)
        .define('X', Material.RED_GEM_DEBRIS.get())
        .unlockedBy(Items.LAPIS_LAZULI)
        .build()

    private val RECIPE_MAGIC_SURGE_CORE = ShapedRecipeConfig.Builder("bedrock/magic_surge_core")
        .category(RecipeCategory.MISC)
        .result(Material.MAGIC_SURGE_CORE.get())
        .pattern(
            "X#X",
            "#A#",
            "X#X",
        )
        .define('A', Items.CONDUIT)
        .define('#', Material.STREAM_STONE.get())
        .define('X', Material.MAGIC_POWDER.get())
        .unlockedBy(Items.CONDUIT)
        .build()

    private val RECIPE_PULSE_STONE = ShapedRecipeConfig.Builder("bedrock/pulse_stone")
        .category(RecipeCategory.MISC)
        .result(Material.PULSE_STONE.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('X', Material.STREAM_STONE.get())
        .define('#', Items.REDSTONE)
        .unlockedBy(Material.STREAM_STONE.get())
        .build()

    private val RECIPE_PURE_INGOT = ShapedRecipeConfig.Builder("bedrock/pure_ingot")
        .category(RecipeCategory.MISC)
        .result(Material.PURE_INGOT.get())
        .pattern(
            "X ",
            "# ",
        )
        .define('#', Items.IRON_INGOT)
        .define('X', Material.FLOWER_ESSENCE.get())
        .unlockedBy(Items.IRON_INGOT)
        .build()

    private val RECIPE_RADIATE_CRYSTAL = ShapedRecipeConfig.Builder("bedrock/radiate_crystal")
        .category(RecipeCategory.MISC)
        .result(Material.RADIATE_CRYSTAL.get())
        .pattern(
            "GGG",
            "GEG",
            "GTG",
        )
        .define('T', Items.GHAST_TEAR)
        .define('E', Material.HIGH_CONCENTRATION_URANIUM.get())
        .define('G', Items.GLASS)
        .unlockedBy(Items.GHAST_TEAR)
        .build()

    private val RECIPE_ROUGH_STEEL = ShapedRecipeConfig.Builder("bedrock/rough_steel")
        .category(RecipeCategory.MISC)
        .result(Material.ROUGH_STEEL.get())
        .pattern(
            "X#",
            "#X",
        )
        .define('#', Items.COAL)
        .define('X', Items.IRON_INGOT)
        .unlockedBy(Items.COAL)
        .build()

    private val RECIPE_SHADOW_CRYSTAL = ShapedRecipeConfig.Builder("bedrock/shadow_crystal")
        .category(RecipeCategory.MISC)
        .result(Material.SHADOW_CRYSTAL.get())
        .pattern(
            "GGG",
            "GEG",
            "GTG",
        )
        .define('T', Material.ENDER_BREATH.get())
        .define('E', Material.ENDER_CORE.get())
        .define('G', Items.GLASS)
        .unlockedBy(Material.ENDER_BREATH.get())
        .build()

    private val RECIPE_SHADOW_FEATHER = ShapedRecipeConfig.Builder("bedrock/shadow_feather")
        .category(RecipeCategory.MISC)
        .result(Material.SHADOW_FEATHER.get())
        .pattern(
            "GTG",
            "TET",
            "GTG",
        )
        .define('T', Material.ENDER_BREATH.get())
        .define('E', Items.FEATHER)
        .define('G', Material.ENDER_POWDER.get())
        .unlockedBy(Material.ENDER_BREATH.get())
        .build()

    private val RECIPE_SMALL_STONE_BLOCK = ShapedRecipeConfig.Builder("bedrock/small_stone_block")
        .category(RecipeCategory.MISC)
        .result(Material.SMALL_STONE_BLOCK.get())
        .count(2)
        .pattern(
            "#",
        )
        .define('#', Items.COBBLESTONE)
        .unlockedBy(Items.COBBLESTONE)
        .build()

    private val RECIPE_STEEL_BY_BLOCK = ShapedRecipeConfig.Builder("bedrock/steel_by_block")
        .category(RecipeCategory.MISC)
        .result(Material.STEEL_INGOT.get())
        .count(9)
        .pattern(
            "#",
        )
        .define('#', ModBlocks.STEEL_BLOCK.get().asItem())
        .unlockedBy(ModBlocks.STEEL_BLOCK.get().asItem())
        .build()

    private val RECIPE_STEEL_INGOT_BY_NUGGET = ShapedRecipeConfig.Builder("bedrock/steel_ingot_by_nugget")
        .category(RecipeCategory.MISC)
        .result(Material.STEEL_INGOT.get())
        .pattern(
            "###",
            "###",
            "###",
        )
        .define('#', Material.STEEL_NUGGET.get())
        .unlockedBy(Material.STEEL_NUGGET.get())
        .build()

    private val RECIPE_STEEL_NUGGET_BY_STEEL_INGOT = ShapedRecipeConfig.Builder("bedrock/steel_nugget_by_steel_ingot")
        .category(RecipeCategory.MISC)
        .result(Material.STEEL_NUGGET.get())
        .count(9)
        .pattern(
            "#",
        )
        .define('#', Material.STEEL_INGOT.get())
        .unlockedBy(Material.STEEL_INGOT.get())
        .build()

    private val RECIPE_STRAW_ROPE = ShapedRecipeConfig.Builder("bedrock/straw_rope")
        .category(RecipeCategory.MISC)
        .result(Material.STRAW_ROPE.get())
        .pattern(
            "X",
            "X",
        )
        .define('X', Items.SHORT_GRASS)
        .unlockedBy(Items.SHORT_GRASS)
        .build()

    private val RECIPE_URANIUM_BY_BLOCK = ShapedRecipeConfig.Builder("bedrock/uranium_by_block")
        .category(RecipeCategory.MISC)
        .result(Material.URANIUM.get())
        .count(9)
        .pattern(
            "#",
        )
        .define('#', ModBlocks.URANIUM_BLOCK.get().asItem())
        .unlockedBy(ModBlocks.URANIUM_BLOCK.get().asItem())
        .build()

    private val RECIPE_WINE_GLASS = ShapedRecipeConfig.Builder("bedrock/wine_glass")
        .category(RecipeCategory.MISC)
        .result(Material.WINE_GLASS.get())
        .count(16)
        .pattern(
            "X X",
            " X ",
            "XXX",
        )
        .define('X', Items.GLASS)
        .unlockedBy(Items.GLASS)
        .build()

    private val RECIPE_WITHER_SUBSTANCE = ShapedRecipeConfig.Builder("bedrock/wither_substance")
        .category(RecipeCategory.MISC)
        .result(Material.WITHER_SUBSTANCE.get())
        .pattern(
            "XXX",
            "X#X",
            "XXX",
        )
        .define('#', Material.ENDER_SUBSTANCE.get())
        .define('X', Items.SOUL_SAND)
        .unlockedBy(Material.ENDER_SUBSTANCE.get())
        .build()

    fun build(context: RecipeContext) {
        RecipeDsl.save(context, EVERLASTING_WINTER_STICK)
        RecipeDsl.save(context, COPPER_NUGGET_FROM_INGOT)
        RecipeDsl.save(context, COPPER_INGOT_FROM_NUGGETS)
        RecipeDsl.save(context, RECIPE_COAL_NUGGET_BY_INGOT)
        RecipeDsl.save(context, RECIPE_COMPLETE_BAT_WING)
        RecipeDsl.save(context, RECIPE_DARK_DEBRIS)
        RecipeDsl.save(context, RECIPE_DIAMOND_NUGGET_BY_INGOT)
        RecipeDsl.save(context, RECIPE_EMERALD_NUGGET_BY_EMERALD)
        RecipeDsl.save(context, RECIPE_EMPTY_TOTEM)
        RecipeDsl.save(context, RECIPE_EMPTY_TOTEM_BY_TOTEM)
        RecipeDsl.save(context, RECIPE_ENDER_BREATH)
        RecipeDsl.save(context, RECIPE_ENDER_CORE)
        RecipeDsl.save(context, RECIPE_ENDER_STONE)
        RecipeDsl.save(context, RECIPE_ENRICHED_URANIUM)
        RecipeDsl.save(context, RECIPE_HEALTH_STONE)
        RecipeDsl.save(context, RECIPE_ICE_INGOT)
        RecipeDsl.save(context, RECIPE_ICE_NUGGET)
        RecipeDsl.save(context, RECIPE_IRON_KEY)
        RecipeDsl.save(context, RECIPE_IRON_STICK)
        RecipeDsl.save(context, RECIPE_LAPIS_NUGGET_BY_EMERALD)
        RecipeDsl.save(context, RECIPE_LAVA_INGOT)
        RecipeDsl.save(context, RECIPE_LAVA_INGOT_BY_BLOCK)
        RecipeDsl.save(context, RECIPE_LAVA_INGOT_BY_NUGGET)
        RecipeDsl.save(context, RECIPE_LAVA_NUGGET)
        RecipeDsl.save(context, RECIPE_LIGHTNING_STONE)
        RecipeDsl.save(context, RECIPE_MAGIC_ARTICLE)
        RecipeDsl.save(context, RECIPE_MAGIC_POWDER_BY_BLUE_GEM_DEBRIS)
        RecipeDsl.save(context, RECIPE_MAGIC_POWDER_BY_RED_GEM_DEBRIS)
        RecipeDsl.save(context, RECIPE_MAGIC_SURGE_CORE)
        RecipeDsl.save(context, RECIPE_PULSE_STONE)
        RecipeDsl.save(context, RECIPE_PURE_INGOT)
        RecipeDsl.save(context, RECIPE_RADIATE_CRYSTAL)
        RecipeDsl.save(context, RECIPE_ROUGH_STEEL)
        RecipeDsl.save(context, RECIPE_SHADOW_CRYSTAL)
        RecipeDsl.save(context, RECIPE_SHADOW_FEATHER)
        RecipeDsl.save(context, RECIPE_SMALL_STONE_BLOCK)
        RecipeDsl.save(context, RECIPE_STEEL_BY_BLOCK)
        RecipeDsl.save(context, RECIPE_STEEL_INGOT_BY_NUGGET)
        RecipeDsl.save(context, RECIPE_STEEL_NUGGET_BY_STEEL_INGOT)
        RecipeDsl.save(context, RECIPE_STRAW_ROPE)
        RecipeDsl.save(context, RECIPE_URANIUM_BY_BLOCK)
        RecipeDsl.save(context, RECIPE_WINE_GLASS)
        RecipeDsl.save(context, RECIPE_WITHER_SUBSTANCE)
    }
}
