package com.dec.decisland.datagen.RecipeProvider.recipe

import com.dec.decisland.datagen.RecipeProvider.RecipeContext
import com.dec.decisland.datagen.RecipeProvider.RecipeDsl
import com.dec.decisland.datagen.RecipeProvider.ShapedRecipeConfig
import com.dec.decisland.item.category.Armor
import com.dec.decisland.item.category.Material
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.tags.ItemTags
import net.minecraft.world.item.Items

/** Armor recipes imported from the Bedrock behavior pack. */
object ArmorRecipes {
    private val RECIPE_AMETHYST_BOOTS = ShapedRecipeConfig.Builder("bedrock/amethyst_boots")
        .category(RecipeCategory.COMBAT)
        .result(Armor.AMETHYST_BOOTS.get())
        .pattern(
            "X X",
            "X X",
        )
        .define('X', Items.AMETHYST_SHARD)
        .unlockedBy(Items.AMETHYST_SHARD)
        .build()

    private val RECIPE_AMETHYST_CHESTPLATE = ShapedRecipeConfig.Builder("bedrock/amethyst_chestplate")
        .category(RecipeCategory.COMBAT)
        .result(Armor.AMETHYST_CHESTPLATE.get())
        .pattern(
            "X X",
            "XXX",
            "XXX",
        )
        .define('X', Items.AMETHYST_SHARD)
        .unlockedBy(Items.AMETHYST_SHARD)
        .build()

    private val RECIPE_AMETHYST_HELMET = ShapedRecipeConfig.Builder("bedrock/amethyst_helmet")
        .category(RecipeCategory.COMBAT)
        .result(Armor.AMETHYST_HELMET.get())
        .pattern(
            "XXX",
            "X X",
        )
        .define('X', Items.AMETHYST_SHARD)
        .unlockedBy(Items.AMETHYST_SHARD)
        .build()

    private val RECIPE_AMETHYST_LEGGINGS = ShapedRecipeConfig.Builder("bedrock/amethyst_leggings")
        .category(RecipeCategory.COMBAT)
        .result(Armor.AMETHYST_LEGGINGS.get())
        .pattern(
            "XXX",
            "X X",
            "X X",
        )
        .define('X', Items.AMETHYST_SHARD)
        .unlockedBy(Items.AMETHYST_SHARD)
        .build()

    private val RECIPE_CRYING_BOOTS = ShapedRecipeConfig.Builder("bedrock/crying_boots")
        .category(RecipeCategory.COMBAT)
        .result(Armor.CRYING_BOOTS.get())
        .pattern(
            " X ",
            "A A",
            "C C",
        )
        .define('X', Items.AMETHYST_SHARD)
        .define('A', Items.CRYING_OBSIDIAN)
        .define('C', Material.ENDER_BONE.get())
        .unlockedBy(Items.AMETHYST_SHARD)
        .build()

    private val RECIPE_CRYING_CHESTPLATE = ShapedRecipeConfig.Builder("bedrock/crying_chestplate")
        .category(RecipeCategory.COMBAT)
        .result(Armor.CRYING_CHESTPLATE.get())
        .pattern(
            "C C",
            "AXA",
            "BAB",
        )
        .define('X', Items.AMETHYST_SHARD)
        .define('A', Items.CRYING_OBSIDIAN)
        .define('B', Material.STEEL_INGOT.get())
        .define('C', Material.ENDER_BONE.get())
        .unlockedBy(Items.AMETHYST_SHARD)
        .build()

    private val RECIPE_CRYING_HELMET = ShapedRecipeConfig.Builder("bedrock/crying_helmet")
        .category(RecipeCategory.COMBAT)
        .result(Armor.CRYING_HELMET.get())
        .pattern(
            "AXA",
            "BCB",
        )
        .define('X', Items.AMETHYST_SHARD)
        .define('A', Items.CRYING_OBSIDIAN)
        .define('B', Material.STEEL_INGOT.get())
        .define('C', Material.ENDER_BONE.get())
        .unlockedBy(Items.AMETHYST_SHARD)
        .build()

