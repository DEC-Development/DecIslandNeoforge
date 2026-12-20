package com.dec.decisland.datagen.RecipeProvider.recipe

import com.dec.decisland.datagen.RecipeProvider.RecipeContext
import com.dec.decisland.datagen.RecipeProvider.RecipeDsl
import com.dec.decisland.datagen.RecipeProvider.ShapedRecipeConfig
import com.dec.decisland.item.ModItems
import com.dec.decisland.item.category.Accessory
import com.dec.decisland.item.category.Crop
import com.dec.decisland.item.category.Food
import com.dec.decisland.item.category.Material
import com.dec.decisland.item.category.Weapon
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.tags.ItemTags
import net.minecraft.world.item.Items

/** Accessory recipes imported from the Bedrock behavior pack. */
object AccessoryRecipes {
    private val RECIPE_ARCHER_BULLET_BAG = ShapedRecipeConfig.Builder("bedrock/archer_bullet_bag")
        .category(RecipeCategory.MISC)
        .result(Accessory.ARCHER_BULLET_BAG.get())
        .pattern(
            "CXC",
            "#B#",
            "DXD",
        )
        .define('C', Material.ENDER_CORE.get())
        .define('D', Material.SOUL_BLAZE_ROD.get())
        .define('#', Material.GHOST_INGOT.get())
        .define('X', Material.ICE_HEART.get())
        .define('B', Accessory.LAVA_BULLET_BAG.get())
        .unlockedBy(Material.ENDER_CORE.get())
        .build()

    private val RECIPE_ARCHER_STONES_BAG = ShapedRecipeConfig.Builder("bedrock/archer_stones_bag")
        .category(RecipeCategory.MISC)
        .result(Accessory.ARCHER_STONES_BAG.get())
        .pattern(
            " X ",
            "#B#",
            " X ",
        )
        .define('#', Material.GHOST_INGOT.get())
        .define('X', Material.ICE_HEART.get())
        .define('B', Accessory.STONES_BAG.get())
        .unlockedBy(Material.GHOST_INGOT.get())
        .build()

    private val RECIPE_BLOOD_BULLET_BAG = ShapedRecipeConfig.Builder("bedrock/blood_bullet_bag")
        .category(RecipeCategory.MISC)
        .result(Accessory.BLOOD_BULLET_BAG.get())
        .pattern(
            "CXC",
            "#B#",
            "CXC",
        )
        .define('C', Food.INTESTINE.get())
        .define('#', Material.HEALTH_NUGGET.get())
        .define('X', Food.ZOMBIE_BRAIN.get())
        .define('B', Accessory.BULLET_BAG.get())
        .unlockedBy(Food.INTESTINE.get())
        .build()

    private val RECIPE_BULLET_BAG = ShapedRecipeConfig.Builder("bedrock/bullet_bag")
        .category(RecipeCategory.MISC)
        .result(Accessory.BULLET_BAG.get())
        .pattern(
            " A ",
            "X#X",
            "XXX",
        )
        .define('#', Weapon.FLINTLOCK_BULLET.get())
        .define('X', Items.LEATHER)
        .define('A', Material.HEMP_ROPE.get())
        .unlockedBy(Weapon.FLINTLOCK_BULLET.get())
        .build()

    private val RECIPE_DIAMOND_RING = ShapedRecipeConfig.Builder("bedrock/diamond_ring")
        .category(RecipeCategory.MISC)
        .result(Accessory.DIAMOND_RING.get())
        .pattern(
            " X ",
            "# #",
            " # ",
        )
        .define('#', Items.IRON_INGOT)
        .define('X', Items.DIAMOND)
        .unlockedBy(Items.IRON_INGOT)
        .build()

    private val RECIPE_EMERALD_RING = ShapedRecipeConfig.Builder("bedrock/emerald_ring")
        .category(RecipeCategory.MISC)
        .result(Accessory.EMERALD_RING.get())
        .pattern(
            " X ",
            "# #",
            " # ",
        )
        .define('#', Items.IRON_INGOT)
        .define('X', Items.EMERALD)
        .unlockedBy(Items.IRON_INGOT)
        .build()

    private val RECIPE_ENDER_RING = ShapedRecipeConfig.Builder("bedrock/ender_ring")
        .category(RecipeCategory.MISC)
        .result(Accessory.ENDER_RING.get())
        .pattern(
            "AXA",
            "#C#",
            "A#A",
        )
        .define('#', Material.ENDER_BONE.get())
        .define('X', Material.ENDER_CORE.get())
        .define('A', Material.ENDER_POWDER.get())
        .define('C', Material.ENDER_BREATH.get())
        .unlockedBy(Material.ENDER_BONE.get())
        .build()

    private val RECIPE_FIRE_HEART = ShapedRecipeConfig.Builder("bedrock/fire_heart")
        .category(RecipeCategory.MISC)
        .result(Accessory.FIRE_HEART.get())
        .pattern(
            "B#B",
            "#X#",
            "C#C",
        )
        .define('#', Items.GOLD_INGOT)
        .define('B', Items.NETHERITE_INGOT)
        .define('C', Material.LAVA_INGOT.get())
        .define('X', Material.HEALTH_STONE.get())
        .unlockedBy(Items.GOLD_INGOT)
        .build()

