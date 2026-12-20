package com.dec.decisland.datagen.RecipeProvider.recipe

import com.dec.decisland.block.ModBlocks
import com.dec.decisland.datagen.RecipeProvider.CookingRecipeConfig
import com.dec.decisland.datagen.RecipeProvider.RecipeContext
import com.dec.decisland.datagen.RecipeProvider.RecipeDsl
import com.dec.decisland.datagen.RecipeProvider.RecipeIngredient
import com.dec.decisland.datagen.RecipeProvider.ShapedRecipeConfig
import com.dec.decisland.datagen.RecipeProvider.ShapelessRecipeConfig
import com.dec.decisland.item.ModItems
import com.dec.decisland.item.category.Fish
import com.dec.decisland.item.category.Food
import com.dec.decisland.item.category.Gift
import com.dec.decisland.item.category.Material
import com.dec.decisland.item.category.Weapon
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.tags.ItemTags
import net.minecraft.world.item.Items
import net.minecraft.world.level.ItemLike

object WeaponRecipes {
    private const val DAGGER_EXPERIENCE: Float = 0.1f
    private const val BATTLEAXE_EXPERIENCE: Float = 0.1f

    private val COPPER_SWORD_RECIPE = ShapedRecipeConfig.Builder("copper_sword")
        .category(RecipeCategory.COMBAT)
        .result(ModItems.COPPER_SWORD.get())
        .pattern(
            "C",
            "C",
            "S",
        )
        .define('C', Items.COPPER_INGOT)
        .define('S', Items.STICK)
        .unlockedBy(Items.COPPER_INGOT)
        .build()

    private fun daggerRecipe(
        name: String,
        result: ItemLike,
        material: RecipeIngredient,
        unlock: ItemLike,
    ): ShapedRecipeConfig = ShapedRecipeConfig.Builder(name)
        .category(RecipeCategory.COMBAT)
        .result(result)
        .pattern(
            "A",
            "X",
        )
        .define('A', material)
        .define('X', Items.STICK)
        .unlockedBy(unlock)
        .build()

    private fun daggerNuggetRecipes(
        name: String,
        dagger: ItemLike,
        nugget: ItemLike,
    ): List<CookingRecipeConfig> = listOf(
        CookingRecipeConfig.Builder("furnace_$name")
            .category(RecipeCategory.MISC)
            .type(CookingRecipeConfig.Type.SMELTING)
            .ingredient(dagger)
            .result(nugget)
            .experience(DAGGER_EXPERIENCE)
            .cookingTime(200)
            .unlockedBy(dagger)
            .build(),
        CookingRecipeConfig.Builder("blast_furnace_$name")
            .category(RecipeCategory.MISC)
            .type(CookingRecipeConfig.Type.BLASTING)
            .ingredient(dagger)
            .result(nugget)
            .experience(DAGGER_EXPERIENCE)
            .cookingTime(100)
            .unlockedBy(dagger)
            .build(),
    )

    private fun battleaxeRecycleRecipes(
        name: String,
        battleaxe: ItemLike,
        ingot: ItemLike,
    ): List<CookingRecipeConfig> = listOf(
        CookingRecipeConfig.Builder("furnace_$name")
            .category(RecipeCategory.MISC)
            .type(CookingRecipeConfig.Type.SMELTING)
            .ingredient(battleaxe)
            .result(ingot)
            .experience(BATTLEAXE_EXPERIENCE)
            .cookingTime(200)
            .unlockedBy(battleaxe)
            .build(),
        CookingRecipeConfig.Builder("blast_furnace_$name")
            .category(RecipeCategory.MISC)
            .type(CookingRecipeConfig.Type.BLASTING)
            .ingredient(battleaxe)
            .result(ingot)
            .experience(BATTLEAXE_EXPERIENCE)
            .cookingTime(100)
            .unlockedBy(battleaxe)
            .build(),
    )