    private val RECIPE_CRYING_LEGGINGS = ShapedRecipeConfig.Builder("bedrock/crying_leggings")
        .category(RecipeCategory.COMBAT)
        .result(Armor.CRYING_LEGGINGS.get())
        .pattern(
            "BXB",
            "A A",
            "C C",
        )
        .define('X', Items.AMETHYST_SHARD)
        .define('A', Items.CRYING_OBSIDIAN)
        .define('B', Material.STEEL_INGOT.get())
        .define('C', Material.ENDER_BONE.get())
        .unlockedBy(Items.AMETHYST_SHARD)
        .build()

    private val RECIPE_DIRT_BOOTS = ShapedRecipeConfig.Builder("bedrock/dirt_boots")
        .category(RecipeCategory.COMBAT)
        .result(Armor.DIRT_BOOTS.get())
        .pattern(
            "X X",
            "X X",
        )
        .define('X', Items.DIRT)
        .unlockedBy(Items.DIRT)
        .build()

    private val RECIPE_DIRT_CHESTPLATE = ShapedRecipeConfig.Builder("bedrock/dirt_chestplate")
        .category(RecipeCategory.COMBAT)
        .result(Armor.DIRT_CHESTPLATE.get())
        .pattern(
            "X X",
            "XXX",
            "XXX",
        )
        .define('X', Items.DIRT)
        .unlockedBy(Items.DIRT)
        .build()

    private val RECIPE_DIRT_HELMET = ShapedRecipeConfig.Builder("bedrock/dirt_helmet")
        .category(RecipeCategory.COMBAT)
        .result(Armor.DIRT_HELMET.get())
        .pattern(
            "XXX",
            "X X",
        )
        .define('X', Items.DIRT)
        .unlockedBy(Items.DIRT)
        .build()

    private val RECIPE_DIRT_LEGGINGS = ShapedRecipeConfig.Builder("bedrock/dirt_leggings")
        .category(RecipeCategory.COMBAT)
        .result(Armor.DIRT_LEGGINGS.get())
        .pattern(
            "XXX",
            "X X",
            "X X",
        )
        .define('X', Items.DIRT)
        .unlockedBy(Items.DIRT)
        .build()

    private val RECIPE_EMERALD_BOOTS = ShapedRecipeConfig.Builder("bedrock/emerald_boots")
        .category(RecipeCategory.COMBAT)
        .result(Armor.EMERALD_BOOTS.get())
        .pattern(
            "X X",
            "X X",
        )
        .define('X', Items.EMERALD)
        .unlockedBy(Items.EMERALD)
        .build()

    private val RECIPE_EMERALD_CHESTPLATE = ShapedRecipeConfig.Builder("bedrock/emerald_chestplate")
        .category(RecipeCategory.COMBAT)
        .result(Armor.EMERALD_CHESTPLATE.get())
        .pattern(
            "X X",
            "XXX",
            "XXX",
        )
        .define('X', Items.EMERALD)
        .unlockedBy(Items.EMERALD)
        .build()

    private val RECIPE_EMERALD_HELMET = ShapedRecipeConfig.Builder("bedrock/emerald_helmet")
        .category(RecipeCategory.COMBAT)
        .result(Armor.EMERALD_HELMET.get())
        .pattern(
            "XXX",
            "X X",
        )
        .define('X', Items.EMERALD)
        .unlockedBy(Items.EMERALD)
        .build()

    private val RECIPE_EMERALD_LEGGINGS = ShapedRecipeConfig.Builder("bedrock/emerald_leggings")
        .category(RecipeCategory.COMBAT)
        .result(Armor.EMERALD_LEGGINGS.get())
        .pattern(
            "XXX",
            "X X",
            "X X",
        )
        .define('X', Items.EMERALD)
        .unlockedBy(Items.EMERALD)
        .build()