    private val RECIPE_FIRE_RING = ShapedRecipeConfig.Builder("bedrock/fire_ring")
        .category(RecipeCategory.MISC)
        .result(Accessory.FIRE_RING.get())
        .pattern(
            "CBC",
            "#X#",
            "ADA",
        )
        .define('#', Items.GOLD_INGOT)
        .define('B', Items.NETHERITE_INGOT)
        .define('C', Material.LAVA_INGOT.get())
        .define('X', Accessory.HEART_RING.get())
        .define('A', Items.MAGMA_CREAM)
        .define('D', Items.MAGMA_BLOCK)
        .unlockedBy(Items.GOLD_INGOT)
        .build()

    private val RECIPE_FIRE_TOTEM = ShapedRecipeConfig.Builder("bedrock/fire_totem")
        .category(RecipeCategory.MISC)
        .result(Accessory.FIRE_TOTEM.get())
        .pattern(
            "B#B",
            "AXA",
            "C#C",
        )
        .define('#', Items.GOLD_INGOT)
        .define('B', Items.BLAZE_ROD)
        .define('C', Items.MAGMA_CREAM)
        .define('A', Items.WITHER_SKELETON_SKULL)
        .define('X', Material.EMPTY_TOTEM.get())
        .unlockedBy(Items.GOLD_INGOT)
        .build()

    private val RECIPE_HEART_RING = ShapedRecipeConfig.Builder("bedrock/heart_ring")
        .category(RecipeCategory.MISC)
        .result(Accessory.HEART_RING.get())
        .pattern(
            " A ",
            "#X#",
            " # ",
        )
        .define('#', Material.HEALTH_NUGGET.get())
        .define('A', Material.HEALTH_STONE.get())
        .define('X', Accessory.GOLD_RING.get())
        .unlockedBy(Material.HEALTH_NUGGET.get())
        .build()

    private val RECIPE_HERB_BAG = ShapedRecipeConfig.Builder("bedrock/herb_bag")
        .category(RecipeCategory.MISC)
        .result(Accessory.HERB_BAG.get())
        .pattern(
            " A ",
            "BCD",
            "XXX",
        )
        .define('X', Items.LEATHER)
        .define('A', Material.HEMP_ROPE.get())
        .define('B', ModItems.BIZARRE_CHILLI.get())
        .define('C', Crop.EXPERIENCE_FLOWER_SEEDS.get())
        .define('D', Items.NETHER_WART)
        .unlockedBy(Items.LEATHER)
        .build()

    private val RECIPE_LAVA_BULLET_BAG = ShapedRecipeConfig.Builder("bedrock/lava_bullet_bag")
        .category(RecipeCategory.MISC)
        .result(Accessory.LAVA_BULLET_BAG.get())
        .pattern(
            "CXC",
            "#B#",
            "DXD",
        )
        .define('C', Items.MAGMA_BLOCK)
        .define('D', Items.BLAZE_ROD)
        .define('#', Material.LAVA_INGOT.get())
        .define('X', Items.LAVA_BUCKET)
        .define('B', Accessory.HUNTER_BULLET_BAG.get())
        .unlockedBy(Items.MAGMA_BLOCK)
        .build()

    private val RECIPE_OCEAN_TOTEM = ShapedRecipeConfig.Builder("bedrock/ocean_totem")
        .category(RecipeCategory.MISC)
        .result(Accessory.OCEAN_TOTEM.get())
        .pattern(
            "B#B",
            "AXA",
            "C#C",
        )
        .define('#', Items.DIAMOND)
        .define('B', Items.NAUTILUS_SHELL)
        .define('C', Items.SPONGE)
        .define('A', Items.HEART_OF_THE_SEA)
        .define('X', Material.EMPTY_TOTEM.get())
        .unlockedBy(Items.DIAMOND)
        .build()

    private val RECIPE_TEAR_FROM_DREAM = ShapedRecipeConfig.Builder("bedrock/tear_from_dream")
        .category(RecipeCategory.MISC)
        .result(Accessory.TEAR_FROM_DREAM.get())
        .pattern(
            " A ",
            "CXC",
            " B ",
        )
        .define('X', Items.GHAST_TEAR)
        .define('A', Material.GHOST_INGOT.get())
        .define('B', Material.ICE_HEART.get())
        .define('C', Material.SOUL.get())
        .unlockedBy(Items.GHAST_TEAR)
        .build()

    fun build(context: RecipeContext) {
        RecipeDsl.save(context, RECIPE_ARCHER_BULLET_BAG)
        RecipeDsl.save(context, RECIPE_ARCHER_STONES_BAG)
        RecipeDsl.save(context, RECIPE_BLOOD_BULLET_BAG)
        RecipeDsl.save(context, RECIPE_BULLET_BAG)
        RecipeDsl.save(context, RECIPE_DIAMOND_RING)
        RecipeDsl.save(context, RECIPE_EMERALD_RING)
        RecipeDsl.save(context, RECIPE_ENDER_RING)
        RecipeDsl.save(context, RECIPE_FIRE_HEART)
        RecipeDsl.save(context, RECIPE_FIRE_RING)
        RecipeDsl.save(context, RECIPE_FIRE_TOTEM)
        RecipeDsl.save(context, RECIPE_HEART_RING)
        RecipeDsl.save(context, RECIPE_HERB_BAG)
        RecipeDsl.save(context, RECIPE_LAVA_BULLET_BAG)
        RecipeDsl.save(context, RECIPE_OCEAN_TOTEM)
        RecipeDsl.save(context, RECIPE_TEAR_FROM_DREAM)
    }
}