    private val RECIPE_ABSOLUTE_ZERO = ShapedRecipeConfig.Builder("bedrock/absolute_zero")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.ABSOLUTE_ZERO.get())
        .pattern(
            "XAX",
            "A#A",
            "XAX",
        )
        .define('#', Weapon.BLIZZARD_SWORD.get())
        .define('A', ModBlocks.ANCIENT_ICE.get().asItem())
        .define('X', Material.ICE_HEART.get())
        .unlockedBy(Weapon.BLIZZARD_SWORD.get())
        .build()

    private val RECIPE_AMETHYST_DART = ShapedRecipeConfig.Builder("bedrock/amethyst_dart")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.AMETHYST_DART.get())
        .count(16)
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', Items.IRON_NUGGET)
        .define('A', Items.AMETHYST_SHARD)
        .unlockedBy(Items.IRON_NUGGET)
        .build()

    private val RECIPE_AMETHYST_RAY_STAFF = ShapedRecipeConfig.Builder("bedrock/amethyst_ray_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.AMETHYST_RAY_STAFF.get())
        .pattern(
            " BB",
            " AB",
            "#  ",
        )
        .define('A', Weapon.IRON_STAFF.get())
        .define('#', Material.IRON_STICK.get())
        .define('B', Items.AMETHYST_SHARD)
        .unlockedBy(Weapon.IRON_STAFF.get())
        .build()

    private val RECIPE_AMETHYST_SWORD = ShapedRecipeConfig.Builder("bedrock/amethyst_sword")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.AMETHYST_SWORD.get())
        .pattern(
            "X",
            "X",
            "#",
        )
        .define('#', Items.STICK)
        .define('X', Items.AMETHYST_SHARD)
        .unlockedBy(Items.STICK)
        .build()

    private val RECIPE_ANGEL_PURIFICATION = ShapedRecipeConfig.Builder("bedrock/angel_purification")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.ANGEL_PURIFICATION.get())
        .pattern(
            "AXA",
            "A#A",
            "B#B",
        )
        .define('#', Material.IRON_STICK.get())
        .define('X', Material.PURE_INGOT.get())
        .define('A', Items.GLOW_BERRIES)
        .define('B', Items.VINE)
        .unlockedBy(Material.IRON_STICK.get())
        .build()

    private val RECIPE_BAMBOO_YATAGHAN = ShapedRecipeConfig.Builder("bedrock/bamboo_yataghan")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.BAMBOO_YATAGHAN.get())
        .pattern(
            "X",
            "X",
            "A",
        )
        .define('X', Items.BAMBOO)
        .define('A', Items.STICK)
        .unlockedBy(Items.BAMBOO)
        .build()

    private val RECIPE_BLAZE_STAFF = ShapedRecipeConfig.Builder("bedrock/blaze_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.BLAZE_STAFF.get())
        .pattern(
            "AA#",
            "AXA",
            "XAA",
        )
        .define('#', Items.MAGMA_CREAM)
        .define('A', Items.BLAZE_POWDER)
        .define('X', Items.BLAZE_ROD)
        .unlockedBy(Items.MAGMA_CREAM)
        .build()

    private val RECIPE_BLIZZARD_STAFF = ShapedRecipeConfig.Builder("bedrock/blizzard_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.BLIZZARD_STAFF.get())
        .pattern(
            " BX",
            " AB",
            "#  ",
        )
        .define('A', Weapon.FROZEN_RAY_STAFF.get())
        .define('#', Material.ICE_ROD.get())
        .define('X', Items.DIAMOND_BLOCK)
        .define('B', Material.ICE_HEART.get())
        .unlockedBy(Weapon.FROZEN_RAY_STAFF.get())
        .build()

    private val RECIPE_BLIZZARD_SWORD = ShapedRecipeConfig.Builder("bedrock/blizzard_sword")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.BLIZZARD_SWORD.get())
        .pattern(
            "XAX",
            "A#A",
            "XAX",
        )
        .define('#', Weapon.ICE_SWORD.get())
        .define('A', Material.ICE_INGOT.get())
        .define('X', Items.DIAMOND)
        .unlockedBy(Weapon.ICE_SWORD.get())
        .build()

    private val RECIPE_BLOOD_MARE = ShapedRecipeConfig.Builder("bedrock/blood_mare")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.BLOOD_MARE.get())
        .pattern(
            "XXX",
            "XAX",
            "XXX",
        )
        .define('X', Material.HEALTH_STONE.get())
        .define('A', Weapon.THE_BLADE.get())
        .unlockedBy(Material.HEALTH_STONE.get())
        .build()

    private val RECIPE_BLOOD_SICKLE = ShapedRecipeConfig.Builder("bedrock/blood_sickle")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.BLOOD_SICKLE.get())
        .pattern(
            "  A",
            " XA",
            "X A",
        )
        .define('X', Material.IRON_STICK.get())
        .define('A', Material.HEALTH_STONE.get())
        .unlockedBy(Material.IRON_STICK.get())
        .build()

    private val RECIPE_CACTUS_SWORD = ShapedRecipeConfig.Builder("bedrock/cactus_sword")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.CACTUS_SWORD.get())
        .pattern(
            "A",
            "A",
            "X",
        )
        .define('X', Items.STICK)
        .define('A', Items.CACTUS)
        .unlockedBy(Items.STICK)
        .build()

    private val RECIPE_CATAPULT = ShapedRecipeConfig.Builder("bedrock/catapult")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.CATAPULT.get())
        .pattern(
            "XAX",
            " X ",
            " X ",
        )
        .define('X', ItemTags.LOGS)
        .define('A', Material.HEMP_ROPE.get())
        .unlockedBy(ItemTags.LOGS)
        .build()

    private val RECIPE_CHICKEN_STAFF = ShapedRecipeConfig.Builder("bedrock/chicken_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.CHICKEN_STAFF.get())
        .pattern(
            "  X",
            " # ",
            "#  ",
        )
        .define('#', Items.BAMBOO)
        .define('X', Items.EGG)
        .unlockedBy(Items.BAMBOO)
        .build()

    private val RECIPE_COPPER_DART = ShapedRecipeConfig.Builder("bedrock/copper_dart")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.COPPER_DART.get())
        .count(16)
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', ModItems.COPPER_NUGGET.get())
        .define('A', Items.COPPER_INGOT)
        .unlockedBy(ModItems.COPPER_NUGGET.get())
        .build()

    private val RECIPE_COPPER_SICKLE = ShapedRecipeConfig.Builder("bedrock/copper_sickle")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.COPPER_SICKLE.get())
        .pattern(
            "  X",
            " #X",
            "# X",
        )
        .define('#', Material.IRON_STICK.get())
        .define('X', Items.COPPER_INGOT)
        .unlockedBy(Material.IRON_STICK.get())
        .build()

    private val RECIPE_CORAL_DART = ShapedRecipeConfig.Builder("bedrock/coral_dart")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.CORAL_DART.get())
        .count(16)
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', Items.IRON_NUGGET)
        .define('A', Material.CORAL_INGOT.get())
        .unlockedBy(Items.IRON_NUGGET)
        .build()

    private val RECIPE_CORAL_SWORD = ShapedRecipeConfig.Builder("bedrock/coral_sword")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.CORAL_SWORD.get())
        .pattern(
            "X",
            "X",
            "#",
        )
        .define('#', Items.STICK)
        .define('X', Weapon.SHARP_CORAL.get())
        .unlockedBy(Items.STICK)
        .build()

    private val RECIPE_DESTROY_STAFF = ShapedRecipeConfig.Builder("bedrock/destroy_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.DESTROY_STAFF.get())
        .pattern(
            " X ",
            "ABA",
            "C#C",
        )
        .define('#', Material.IRON_STICK.get())
        .define('X', Items.DIAMOND_SHOVEL)
        .define('A', Items.OBSIDIAN)
        .define('B', Items.DIAMOND_PICKAXE)
        .define('C', Items.COPPER_BLOCK)
        .unlockedBy(Material.IRON_STICK.get())
        .build()

    private val RECIPE_DIAMOND_DART = ShapedRecipeConfig.Builder("bedrock/diamond_dart")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.DIAMOND_DART.get())
        .count(16)
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', Material.DIAMOND_NUGGET.get())
        .define('A', Items.DIAMOND)
        .unlockedBy(Material.DIAMOND_NUGGET.get())
        .build()

    private val RECIPE_DIAMOND_SICKLE = ShapedRecipeConfig.Builder("bedrock/diamond_sickle")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.DIAMOND_SICKLE.get())
        .pattern(
            "  A",
            " XA",
            "X A",
        )
        .define('X', Material.IRON_STICK.get())
        .define('A', Items.DIAMOND)
        .unlockedBy(Material.IRON_STICK.get())
        .build()

    private val RECIPE_DIAMOND_STAFF = ShapedRecipeConfig.Builder("bedrock/diamond_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.DIAMOND_STAFF.get())
        .pattern(
            "  X",
            " # ",
            "#  ",
        )
        .define('#', Items.DIAMOND)
        .define('X', Material.STREAM_STONE.get())
        .unlockedBy(Items.DIAMOND)
        .build()

    private val RECIPE_EMERALD_DART = ShapedRecipeConfig.Builder("bedrock/emerald_dart")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.EMERALD_DART.get())
        .count(16)
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', Material.EMERALD_NUGGET.get())
        .define('A', Items.EMERALD)
        .unlockedBy(Material.EMERALD_NUGGET.get())
        .build()

    private val RECIPE_EMERALD_STAFF = ShapedRecipeConfig.Builder("bedrock/emerald_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.EMERALD_STAFF.get())
        .pattern(
            "  X",
            " # ",
            "#  ",
        )
        .define('#', Items.EMERALD)
        .define('X', Material.PURE_INGOT.get())
        .unlockedBy(Items.EMERALD)
        .build()

    private val RECIPE_EMERALD_SWORD = ShapedRecipeConfig.Builder("bedrock/emerald_sword")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.EMERALD_SWORD.get())
        .pattern(
            "A",
            "A",
            "X",
        )
        .define('X', Items.STICK)
        .define('A', Items.EMERALD)
        .unlockedBy(Items.STICK)
        .build()

    private val RECIPE_ENERGY_RAY_STAFF = ShapedRecipeConfig.Builder("bedrock/energy_ray_staff")
        .category(RecipeCategory.COMBAT)
        .result(ModItems.ENERGY_RAY_STAFF.get())
        .pattern(
            " BX",
            " AB",
            "#  ",
        )
        .define('A', Weapon.WOODEN_STAFF.get())
        .define('#', Items.STICK)
        .define('X', Items.COPPER_BLOCK)
        .define('B', Items.COPPER_INGOT)
        .unlockedBy(Weapon.WOODEN_STAFF.get())
        .build()

    private val RECIPE_EVERLASTING_WINTER_DART = ShapedRecipeConfig.Builder("bedrock/everlasting_winter_dart")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.EVERLASTING_WINTER_DART.get())
        .count(16)
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', Items.IRON_NUGGET)
        .define('A', Material.EVERLASTING_WINTER_INGOT.get())
        .unlockedBy(Items.IRON_NUGGET)
        .build()

    private val RECIPE_EVERLASTING_WINTER_FLINTLOCK = ShapedRecipeConfig.Builder("bedrock/everlasting_winter_flintlock")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.EVERLASTING_WINTER_FLINTLOCK.get())
        .pattern(
            " CX",
            "XAX",
            "B  ",
        )
        .define('X', Material.EVERLASTING_WINTER_INGOT.get())
        .define('B', Material.ICE_ROD.get())
        .define('A', Weapon.FLINTLOCK_PRO.get())
        .define('C', Material.ICE_HEART.get())
        .unlockedBy(Material.EVERLASTING_WINTER_INGOT.get())
        .build()

    private val RECIPE_EVERLASTING_WINTER_SICKLE = ShapedRecipeConfig.Builder("bedrock/everlasting_winter_sickle")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.EVERLASTING_WINTER_SICKLE.get())
        .pattern(
            " XX",
            " AX",
            "B X",
        )
        .define('B', Material.EVERLASTING_WINTER_STICK.get())
        .define('X', Material.EVERLASTING_WINTER_INGOT.get())
        .define('A', Weapon.DIAMOND_SICKLE.get())
        .unlockedBy(Material.EVERLASTING_WINTER_STICK.get())
        .build()

    private val RECIPE_EVERLASTING_WINTER_STAFF = ShapedRecipeConfig.Builder("bedrock/everlasting_winter_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.EVERLASTING_WINTER_STAFF.get())
        .pattern(
            "XXX",
            "XAX",
            "XXX",
        )
        .define('X', Material.EVERLASTING_WINTER_INGOT.get())
        .define('A', Weapon.FROZEN_RAY_STAFF.get())
        .unlockedBy(Material.EVERLASTING_WINTER_INGOT.get())
        .build()

    private val RECIPE_FLARE_MAGIC_BOOK = ShapedRecipeConfig.Builder("bedrock/flare_magic_book")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.FLARE_MAGIC_BOOK.get())
        .pattern(
            "XXX",
            " A ",
        )
        .define('X', Material.STAR_DEBRIS.get())
        .define('A', Items.BOOK)
        .unlockedBy(Material.STAR_DEBRIS.get())
        .build()

    private val RECIPE_FLINTLOCK = ShapedRecipeConfig.Builder("bedrock/flintlock")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.FLINTLOCK.get())
        .pattern(
            "  X",
            " X ",
            "#A ",
        )
        .define('#', Items.FLINT_AND_STEEL)
        .define('X', ItemTags.LOGS)
        .define('A', Items.IRON_INGOT)
        .unlockedBy(Items.FLINT_AND_STEEL)
        .build()

    private val RECIPE_FLINTLOCK_BULLET = ShapedRecipeConfig.Builder("bedrock/flintlock_bullet")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.FLINTLOCK_BULLET.get())
        .count(8)
        .pattern(
            "X",
            "#",
        )
        .define('#', Items.GUNPOWDER)
        .define('X', Items.IRON_INGOT)
        .unlockedBy(Items.GUNPOWDER)
        .build()

    private val RECIPE_FLINTLOCK_PRO = ShapedRecipeConfig.Builder("bedrock/flintlock_pro")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.FLINTLOCK_PRO.get())
        .pattern(
            " X ",
            "#BA",
            "## ",
        )
        .define('#', Material.STEEL_INGOT.get())
        .define('B', Weapon.FLINTLOCK.get())
        .define('X', Items.SPYGLASS)
        .define('A', ItemTags.LOGS)
        .unlockedBy(Material.STEEL_INGOT.get())
        .build()

    private val RECIPE_FROZEN_DART = ShapedRecipeConfig.Builder("bedrock/frozen_dart")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.FROZEN_DART.get())
        .count(16)
        .pattern(
            "XXX",
            "XAX",
            "XXX",
        )
        .define('X', Weapon.IRON_DART.get())
        .define('A', Material.ICE_BRICK.get())
        .unlockedBy(Weapon.IRON_DART.get())
        .build()

    private val RECIPE_FROZEN_RAY_STAFF = ShapedRecipeConfig.Builder("bedrock/frozen_ray_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.FROZEN_RAY_STAFF.get())
        .pattern(
            " BX",
            " AB",
            "#  ",
        )
        .define('A', ModItems.ENERGY_RAY_STAFF.get())
        .define('#', Material.ICE_ROD.get())
        .define('X', Material.ICE_HEART.get())
        .define('B', Material.ICE_INGOT.get())
        .unlockedBy(ModItems.ENERGY_RAY_STAFF.get())
        .build()

    private val RECIPE_FROZEN_STAFF = ShapedRecipeConfig.Builder("bedrock/frozen_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.FROZEN_STAFF.get())
        .pattern(
            "  X",
            " # ",
            "#  ",
        )
        .define('#', Material.ICE_ROD.get())
        .define('X', Items.BLUE_ICE)
        .unlockedBy(Material.ICE_ROD.get())
        .build()

    private val RECIPE_GAS_BOMB = ShapedRecipeConfig.Builder("bedrock/gas_bomb")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.GAS_BOMB.get())
        .count(4)
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', Weapon.SMOKE_BOMB.get())
        .define('A', Material.POISON_GLAND.get())
        .unlockedBy(Weapon.SMOKE_BOMB.get())
        .build()

    private val RECIPE_GHOST_DAGGER = ShapedRecipeConfig.Builder("bedrock/ghost_dagger")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.GHOST_DAGGER.get())
        .pattern(
            "A",
            "X",
        )
        .define('X', Material.ICE_ROD.get())
        .define('A', Material.GHOST_INGOT.get())
        .unlockedBy(Material.ICE_ROD.get())
        .build()

    private val RECIPE_GHOST_FLINTLOCK = ShapedRecipeConfig.Builder("bedrock/ghost_flintlock")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.GHOST_FLINTLOCK.get())
        .pattern(
            "  C",
            "ABA",
            "X  ",
        )
        .define('X', Material.ICE_ROD.get())
        .define('A', Material.GHOST_INGOT.get())
        .define('B', Weapon.FLINTLOCK_PRO.get())
        .define('C', Material.ICE_HEART.get())
        .unlockedBy(Material.ICE_ROD.get())
        .build()

    private val RECIPE_GHOST_SICKLE = ShapedRecipeConfig.Builder("bedrock/ghost_sickle")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.GHOST_SICKLE.get())
        .pattern(
            "  A",
            " XA",
            "X A",
        )
        .define('X', Material.ICE_ROD.get())
        .define('A', Material.GHOST_INGOT.get())
        .unlockedBy(Material.ICE_ROD.get())
        .build()

    private val RECIPE_GIANT_IVY = ShapedRecipeConfig.Builder("bedrock/giant_ivy")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.GIANT_IVY.get())
        .pattern(
            "AXA",
            "BCB",
            "B#B",
        )
        .define('#', Material.IRON_STICK.get())
        .define('X', Material.PURE_INGOT.get())
        .define('A', Items.GLOW_BERRIES)
        .define('B', Items.VINE)
        .define('C', Items.EMERALD)
        .unlockedBy(Material.IRON_STICK.get())
        .build()

    private val RECIPE_GOD_OF_DESTROY = ShapedRecipeConfig.Builder("bedrock/god_of_destroy")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.GOD_OF_DESTROY.get())
        .pattern(
            "AXA",
            "ABA",
            "C#C",
        )
        .define('#', Items.BLAZE_ROD)
        .define('X', Items.MAGMA_CREAM)
        .define('A', Material.ENDER_CORE.get())
        .define('B', Weapon.DESTROY_STAFF.get())
        .define('C', Items.DIAMOND_BLOCK)
        .unlockedBy(Items.BLAZE_ROD)
        .build()

    private val RECIPE_GOD_OF_SUN = ShapedRecipeConfig.Builder("bedrock/god_of_sun")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.GOD_OF_SUN.get())
        .pattern(
            " BX",
            " AB",
            "#  ",
        )
        .define('A', Items.GOLD_BLOCK)
        .define('#', Items.BLAZE_ROD)
        .define('X', Items.MAGMA_CREAM)
        .define('B', Material.LAVA_INGOT.get())
        .unlockedBy(Items.GOLD_BLOCK)
        .build()

    private val RECIPE_GOLD_DART = ShapedRecipeConfig.Builder("bedrock/gold_dart")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.GOLD_DART.get())
        .count(16)
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', Items.GOLD_NUGGET)
        .define('A', Items.GOLD_INGOT)
        .unlockedBy(Items.GOLD_NUGGET)
        .build()

    private val RECIPE_GOLD_SICKLE = ShapedRecipeConfig.Builder("bedrock/gold_sickle")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.GOLD_SICKLE.get())
        .pattern(
            "  A",
            " XA",
            "X A",
        )
        .define('X', Material.IRON_STICK.get())
        .define('A', Items.GOLD_INGOT)
        .unlockedBy(Material.IRON_STICK.get())
        .build()

    private val RECIPE_GOLDEN_DAGGER = ShapedRecipeConfig.Builder("bedrock/golden_dagger")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.GOLDEN_DAGGER.get())
        .pattern(
            "A",
            "X",
        )
        .define('X', Items.STICK)
        .define('A', Items.GOLD_INGOT)
        .unlockedBy(Items.STICK)
        .build()

    private val RECIPE_GOLDEN_STAFF = ShapedRecipeConfig.Builder("bedrock/golden_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.GOLDEN_STAFF.get())
        .pattern(
            "  X",
            " # ",
            "#  ",
        )
        .define('#', Items.GOLD_INGOT)
        .define('X', Material.SUN_STONE.get())
        .unlockedBy(Items.GOLD_INGOT)
        .build()

    private val RECIPE_HARD_LOLLIPOP = ShapedRecipeConfig.Builder("bedrock/hard_lollipop")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.HARD_LOLLIPOP.get())
        .pattern(
            "#",
            "X",
        )
        .define('#', Items.OBSIDIAN)
        .define('X', Weapon.LOLLIPOP.get())
        .unlockedBy(Items.OBSIDIAN)
        .build()

    private val RECIPE_ICE_SWORD = ShapedRecipeConfig.Builder("bedrock/ice_sword")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.ICE_SWORD.get())
        .pattern(
            "BXB",
            "BXB",
            "A#A",
        )
        .define('#', Material.ICE_ROD.get())
        .define('X', Material.ICE_INGOT.get())
        .define('A', Items.ICE)
        .define('B', Items.SNOW)
        .unlockedBy(Material.ICE_ROD.get())
        .build()

    private val RECIPE_IRON_DART = ShapedRecipeConfig.Builder("bedrock/iron_dart")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.IRON_DART.get())
        .count(16)
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', Items.IRON_NUGGET)
        .define('A', Items.IRON_INGOT)
        .unlockedBy(Items.IRON_NUGGET)
        .build()

    private val RECIPE_IRON_SICKLE = ShapedRecipeConfig.Builder("bedrock/iron_sickle")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.IRON_SICKLE.get())
        .pattern(
            "  A",
            " XA",
            "X A",
        )
        .define('X', Material.IRON_STICK.get())
        .define('A', Items.IRON_INGOT)
        .unlockedBy(Material.IRON_STICK.get())
        .build()

    private val RECIPE_IRON_STAFF = ShapedRecipeConfig.Builder("bedrock/iron_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.IRON_STAFF.get())
        .pattern(
            "  X",
            " # ",
            "#  ",
        )
        .define('#', Material.IRON_STICK.get())
        .define('X', Items.AMETHYST_SHARD)
        .unlockedBy(Material.IRON_STICK.get())
        .build()

    private val RECIPE_JELLYFISH_STAFF = ShapedRecipeConfig.Builder("bedrock/jellyfish_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.JELLYFISH_STAFF.get())
        .pattern(
            "  X",
            " # ",
            "#  ",
        )
        .define('#', Items.LAPIS_LAZULI)
        .define('X', Fish.BLUE_JELLYFISH.get())
        .unlockedBy(Items.LAPIS_LAZULI)
        .build()

    private val RECIPE_LAPIS_MAGIC_BOOK = ShapedRecipeConfig.Builder("bedrock/lapis_magic_book")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.LAPIS_MAGIC_BOOK.get())
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', Material.MAGIC_POWDER.get())
        .define('X', Gift.UNKNOW_BOOK.get())
        .unlockedBy(Material.MAGIC_POWDER.get())
        .build()

    private val RECIPE_LAPIS_STAFF = ShapedRecipeConfig.Builder("bedrock/lapis_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.LAPIS_STAFF.get())
        .pattern(
            "  X",
            " # ",
            "#  ",
        )
        .define('#', Items.LAPIS_LAZULI)
        .define('X', Items.LAPIS_BLOCK)
        .unlockedBy(Items.LAPIS_LAZULI)
        .build()

    private val RECIPE_LAPIS_SWORD = ShapedRecipeConfig.Builder("bedrock/lapis_sword")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.LAPIS_SWORD.get())
        .pattern(
            "A",
            "A",
            "X",
        )
        .define('X', Items.STICK)
        .define('A', Items.LAPIS_LAZULI)
        .unlockedBy(Items.STICK)
        .build()

    private val RECIPE_LAVA_DART = ShapedRecipeConfig.Builder("bedrock/lava_dart")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.LAVA_DART.get())
        .count(16)
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', Material.LAVA_NUGGET.get())
        .define('A', Material.LAVA_INGOT.get())
        .unlockedBy(Material.LAVA_NUGGET.get())
        .build()

    private val RECIPE_LAVA_FLINTLOCK = ShapedRecipeConfig.Builder("bedrock/lava_flintlock")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.LAVA_FLINTLOCK.get())
        .pattern(
            "CCA",
            "X#X",
            "BCA",
        )
        .define('#', Weapon.FLINTLOCK_PRO.get())
        .define('X', Material.LAVA_INGOT.get())
        .define('A', Items.LAVA_BUCKET)
        .define('B', Items.MAGMA_BLOCK)
        .define('C', Items.MAGMA_CREAM)
        .unlockedBy(Weapon.FLINTLOCK_PRO.get())
        .build()

    private val RECIPE_LAVA_SWORD = ShapedRecipeConfig.Builder("bedrock/lava_sword")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.LAVA_SWORD.get())
        .pattern(
            "CXC",
            "BXB",
            "A#A",
        )
        .define('#', Material.IRON_STICK.get())
        .define('X', Material.LAVA_INGOT.get())
        .define('A', Items.LAVA_BUCKET)
        .define('B', Items.MAGMA_BLOCK)
        .define('C', Items.MAGMA_CREAM)
        .unlockedBy(Material.IRON_STICK.get())
        .build()

    private val RECIPE_LEAVES_DAGGER = ShapedRecipeConfig.Builder("bedrock/leaves_dagger")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.LEAVES_DAGGER.get())
        .pattern(
            "BXB",
            "BAB",
            "BAB",
        )
        .define('A', Material.EYE_OF_NATURE.get())
        .define('X', ItemTags.LOGS)
        .define('B', Items.VINE)
        .unlockedBy(Material.EYE_OF_NATURE.get())
        .build()

    private val RECIPE_LOLLIPOP = ShapedRecipeConfig.Builder("bedrock/lollipop")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.LOLLIPOP.get())
        .pattern(
            "X",
            "#",
            "#",
        )
        .define('#', Items.STICK)
        .define('X', ModBlocks.CANDY_BLOCK.get().asItem())
        .unlockedBy(Items.STICK)
        .build()

    private val RECIPE_LONG_BREAD = ShapedRecipeConfig.Builder("bedrock/long_bread")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.LONG_BREAD.get())
        .pattern(
            "  X",
            " X ",
            "X  ",
        )
        .define('X', Items.BREAD)
        .unlockedBy(Items.BREAD)
        .build()

    private val RECIPE_MUDDY_BALL = ShapedRecipeConfig.Builder("bedrock/muddy_ball")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.MUDDY_BALL.get())
        .count(3)
        .pattern(
            "#",
        )
        .define('#', Items.MUD)
        .unlockedBy(Items.MUD)
        .build()

    private val RECIPE_NATURAL_SPEAR = ShapedRecipeConfig.Builder("bedrock/natural_spear")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.NATURAL_SPEAR.get())
        .pattern(
            "BAX",
            "AXA",
            "#AB",
        )
        .define('#', Items.EMERALD)
        .define('A', Items.VINE)
        .define('X', ItemTags.LOGS)
        .define('B', Material.EYE_OF_NATURE.get())
        .unlockedBy(Items.EMERALD)
        .build()

    private val RECIPE_NETHERITE_DART = ShapedRecipeConfig.Builder("bedrock/netherite_dart")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.NETHERITE_DART.get())
        .count(16)
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', Items.GOLD_NUGGET)
        .define('A', Items.NETHERITE_INGOT)
        .unlockedBy(Items.GOLD_NUGGET)
        .build()

    private val RECIPE_NETHERITE_SICKLE = ShapedRecipeConfig.Builder("bedrock/netherite_sickle")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.NETHERITE_SICKLE.get())
        .pattern(
            "  A",
            " XA",
            "X A",
        )
        .define('X', Material.IRON_STICK.get())
        .define('A', Items.NETHERITE_INGOT)
        .unlockedBy(Material.IRON_STICK.get())
        .build()

    private val RECIPE_NIGHT_SWORD = ShapedRecipeConfig.Builder("bedrock/night_sword")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.NIGHT_SWORD.get())
        .pattern(
            "XXX",
            "BAB",
            "CDE",
        )
        .define('X', Material.DARK_DEBRIS.get())
        .define('A', Weapon.STAR_SWORD.get())
        .define('B', Material.COMPLETE_BAT_WING.get())
        .define('C', Weapon.LEAVES_DAGGER.get())
        .define('D', Weapon.BAT_STAFF.get())
        .define('E', Weapon.ILLAGER_SWORD.get())
        .unlockedBy(Material.DARK_DEBRIS.get())
        .build()

    private val RECIPE_NIGHTMARE = ShapedRecipeConfig.Builder("bedrock/nightmare")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.NIGHTMARE.get())
        .pattern(
            "XXX",
            "BAB",
            "CDE",
        )
        .define('X', Material.DARK_DEBRIS.get())
        .define('A', Weapon.GOD_OF_SUN.get())
        .define('B', Material.COMPLETE_BAT_WING.get())
        .define('C', Weapon.DIAMOND_STAFF.get())
        .define('D', Weapon.EVERLASTING_WINTER_STAFF.get())
        .define('E', Weapon.WAVE_MAGIC_BOOK.get())
        .unlockedBy(Material.DARK_DEBRIS.get())
        .build()

    private val RECIPE_RADIATE_SPREADER = ShapedRecipeConfig.Builder("bedrock/radiate_spreader")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.RADIATE_SPREADER.get())
        .pattern(
            "X",
            "A",
            "B",
        )
        .define('X', Material.HIGH_CONCENTRATION_URANIUM.get())
        .define('A', Items.NETHER_STAR)
        .define('B', ModItems.ENERGY_RAY_STAFF.get())
        .unlockedBy(Material.HIGH_CONCENTRATION_URANIUM.get())
        .build()

    private val RECIPE_RADIATE_SWORD = ShapedRecipeConfig.Builder("bedrock/radiate_sword")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.RADIATE_SWORD.get())
        .pattern(
            "X",
            "A",
            "B",
        )
        .define('X', Material.HIGH_CONCENTRATION_URANIUM.get())
        .define('A', Items.NETHER_STAR)
        .define('B', Items.DIAMOND_SWORD)
        .unlockedBy(Material.HIGH_CONCENTRATION_URANIUM.get())
        .build()

    private val RECIPE_SCALE_SWORD_BY_DIAMOND_SWORD = ShapedRecipeConfig.Builder("bedrock/scale_sword_by_diamond_sword")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.SCALE_SWORD.get())
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', ModBlocks.SCALE_BLOCK.get().asItem())
        .define('A', Items.DIAMOND_SWORD)
        .unlockedBy(ModBlocks.SCALE_BLOCK.get().asItem())
        .build()

    private val RECIPE_SCALE_SWORD_BY_VORTEX = ShapedRecipeConfig.Builder("bedrock/scale_sword_by_vortex")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.SCALE_SWORD.get())
        .pattern(
            "X",
            "A",
        )
        .define('X', ModBlocks.SCALE_BLOCK.get().asItem())
        .define('A', Weapon.VORTEX.get())
        .unlockedBy(ModBlocks.SCALE_BLOCK.get().asItem())
        .build()

    private val RECIPE_SHARP_CORAL = ShapedRecipeConfig.Builder("bedrock/sharp_coral")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.SHARP_CORAL.get())
        .pattern(
            "#",
            "#",
            "#",
        )
        .define('#', Material.CORAL_INGOT.get())
        .unlockedBy(Material.CORAL_INGOT.get())
        .build()

    private val RECIPE_SHORT_FLINTLOCK = ShapedRecipeConfig.Builder("bedrock/short_flintlock")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.SHORT_FLINTLOCK.get())
        .pattern(
            " X",
            "#A",
        )
        .define('#', Items.FLINT_AND_STEEL)
        .define('X', ItemTags.LOGS)
        .define('A', Items.IRON_INGOT)
        .unlockedBy(Items.FLINT_AND_STEEL)
        .build()

    private val RECIPE_SMOKE_BOMB = ShapedRecipeConfig.Builder("bedrock/smoke_bomb")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.SMOKE_BOMB.get())
        .count(4)
        .pattern(
            "BCA",
            "#XC",
            "B#B",
        )
        .define('A', Material.HEMP_ROPE.get())
        .define('#', Items.DIRT)
        .define('C', Items.COARSE_DIRT)
        .define('X', Items.GUNPOWDER)
        .define('B', Items.GRAVEL)
        .unlockedBy(Material.HEMP_ROPE.get())
        .build()

    private val RECIPE_SOUL_STAFF = ShapedRecipeConfig.Builder("bedrock/soul_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.SOUL_STAFF.get())
        .pattern(
            "  X",
            " # ",
            "#  ",
        )
        .define('#', Material.ICE_ROD.get())
        .define('X', Material.SOUL.get())
        .unlockedBy(Material.ICE_ROD.get())
        .build()

    private val RECIPE_SPIDER_STAFF = ShapedRecipeConfig.Builder("bedrock/spider_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.SPIDER_STAFF.get())
        .pattern(
            "ABE",
            "ACB",
            "CAA",
        )
        .define('A', Items.STRING)
        .define('B', Material.POISON_GLAND.get())
        .define('C', Items.STICK)
        .define('E', Items.SPIDER_EYE)
        .unlockedBy(Items.STRING)
        .build()

    private val RECIPE_STAR_FLINTLOCK = ShapedRecipeConfig.Builder("bedrock/star_flintlock")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.STAR_FLINTLOCK.get())
        .pattern(
            " XB",
            "XAX",
            "BX ",
        )
        .define('X', Material.STAR_DEBRIS.get())
        .define('A', Weapon.LAVA_FLINTLOCK.get())
        .define('B', Material.LAVA_INGOT.get())
        .unlockedBy(Material.STAR_DEBRIS.get())
        .build()

    private val RECIPE_STAR_SWORD = ShapedRecipeConfig.Builder("bedrock/star_sword")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.STAR_SWORD.get())
        .pattern(
            "BXB",
            "XAX",
            "CXC",
        )
        .define('X', Material.STAR_DEBRIS.get())
        .define('A', Weapon.LAVA_SWORD.get())
        .define('B', Material.LAVA_INGOT.get())
        .define('C', Items.BLAZE_ROD)
        .unlockedBy(Material.STAR_DEBRIS.get())
        .build()

    private val RECIPE_STEEL_DART = ShapedRecipeConfig.Builder("bedrock/steel_dart")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.STEEL_DART.get())
        .count(16)
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', Material.STEEL_NUGGET.get())
        .define('A', Material.STEEL_INGOT.get())
        .unlockedBy(Material.STEEL_NUGGET.get())
        .build()

    private val RECIPE_STEEL_SICKLE = ShapedRecipeConfig.Builder("bedrock/steel_sickle")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.STEEL_SICKLE.get())
        .pattern(
            "  A",
            " XA",
            "X A",
        )
        .define('X', Material.IRON_STICK.get())
        .define('A', Material.STEEL_INGOT.get())
        .unlockedBy(Material.IRON_STICK.get())
        .build()

    private val RECIPE_STEEL_SWORD = ShapedRecipeConfig.Builder("bedrock/steel_sword")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.STEEL_SWORD.get())
        .pattern(
            "A",
            "A",
            "X",
        )
        .define('X', Material.IRON_STICK.get())
        .define('A', Material.STEEL_INGOT.get())
        .unlockedBy(Material.IRON_STICK.get())
        .build()

    private val RECIPE_STICKY_ASH = ShapelessRecipeConfig.Builder("bedrock/sticky_ash")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.STICKY_ASH.get())
        .require(Items.FIRE_CHARGE)
        .require(ModBlocks.ASH.get().asItem())
        .unlockedBy(Items.FIRE_CHARGE)
        .build()

    private val RECIPE_STONE_DART_BY_COBBLESTONE = ShapedRecipeConfig.Builder("bedrock/stone_dart_by_cobblestone")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.STONE_DART.get())
        .count(16)
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', Material.SMALL_STONE.get())
        .define('A', Items.COBBLESTONE)
        .unlockedBy(Material.SMALL_STONE.get())
        .build()

    private val RECIPE_STONE_DART_BY_STONE = ShapedRecipeConfig.Builder("bedrock/stone_dart_by_stone")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.STONE_DART.get())
        .count(16)
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', Material.SMALL_STONE.get())
        .define('A', Items.STONE)
        .unlockedBy(Material.SMALL_STONE.get())
        .build()

    private val RECIPE_STREAM_DART = ShapedRecipeConfig.Builder("bedrock/stream_dart")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.STREAM_DART.get())
        .count(16)
        .pattern(
            "XXX",
            "XAX",
            "XXX",
        )
        .define('X', Weapon.IRON_DART.get())
        .define('A', Material.STREAM_STONE.get())
        .unlockedBy(Weapon.IRON_DART.get())
        .build()

    private val RECIPE_THE_BLADE = ShapedRecipeConfig.Builder("bedrock/the_blade")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.THE_BLADE.get())
        .pattern(
            "A",
            "B",
            "X",
        )
        .define('X', Material.IRON_STICK.get())
        .define('A', Material.STEEL_INGOT.get())
        .define('B', Items.IRON_SWORD)
        .unlockedBy(Material.IRON_STICK.get())
        .build()

    private val RECIPE_THROWABLE_BOMB = ShapedRecipeConfig.Builder("bedrock/throwable_bomb")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.THROWABLE_BOMB.get())
        .count(2)
        .pattern(
            "*#*",
            "???",
            "*#*",
        )
        .define('#', Items.SAND)
        .define('*', Items.GUNPOWDER)
        .define('?', Items.PAPER)
        .unlockedBy(Items.SAND)
        .build()

    private val RECIPE_THUNDER_RAPIER = ShapedRecipeConfig.Builder("bedrock/thunder_rapier")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.THUNDER_RAPIER.get())
        .pattern(
            "DD#",
            "B#D",
            "XBD",
        )
        .define('#', Material.LIGHTNING_STONE.get())
        .define('B', Items.LAPIS_LAZULI)
        .define('X', Material.IRON_STICK.get())
        .define('D', Items.COPPER_BLOCK)
        .unlockedBy(Material.LIGHTNING_STONE.get())
        .build()

    private val RECIPE_THUNDER_STAFF = ShapedRecipeConfig.Builder("bedrock/thunder_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.THUNDER_STAFF.get())
        .pattern(
            "BA#",
            " XA",
            "X B",
        )
        .define('#', Material.LIGHTNING_STONE.get())
        .define('B', Items.DIAMOND)
        .define('A', Items.LAPIS_BLOCK)
        .define('X', Material.IRON_STICK.get())
        .unlockedBy(Material.LIGHTNING_STONE.get())
        .build()

    private val RECIPE_TURTLE_SWORD = ShapedRecipeConfig.Builder("bedrock/turtle_sword")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.TURTLE_SWORD.get())
        .pattern(
            "XXX",
            "XAX",
            "XXX",
        )
        .define('X', Items.TURTLE_SCUTE)
        .define('A', Items.DIAMOND_SWORD)
        .unlockedBy(Items.TURTLE_SCUTE)
        .build()

    private val RECIPE_WOOD_DART = ShapedRecipeConfig.Builder("bedrock/wood_dart")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.WOOD_DART.get())
        .count(16)
        .pattern(
            " X ",
            "XAX",
            " X ",
        )
        .define('X', ItemTags.PLANKS)
        .define('A', ItemTags.LOGS)
        .unlockedBy(ItemTags.PLANKS)
        .build()

    private val RECIPE_WOODEN_STAFF = ShapedRecipeConfig.Builder("bedrock/wooden_staff")
        .category(RecipeCategory.COMBAT)
        .result(Weapon.WOODEN_STAFF.get())
        .pattern(
            " AX",
            " #A",
            "#  ",
        )
        .define('#', Items.STICK)
        .define('X', Items.COPPER_INGOT)
        .define('A', ModItems.COPPER_NUGGET.get())
        .unlockedBy(Items.STICK)
        .build()

    fun build(context: RecipeContext) {
        RecipeDsl.save(context, COPPER_SWORD_RECIPE)
        RecipeDsl.save(
            context,
            com.dec.decisland.datagen.RecipeProvider.ShapelessRecipeConfig.Builder("bomber_bullet")
                .category(RecipeCategory.COMBAT)
                .result(Weapon.BOMBER_BULLET.get())
                .count(3)
                .require(Items.FIRE_CHARGE)
                .require(Items.BLAZE_POWDER)
                .unlockedBy(Items.FIRE_CHARGE)
                .build(),
        )
        RecipeDsl.save(
            context,
            com.dec.decisland.datagen.RecipeProvider.ShapelessRecipeConfig.Builder("dragon_fireball_by_player")
                .category(RecipeCategory.COMBAT)
                .result(Weapon.DRAGON_FIREBALL_BY_PLAYER.get())
                .count(2)
                .require(Material.ENDER_BREATH.get())
                .require(Items.FIRE_CHARGE)
                .unlockedBy(Material.ENDER_BREATH.get())
                .build(),
        )
        RecipeDsl.save(
            context,
            ShapedRecipeConfig.Builder("ghost_summoner")
                .category(RecipeCategory.COMBAT)
                .result(Weapon.GHOST_SUMMONER.get())
                .pattern(
                    " AB",
                    " XA",
                    "X  ",
                )
                .define('X', Material.ICE_ROD.get())
                .define('A', Material.GHOST_INGOT.get())
                .define('B', Material.ICE_HEART.get())
                .unlockedBy(Material.GHOST_INGOT.get())
                .build(),
        )
        RecipeDsl.save(
            context,
            ShapedRecipeConfig.Builder("leaves_knife")
                .category(RecipeCategory.COMBAT)
                .result(Weapon.LEAVES_KNIFE.get())
                .count(16)
                .pattern(
                    "X",
                    "A",
                )
                .define('X', ItemTags.LOGS)
                .define('A', Material.EYE_OF_NATURE.get())
                .unlockedBy(Material.EYE_OF_NATURE.get())
                .build(),
        )
        RecipeDsl.save(
            context,
            ShapedRecipeConfig.Builder("levitation_cloud")
                .category(RecipeCategory.COMBAT)
                .result(Weapon.LEVITATION_CLOUD.get())
                .count(3)
                .pattern(
                    "X ",
                    "# ",
                )
                .define('X', Items.SHULKER_SHELL)
                .define('#', Items.POTION)
                .unlockedBy(Items.SHULKER_SHELL)
                .build(),
        )
        RecipeDsl.save(
            context,
            ShapedRecipeConfig.Builder("poison_bag")
                .category(RecipeCategory.COMBAT)
                .result(Weapon.POISON_BAG.get())
                .count(2)
                .pattern(
                    "A",
                    "X",
                )
                .define('A', Material.POISON_GLAND.get())
                .define('X', Items.LEATHER)
                .unlockedBy(Material.POISON_GLAND.get())
                .build(),
        )
        RecipeDsl.save(
            context,
            daggerRecipe("wooden_dagger", Weapon.WOODEN_DAGGER.get(), RecipeIngredient.tag(ItemTags.PLANKS), Items.STICK),
        )
        RecipeDsl.save(
            context,
            daggerRecipe("wooden_dagger_from_crimson_planks", Weapon.WOODEN_DAGGER.get(), RecipeIngredient.of(Items.CRIMSON_PLANKS), Items.CRIMSON_PLANKS),
        )
        RecipeDsl.save(
            context,
            daggerRecipe("wooden_dagger_from_warped_planks", Weapon.WOODEN_DAGGER.get(), RecipeIngredient.of(Items.WARPED_PLANKS), Items.WARPED_PLANKS),
        )
        RecipeDsl.save(context, daggerRecipe("stone_dagger", Weapon.STONE_DAGGER.get(), RecipeIngredient.of(Items.COBBLESTONE), Items.COBBLESTONE))
        RecipeDsl.save(context, daggerRecipe("copper_dagger", Weapon.COPPER_DAGGER.get(), RecipeIngredient.of(Items.COPPER_INGOT), Items.COPPER_INGOT))
        RecipeDsl.save(context, daggerRecipe("iron_dagger", Weapon.IRON_DAGGER.get(), RecipeIngredient.of(Items.IRON_INGOT), Items.IRON_INGOT))
        RecipeDsl.save(context, daggerRecipe("gold_dagger", Weapon.GOLDEN_DAGGER.get(), RecipeIngredient.of(Items.GOLD_INGOT), Items.GOLD_INGOT))
        RecipeDsl.save(context, daggerRecipe("diamond_dagger", Weapon.DIAMOND_DAGGER.get(), RecipeIngredient.of(Items.DIAMOND), Items.DIAMOND))
        RecipeDsl.save(context, daggerRecipe("netherite_dagger", Weapon.NETHERITE_DAGGER.get(), RecipeIngredient.of(Items.NETHERITE_INGOT), Items.NETHERITE_INGOT))
        RecipeDsl.save(context, daggerRecipe("emerald_dagger", Weapon.EMERALD_DAGGER.get(), RecipeIngredient.of(Items.EMERALD), Items.EMERALD))
        RecipeDsl.save(context, daggerRecipe("lapis_dagger", Weapon.LAPIS_DAGGER.get(), RecipeIngredient.of(Items.LAPIS_LAZULI), Items.LAPIS_LAZULI))
        RecipeDsl.save(context, daggerRecipe("amethyst_dagger", Weapon.AMETHYST_DAGGER.get(), RecipeIngredient.of(Items.AMETHYST_SHARD), Items.AMETHYST_SHARD))
        RecipeDsl.save(context, daggerRecipe("steel_dagger", Weapon.STEEL_DAGGER.get(), RecipeIngredient.of(Material.STEEL_INGOT.get()), Material.STEEL_INGOT.get()))
        RecipeDsl.save(context, daggerRecipe("ghost_dagger", Weapon.GHOST_DAGGER.get(), RecipeIngredient.of(Material.GHOST_INGOT.get()), Material.GHOST_INGOT.get()))
        RecipeDsl.save(context, daggerRecipe("wind_dagger", Weapon.WIND_DAGGER.get(), RecipeIngredient.of(Material.STREAM_STONE.get()), Material.STREAM_STONE.get()))
        RecipeDsl.save(context, daggerRecipe("leaves_dagger", Weapon.LEAVES_DAGGER.get(), RecipeIngredient.of(Material.EYE_OF_NATURE.get()), Material.EYE_OF_NATURE.get()))

        RecipeDsl.save(
            context,
            ShapedRecipeConfig.Builder("everlasting_winter_dagger")
                .category(RecipeCategory.COMBAT)
                .result(Weapon.EVERLASTING_WINTER_DAGGER.get())
                .pattern(
                    "X",
                    "A",
                    "B",
                )
                .define('X', Material.EVERLASTING_WINTER_INGOT.get())
                .define('A', Weapon.DIAMOND_DAGGER.get())
                .define('B', Material.EVERLASTING_WINTER_STICK.get())
                .unlockedBy(Material.EVERLASTING_WINTER_INGOT.get())
                .build(),
        )

        // 1.21.1 没有铜粒（COPPER_NUGGET），无法生成铜匕首的熔炼回收配方。
        daggerNuggetRecipes("diamond_dagger", Weapon.DIAMOND_DAGGER.get(), Material.DIAMOND_NUGGET.get()).forEach { RecipeDsl.save(context, it) }
        daggerNuggetRecipes("emerald_dagger", Weapon.EMERALD_DAGGER.get(), Material.EMERALD_NUGGET.get()).forEach { RecipeDsl.save(context, it) }
        daggerNuggetRecipes("golden_dagger", Weapon.GOLDEN_DAGGER.get(), Items.GOLD_NUGGET).forEach { RecipeDsl.save(context, it) }
        daggerNuggetRecipes("steel_dagger", Weapon.STEEL_DAGGER.get(), Material.STEEL_NUGGET.get()).forEach { RecipeDsl.save(context, it) }

        RecipeDsl.save(
            context,
            ShapedRecipeConfig.Builder("copper_battleaxe")
                .category(RecipeCategory.COMBAT)
                .result(Weapon.COPPER_BATTLEAXE.get())
                .pattern(
                    "XXX",
                    " #X",
                    " # ",
                )
                .define('X', Items.COPPER_INGOT)
                .define('#', Material.IRON_STICK.get())
                .unlockedBy(Items.COPPER_INGOT)
                .build(),
        )
        RecipeDsl.save(
            context,
            ShapedRecipeConfig.Builder("steel_battleaxe")
                .category(RecipeCategory.COMBAT)
                .result(Weapon.STEEL_BATTLEAXE.get())
                .pattern(
                    "BB",
                    "AB",
                    "X ",
                )
                .define('B', Material.STEEL_INGOT.get())
                .define('A', Items.IRON_AXE)
                .define('X', Material.IRON_STICK.get())
                .unlockedBy(Material.STEEL_INGOT.get())
                .build(),
        )
        RecipeDsl.save(
            context,
            ShapedRecipeConfig.Builder("thunder_rapier")
                .category(RecipeCategory.COMBAT)
                .result(Weapon.THUNDER_RAPIER.get())
                .pattern(
                    "DD#",
                    "B#D",
                    "XB#",
                )
                .define('D', Items.COPPER_BLOCK)
                .define('B', Items.LAPIS_LAZULI)
                .define('#', Material.LIGHTNING_STONE.get())
                .define('X', Material.IRON_STICK.get())
                .unlockedBy(Material.LIGHTNING_STONE.get())
                .build(),
        )
        RecipeDsl.save(
            context,
            ShapedRecipeConfig.Builder("ghost_sword")
                .category(RecipeCategory.COMBAT)
                .result(Weapon.GHOST_SWORD.get())
                .pattern(
                    "A",
                    "A",
                    "X",
                )
                .define('A', Material.GHOST_INGOT.get())
                .define('X', Material.ICE_ROD.get())
                .unlockedBy(Material.GHOST_INGOT.get())
                .build(),
        )
        RecipeDsl.save(
            context,
            ShapedRecipeConfig.Builder("growth")
                .category(RecipeCategory.COMBAT)
                .result(Weapon.GROWTH.get())
                .pattern(
                    "AXA",
                    "AXA",
                    "B#B",
                )
                .define('X', Material.PURE_INGOT.get())
                .define('A', Items.GLOW_BERRIES)
                .define('B', Items.VINE)
                .define('#', Material.IRON_STICK.get())
                .unlockedBy(Material.PURE_INGOT.get())
                .build(),
        )
        RecipeDsl.save(context, ShapedRecipeConfig.Builder("everlasting_winter_sword").category(RecipeCategory.COMBAT).result(Weapon.EVERLASTING_WINTER_SWORD.get()).pattern(" X ", "XAX", " B ").define('X', Material.EVERLASTING_WINTER_INGOT.get()).define('A', Items.DIAMOND_SWORD).define('B', Material.EVERLASTING_WINTER_STICK.get()).unlockedBy(Material.EVERLASTING_WINTER_INGOT.get()).build())
        RecipeDsl.save(context, ShapedRecipeConfig.Builder("vortex").category(RecipeCategory.COMBAT).result(Weapon.VORTEX.get()).pattern("A#A", "AXA", "AAA").define('#', Items.HEART_OF_THE_SEA).define('A', Food.POLLUTION_ALGAE.get()).define('X', Weapon.CORAL_SWORD.get()).unlockedBy(Items.HEART_OF_THE_SEA).build())
        RecipeDsl.save(context, ShapedRecipeConfig.Builder("the_imperial_sword").category(RecipeCategory.COMBAT).result(Weapon.THE_IMPERIAL_SWORD.get()).pattern(" X ", "XAX", " B ").define('X', Material.EVERLASTING_WINTER_INGOT.get()).define('A', Fish.SWORD_FISH.get()).define('B', Material.EVERLASTING_WINTER_STICK.get()).unlockedBy(Material.EVERLASTING_WINTER_INGOT.get()).build())
        RecipeDsl.save(context, ShapedRecipeConfig.Builder("wind_of_shadow").category(RecipeCategory.COMBAT).result(Weapon.WIND_OF_SHADOW.get()).pattern("BAB", "BAB", "BXB").define('A', Material.STREAM_STONE.get()).define('B', Material.ENDER_CORE.get()).define('X', Items.STICK).unlockedBy(Material.ENDER_CORE.get()).build())
        battleaxeRecycleRecipes("copper_battleaxe", Weapon.COPPER_BATTLEAXE.get(), Items.COPPER_INGOT).forEach { RecipeDsl.save(context, it) }
        battleaxeRecycleRecipes("steel_battleaxe", Weapon.STEEL_BATTLEAXE.get(), Material.STEEL_INGOT.get()).forEach { RecipeDsl.save(context, it) }
        RecipeDsl.save(context, RECIPE_ABSOLUTE_ZERO)
        RecipeDsl.save(context, RECIPE_AMETHYST_DART)
        RecipeDsl.save(context, RECIPE_AMETHYST_RAY_STAFF)
        RecipeDsl.save(context, RECIPE_AMETHYST_SWORD)
        RecipeDsl.save(context, RECIPE_ANGEL_PURIFICATION)
        RecipeDsl.save(context, RECIPE_BAMBOO_YATAGHAN)
        RecipeDsl.save(context, RECIPE_BLAZE_STAFF)
        RecipeDsl.save(context, RECIPE_BLIZZARD_STAFF)
        RecipeDsl.save(context, RECIPE_BLIZZARD_SWORD)
        RecipeDsl.save(context, RECIPE_BLOOD_MARE)
        RecipeDsl.save(context, RECIPE_BLOOD_SICKLE)
        RecipeDsl.save(context, RECIPE_CACTUS_SWORD)
        RecipeDsl.save(context, RECIPE_CATAPULT)
        RecipeDsl.save(context, RECIPE_CHICKEN_STAFF)
        RecipeDsl.save(context, RECIPE_COPPER_DART)
        RecipeDsl.save(context, RECIPE_COPPER_SICKLE)
        RecipeDsl.save(context, RECIPE_CORAL_DART)
        RecipeDsl.save(context, RECIPE_CORAL_SWORD)
        RecipeDsl.save(context, RECIPE_DESTROY_STAFF)
        RecipeDsl.save(context, RECIPE_DIAMOND_DART)
        RecipeDsl.save(context, RECIPE_DIAMOND_SICKLE)
        RecipeDsl.save(context, RECIPE_DIAMOND_STAFF)
        RecipeDsl.save(context, RECIPE_EMERALD_DART)
        RecipeDsl.save(context, RECIPE_EMERALD_STAFF)
        RecipeDsl.save(context, RECIPE_EMERALD_SWORD)
        RecipeDsl.save(context, RECIPE_ENERGY_RAY_STAFF)
        RecipeDsl.save(context, RECIPE_EVERLASTING_WINTER_DART)
        RecipeDsl.save(context, RECIPE_EVERLASTING_WINTER_FLINTLOCK)
        RecipeDsl.save(context, RECIPE_EVERLASTING_WINTER_SICKLE)
        RecipeDsl.save(context, RECIPE_EVERLASTING_WINTER_STAFF)
        RecipeDsl.save(context, RECIPE_FLARE_MAGIC_BOOK)
        RecipeDsl.save(context, RECIPE_FLINTLOCK)
        RecipeDsl.save(context, RECIPE_FLINTLOCK_BULLET)
        RecipeDsl.save(context, RECIPE_FLINTLOCK_PRO)
        RecipeDsl.save(context, RECIPE_FROZEN_DART)
        RecipeDsl.save(context, RECIPE_FROZEN_RAY_STAFF)
        RecipeDsl.save(context, RECIPE_FROZEN_STAFF)
        RecipeDsl.save(context, RECIPE_GAS_BOMB)
        RecipeDsl.save(context, RECIPE_GHOST_DAGGER)
        RecipeDsl.save(context, RECIPE_GHOST_FLINTLOCK)
        RecipeDsl.save(context, RECIPE_GHOST_SICKLE)
        RecipeDsl.save(context, RECIPE_GIANT_IVY)
        RecipeDsl.save(context, RECIPE_GOD_OF_DESTROY)
        RecipeDsl.save(context, RECIPE_GOD_OF_SUN)
        RecipeDsl.save(context, RECIPE_GOLD_DART)
        RecipeDsl.save(context, RECIPE_GOLD_SICKLE)
        RecipeDsl.save(context, RECIPE_GOLDEN_DAGGER)
        RecipeDsl.save(context, RECIPE_GOLDEN_STAFF)
        RecipeDsl.save(context, RECIPE_HARD_LOLLIPOP)
        RecipeDsl.save(context, RECIPE_ICE_SWORD)
        RecipeDsl.save(context, RECIPE_IRON_DART)
        RecipeDsl.save(context, RECIPE_IRON_SICKLE)
        RecipeDsl.save(context, RECIPE_IRON_STAFF)
        RecipeDsl.save(context, RECIPE_JELLYFISH_STAFF)
        RecipeDsl.save(context, RECIPE_LAPIS_MAGIC_BOOK)
        RecipeDsl.save(context, RECIPE_LAPIS_STAFF)
        RecipeDsl.save(context, RECIPE_LAPIS_SWORD)
        RecipeDsl.save(context, RECIPE_LAVA_DART)
        RecipeDsl.save(context, RECIPE_LAVA_FLINTLOCK)
        RecipeDsl.save(context, RECIPE_LAVA_SWORD)
        RecipeDsl.save(context, RECIPE_LEAVES_DAGGER)
        RecipeDsl.save(context, RECIPE_LOLLIPOP)
        RecipeDsl.save(context, RECIPE_LONG_BREAD)
        RecipeDsl.save(context, RECIPE_MUDDY_BALL)
        RecipeDsl.save(context, RECIPE_NATURAL_SPEAR)
        RecipeDsl.save(context, RECIPE_NETHERITE_DART)
        RecipeDsl.save(context, RECIPE_NETHERITE_SICKLE)
        RecipeDsl.save(context, RECIPE_NIGHT_SWORD)
        RecipeDsl.save(context, RECIPE_NIGHTMARE)
        RecipeDsl.save(context, RECIPE_RADIATE_SPREADER)
        RecipeDsl.save(context, RECIPE_RADIATE_SWORD)
        RecipeDsl.save(context, RECIPE_SCALE_SWORD_BY_DIAMOND_SWORD)
        RecipeDsl.save(context, RECIPE_SCALE_SWORD_BY_VORTEX)
        RecipeDsl.save(context, RECIPE_SHARP_CORAL)
        RecipeDsl.save(context, RECIPE_SHORT_FLINTLOCK)
        RecipeDsl.save(context, RECIPE_SMOKE_BOMB)
        RecipeDsl.save(context, RECIPE_SOUL_STAFF)
        RecipeDsl.save(context, RECIPE_SPIDER_STAFF)
        RecipeDsl.save(context, RECIPE_STAR_FLINTLOCK)
        RecipeDsl.save(context, RECIPE_STAR_SWORD)
        RecipeDsl.save(context, RECIPE_STEEL_DART)
        RecipeDsl.save(context, RECIPE_STEEL_SICKLE)
        RecipeDsl.save(context, RECIPE_STEEL_SWORD)
        RecipeDsl.save(context, RECIPE_STICKY_ASH)
        RecipeDsl.save(context, RECIPE_STONE_DART_BY_COBBLESTONE)
        RecipeDsl.save(context, RECIPE_STONE_DART_BY_STONE)
        RecipeDsl.save(context, RECIPE_STREAM_DART)
        RecipeDsl.save(context, RECIPE_THE_BLADE)
        RecipeDsl.save(context, RECIPE_THROWABLE_BOMB)
        RecipeDsl.save(context, RECIPE_THUNDER_RAPIER)
        RecipeDsl.save(context, RECIPE_THUNDER_STAFF)
        RecipeDsl.save(context, RECIPE_TURTLE_SWORD)
        RecipeDsl.save(context, RECIPE_WOOD_DART)
        RecipeDsl.save(context, RECIPE_WOODEN_STAFF)
    }
}