    private val RECIPE_EVERLASTING_WINTER_BOOTS = ShapedRecipeConfig.Builder("bedrock/everlasting_winter_boots")
        .category(RecipeCategory.COMBAT)
        .result(Armor.EVERLASTING_WINTER_BOOTS.get())
        .pattern(
            "BAB",
            "X X",
        )
        .define('X', Material.EVERLASTING_WINTER_INGOT.get())
        .define('B', Material.EVERLASTING_WINTER_STICK.get())
        .define('A', Armor.FROZEN_BOOTS.get())
        .unlockedBy(Material.EVERLASTING_WINTER_INGOT.get())
        .build()

    private val RECIPE_EVERLASTING_WINTER_CHESTPLATE = ShapedRecipeConfig.Builder("bedrock/everlasting_winter_chestplate")
        .category(RecipeCategory.COMBAT)
        .result(Armor.EVERLASTING_WINTER_CHESTPLATE.get())
        .pattern(
            " X ",
            "XAX",
            "BBB",
        )
        .define('X', Material.EVERLASTING_WINTER_INGOT.get())
        .define('B', Material.EVERLASTING_WINTER_STICK.get())
        .define('A', Armor.FROZEN_CHESTPLATE.get())
        .unlockedBy(Material.EVERLASTING_WINTER_INGOT.get())
        .build()

    private val RECIPE_EVERLASTING_WINTER_HELMET = ShapedRecipeConfig.Builder("bedrock/everlasting_winter_helmet")
        .category(RecipeCategory.COMBAT)
        .result(Armor.EVERLASTING_WINTER_HELMET.get())
        .pattern(
            "BXB",
            "XAX",
        )
        .define('X', Material.EVERLASTING_WINTER_INGOT.get())
        .define('B', Material.EVERLASTING_WINTER_STICK.get())
        .define('A', Armor.FROZEN_HELMET.get())
        .unlockedBy(Material.EVERLASTING_WINTER_INGOT.get())
        .build()

    private val RECIPE_EVERLASTING_WINTER_LEGGINGS = ShapedRecipeConfig.Builder("bedrock/everlasting_winter_leggings")
        .category(RecipeCategory.COMBAT)
        .result(Armor.EVERLASTING_WINTER_LEGGINGS.get())
        .pattern(
            " X ",
            "BAB",
            "X X",
        )
        .define('X', Material.EVERLASTING_WINTER_INGOT.get())
        .define('B', Material.EVERLASTING_WINTER_STICK.get())
        .define('A', Armor.FROZEN_LEGGINGS.get())
        .unlockedBy(Material.EVERLASTING_WINTER_INGOT.get())
        .build()

    private val RECIPE_FROZEN_BOOTS = ShapedRecipeConfig.Builder("bedrock/frozen_boots")
        .category(RecipeCategory.COMBAT)
        .result(Armor.FROZEN_BOOTS.get())
        .pattern(
            "XAX",
            "XBX",
        )
        .define('A', Items.GOLDEN_BOOTS)
        .define('X', Material.ICE_BRICK.get())
        .define('B', Material.ICE_INGOT.get())
        .unlockedBy(Items.GOLDEN_BOOTS)
        .build()

    private val RECIPE_FROZEN_CHESTPLATE = ShapedRecipeConfig.Builder("bedrock/frozen_chestplate")
        .category(RecipeCategory.COMBAT)
        .result(Armor.FROZEN_CHESTPLATE.get())
        .pattern(
            "X X",
            "XAX",
            "XBX",
        )
        .define('A', Items.GOLDEN_CHESTPLATE)
        .define('X', Material.ICE_BRICK.get())
        .define('B', Material.ICE_INGOT.get())
        .unlockedBy(Items.GOLDEN_CHESTPLATE)
        .build()

    private val RECIPE_FROZEN_HELMET = ShapedRecipeConfig.Builder("bedrock/frozen_helmet")
        .category(RecipeCategory.COMBAT)
        .result(Armor.FROZEN_HELMET.get())
        .pattern(
            "XBX",
            "XAX",
        )
        .define('A', Items.GOLDEN_HELMET)
        .define('X', Material.ICE_BRICK.get())
        .define('B', Material.ICE_INGOT.get())
        .unlockedBy(Items.GOLDEN_HELMET)
        .build()

    private val RECIPE_FROZEN_LEGGINGS = ShapedRecipeConfig.Builder("bedrock/frozen_leggings")
        .category(RecipeCategory.COMBAT)
        .result(Armor.FROZEN_LEGGINGS.get())
        .pattern(
            "XAX",
            "XBX",
            "X X",
        )
        .define('A', Items.GOLDEN_LEGGINGS)
        .define('X', Material.ICE_BRICK.get())
        .define('B', Material.ICE_INGOT.get())
        .unlockedBy(Items.GOLDEN_LEGGINGS)
        .build()

    private val RECIPE_LAVA_BOOTS = ShapedRecipeConfig.Builder("bedrock/lava_boots")
        .category(RecipeCategory.COMBAT)
        .result(Armor.LAVA_BOOTS.get())
        .pattern(
            "X X",
            "A A",
        )
        .define('A', Material.LAVA_INGOT.get())
        .define('X', Items.MAGMA_BLOCK)
        .unlockedBy(Material.LAVA_INGOT.get())
        .build()

    private val RECIPE_LAVA_CHESTPLATE = ShapedRecipeConfig.Builder("bedrock/lava_chestplate")
        .category(RecipeCategory.COMBAT)
        .result(Armor.LAVA_CHESTPLATE.get())
        .pattern(
            "XAX",
            "AXA",
            "X X",
        )
        .define('A', Material.LAVA_INGOT.get())
        .define('X', Items.MAGMA_BLOCK)
        .unlockedBy(Material.LAVA_INGOT.get())
        .build()

    private val RECIPE_LAVA_HELMET = ShapedRecipeConfig.Builder("bedrock/lava_helmet")
        .category(RecipeCategory.COMBAT)
        .result(Armor.LAVA_HELMET.get())
        .pattern(
            "XAX",
            "X X",
        )
        .define('A', Material.LAVA_INGOT.get())
        .define('X', Items.MAGMA_BLOCK)
        .unlockedBy(Material.LAVA_INGOT.get())
        .build()

    private val RECIPE_LAVA_LEGGINGS = ShapedRecipeConfig.Builder("bedrock/lava_leggings")
        .category(RecipeCategory.COMBAT)
        .result(Armor.LAVA_LEGGINGS.get())
        .pattern(
            "AXA",
            "X X",
            "X X",
        )
        .define('A', Material.LAVA_INGOT.get())
        .define('X', Items.MAGMA_BLOCK)
        .unlockedBy(Material.LAVA_INGOT.get())
        .build()

    private val RECIPE_RUPERT_BOOTS = ShapedRecipeConfig.Builder("bedrock/rupert_boots")
        .category(RecipeCategory.COMBAT)
        .result(Armor.RUPERT_BOOTS.get())
        .pattern(
            " A ",
            "#X#",
        )
        .define('A', Material.SOUL_BLAZE_ROD.get())
        .define('X', Items.IRON_BOOTS)
        .define('#', Items.GHAST_TEAR)
        .unlockedBy(Material.SOUL_BLAZE_ROD.get())
        .build()

    private val RECIPE_RUPERT_CHESTPLATE = ShapedRecipeConfig.Builder("bedrock/rupert_chestplate")
        .category(RecipeCategory.COMBAT)
        .result(Armor.RUPERT_CHESTPLATE.get())
        .pattern(
            " A ",
            "#X#",
        )
        .define('A', Material.SOUL_BLAZE_ROD.get())
        .define('X', Items.IRON_CHESTPLATE)
        .define('#', Items.GHAST_TEAR)
        .unlockedBy(Material.SOUL_BLAZE_ROD.get())
        .build()

    private val RECIPE_RUPERT_HELMET = ShapedRecipeConfig.Builder("bedrock/rupert_helmet")
        .category(RecipeCategory.COMBAT)
        .result(Armor.RUPERT_HELMET.get())
        .pattern(
            " A ",
            "#X#",
        )
        .define('A', Material.SOUL_BLAZE_ROD.get())
        .define('X', Items.IRON_HELMET)
        .define('#', Items.GHAST_TEAR)
        .unlockedBy(Material.SOUL_BLAZE_ROD.get())
        .build()

    private val RECIPE_RUPERT_LEGGINGS = ShapedRecipeConfig.Builder("bedrock/rupert_leggings")
        .category(RecipeCategory.COMBAT)
        .result(Armor.RUPERT_LEGGINGS.get())
        .pattern(
            " A ",
            "#X#",
        )
        .define('A', Material.SOUL_BLAZE_ROD.get())
        .define('X', Items.IRON_LEGGINGS)
        .define('#', Items.GHAST_TEAR)
        .unlockedBy(Material.SOUL_BLAZE_ROD.get())
        .build()

    private val RECIPE_SHULKER_HELMET = ShapedRecipeConfig.Builder("bedrock/shulker_helmet")
        .category(RecipeCategory.COMBAT)
        .result(Armor.SHULKER_HELMET.get())
        .pattern(
            "XXX",
            "A A",
        )
        .define('X', Items.SHULKER_SHELL)
        .define('A', Material.HEMP_ROPE.get())
        .unlockedBy(Items.SHULKER_SHELL)
        .build()

    private val RECIPE_STEEL_BOOTS = ShapedRecipeConfig.Builder("bedrock/steel_boots")
        .category(RecipeCategory.COMBAT)
        .result(Armor.STEEL_BOOTS.get())
        .pattern(
            "X X",
            "X X",
        )
        .define('X', Material.STEEL_INGOT.get())
        .unlockedBy(Material.STEEL_INGOT.get())
        .build()

    private val RECIPE_STEEL_CHESTPLATE = ShapedRecipeConfig.Builder("bedrock/steel_chestplate")
        .category(RecipeCategory.COMBAT)
        .result(Armor.STEEL_CHESTPLATE.get())
        .pattern(
            "X X",
            "XXX",
            "XXX",
        )
        .define('X', Material.STEEL_INGOT.get())
        .unlockedBy(Material.STEEL_INGOT.get())
        .build()

    private val RECIPE_STEEL_HELMET = ShapedRecipeConfig.Builder("bedrock/steel_helmet")
        .category(RecipeCategory.COMBAT)
        .result(Armor.STEEL_HELMET.get())
        .pattern(
            "XXX",
            "X X",
        )
        .define('X', Material.STEEL_INGOT.get())
        .unlockedBy(Material.STEEL_INGOT.get())
        .build()

    private val RECIPE_STEEL_LEGGINGS = ShapedRecipeConfig.Builder("bedrock/steel_leggings")
        .category(RecipeCategory.COMBAT)
        .result(Armor.STEEL_LEGGINGS.get())
        .pattern(
            "XXX",
            "X X",
            "X X",
        )
        .define('X', Material.STEEL_INGOT.get())
        .unlockedBy(Material.STEEL_INGOT.get())
        .build()

    private val RECIPE_STONE_BOOTS = ShapedRecipeConfig.Builder("bedrock/stone_boots")
        .category(RecipeCategory.COMBAT)
        .result(Armor.STONE_BOOTS.get())
        .pattern(
            "X X",
            "X X",
        )
        .define('X', Items.STONE)
        .unlockedBy(Items.STONE)
        .build()

    private val RECIPE_STONE_CHESTPLATE = ShapedRecipeConfig.Builder("bedrock/stone_chestplate")
        .category(RecipeCategory.COMBAT)
        .result(Armor.STONE_CHESTPLATE.get())
        .pattern(
            "X X",
            "XXX",
            "XXX",
        )
        .define('X', Items.STONE)
        .unlockedBy(Items.STONE)
        .build()

    private val RECIPE_STONE_HELMET = ShapedRecipeConfig.Builder("bedrock/stone_helmet")
        .category(RecipeCategory.COMBAT)
        .result(Armor.STONE_HELMET.get())
        .pattern(
            "XXX",
            "X X",
        )
        .define('X', Items.STONE)
        .unlockedBy(Items.STONE)
        .build()

    private val RECIPE_STONE_LEGGINGS = ShapedRecipeConfig.Builder("bedrock/stone_leggings")
        .category(RecipeCategory.COMBAT)
        .result(Armor.STONE_LEGGINGS.get())
        .pattern(
            "XXX",
            "X X",
            "X X",
        )
        .define('X', Items.STONE)
        .unlockedBy(Items.STONE)
        .build()

    private val RECIPE_TURTLE_BOOTS = ShapedRecipeConfig.Builder("bedrock/turtle_boots")
        .category(RecipeCategory.COMBAT)
        .result(Armor.TURTLE_BOOTS.get())
        .pattern(
            "X X",
            "X X",
        )
        .define('X', Items.TURTLE_SCUTE)
        .unlockedBy(Items.TURTLE_SCUTE)
        .build()

    private val RECIPE_TURTLE_CHESTPLATE = ShapedRecipeConfig.Builder("bedrock/turtle_chestplate")
        .category(RecipeCategory.COMBAT)
        .result(Armor.TURTLE_CHESTPLATE.get())
        .pattern(
            "X X",
            "XXX",
            "XXX",
        )
        .define('X', Items.TURTLE_SCUTE)
        .unlockedBy(Items.TURTLE_SCUTE)
        .build()

    private val RECIPE_TURTLE_LEGGINGS = ShapedRecipeConfig.Builder("bedrock/turtle_leggings")
        .category(RecipeCategory.COMBAT)
        .result(Armor.TURTLE_LEGGINGS.get())
        .pattern(
            "XXX",
            "X X",
            "X X",
        )
        .define('X', Items.TURTLE_SCUTE)
        .unlockedBy(Items.TURTLE_SCUTE)
        .build()

    private val RECIPE_WOOD_BOOTS = ShapedRecipeConfig.Builder("bedrock/wood_boots")
        .category(RecipeCategory.COMBAT)
        .result(Armor.WOOD_BOOTS.get())
        .pattern(
            "X X",
            "A A",
        )
        .define('X', ItemTags.LOGS)
        .define('A', Material.EYE_OF_NATURE.get())
        .unlockedBy(ItemTags.LOGS)
        .build()

    private val RECIPE_WOOD_CHESTPLATE = ShapedRecipeConfig.Builder("bedrock/wood_chestplate")
        .category(RecipeCategory.COMBAT)
        .result(Armor.WOOD_CHESTPLATE.get())
        .pattern(
            "X X",
            "XAX",
            "BAB",
        )
        .define('X', ItemTags.LOGS)
        .define('A', Material.EYE_OF_NATURE.get())
        .define('B', Items.VINE)
        .unlockedBy(ItemTags.LOGS)
        .build()

    private val RECIPE_WOOD_HELMET = ShapedRecipeConfig.Builder("bedrock/wood_helmet")
        .category(RecipeCategory.COMBAT)
        .result(Armor.WOOD_HELMET.get())
        .pattern(
            "AXA",
            "B B",
        )
        .define('X', ItemTags.LOGS)
        .define('A', Material.EYE_OF_NATURE.get())
        .define('B', Items.VINE)
        .unlockedBy(ItemTags.LOGS)
        .build()

    private val RECIPE_WOOD_LEGGINGS = ShapedRecipeConfig.Builder("bedrock/wood_leggings")
        .category(RecipeCategory.COMBAT)
        .result(Armor.WOOD_LEGGINGS.get())
        .pattern(
            "XXX",
            "A A",
            "B B",
        )
        .define('X', ItemTags.LOGS)
        .define('A', Material.EYE_OF_NATURE.get())
        .define('B', Items.VINE)
        .unlockedBy(ItemTags.LOGS)
        .build()

    fun build(context: RecipeContext) {
        RecipeDsl.save(context, RECIPE_AMETHYST_BOOTS)
        RecipeDsl.save(context, RECIPE_AMETHYST_CHESTPLATE)
        RecipeDsl.save(context, RECIPE_AMETHYST_HELMET)
        RecipeDsl.save(context, RECIPE_AMETHYST_LEGGINGS)
        RecipeDsl.save(context, RECIPE_CRYING_BOOTS)
        RecipeDsl.save(context, RECIPE_CRYING_CHESTPLATE)
        RecipeDsl.save(context, RECIPE_CRYING_HELMET)
        RecipeDsl.save(context, RECIPE_CRYING_LEGGINGS)
        RecipeDsl.save(context, RECIPE_DIRT_BOOTS)
        RecipeDsl.save(context, RECIPE_DIRT_CHESTPLATE)
        RecipeDsl.save(context, RECIPE_DIRT_HELMET)
        RecipeDsl.save(context, RECIPE_DIRT_LEGGINGS)
        RecipeDsl.save(context, RECIPE_EMERALD_BOOTS)
        RecipeDsl.save(context, RECIPE_EMERALD_CHESTPLATE)
        RecipeDsl.save(context, RECIPE_EMERALD_HELMET)
        RecipeDsl.save(context, RECIPE_EMERALD_LEGGINGS)
        RecipeDsl.save(context, RECIPE_EVERLASTING_WINTER_BOOTS)
        RecipeDsl.save(context, RECIPE_EVERLASTING_WINTER_CHESTPLATE)
        RecipeDsl.save(context, RECIPE_EVERLASTING_WINTER_HELMET)
        RecipeDsl.save(context, RECIPE_EVERLASTING_WINTER_LEGGINGS)
        RecipeDsl.save(context, RECIPE_FROZEN_BOOTS)
        RecipeDsl.save(context, RECIPE_FROZEN_CHESTPLATE)
        RecipeDsl.save(context, RECIPE_FROZEN_HELMET)
        RecipeDsl.save(context, RECIPE_FROZEN_LEGGINGS)
        RecipeDsl.save(context, RECIPE_LAVA_BOOTS)
        RecipeDsl.save(context, RECIPE_LAVA_CHESTPLATE)
        RecipeDsl.save(context, RECIPE_LAVA_HELMET)
        RecipeDsl.save(context, RECIPE_LAVA_LEGGINGS)
        RecipeDsl.save(context, RECIPE_RUPERT_BOOTS)
        RecipeDsl.save(context, RECIPE_RUPERT_CHESTPLATE)
        RecipeDsl.save(context, RECIPE_RUPERT_HELMET)
        RecipeDsl.save(context, RECIPE_RUPERT_LEGGINGS)
        RecipeDsl.save(context, RECIPE_SHULKER_HELMET)
        RecipeDsl.save(context, RECIPE_STEEL_BOOTS)
        RecipeDsl.save(context, RECIPE_STEEL_CHESTPLATE)
        RecipeDsl.save(context, RECIPE_STEEL_HELMET)
        RecipeDsl.save(context, RECIPE_STEEL_LEGGINGS)
        RecipeDsl.save(context, RECIPE_STONE_BOOTS)
        RecipeDsl.save(context, RECIPE_STONE_CHESTPLATE)
        RecipeDsl.save(context, RECIPE_STONE_HELMET)
        RecipeDsl.save(context, RECIPE_STONE_LEGGINGS)
        RecipeDsl.save(context, RECIPE_TURTLE_BOOTS)
        RecipeDsl.save(context, RECIPE_TURTLE_CHESTPLATE)
        RecipeDsl.save(context, RECIPE_TURTLE_LEGGINGS)
        RecipeDsl.save(context, RECIPE_WOOD_BOOTS)
        RecipeDsl.save(context, RECIPE_WOOD_CHESTPLATE)
        RecipeDsl.save(context, RECIPE_WOOD_HELMET)
        RecipeDsl.save(context, RECIPE_WOOD_LEGGINGS)
    }
}
