package com.dec.decisland.datagen.RecipeProvider.recipe

import com.dec.decisland.block.ModBlocks
import com.dec.decisland.datagen.RecipeProvider.RecipeContext
import com.dec.decisland.datagen.RecipeProvider.RecipeDsl
import com.dec.decisland.datagen.RecipeProvider.ShapedRecipeConfig
import com.dec.decisland.datagen.RecipeProvider.StonecuttingRecipeConfig
import com.dec.decisland.item.ModItems
import com.dec.decisland.item.category.Material
import net.minecraft.data.recipes.RecipeCategory
import net.minecraft.tags.ItemTags
import net.minecraft.world.item.Items

/** Block recipes imported from the Bedrock behavior pack. */
object BlockRecipes {
    private val RECIPE_AMETHYST_LANTERN = ShapedRecipeConfig.Builder("bedrock/amethyst_lantern")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.AMETHYST_LANTERN.get().asItem())
        .pattern(
            "A",
            "X",
        )
        .define('X', ModBlocks.SMOOTH_AMETHYST_BLOCK.get().asItem())
        .define('A', Items.TORCH)
        .unlockedBy(ModBlocks.SMOOTH_AMETHYST_BLOCK.get().asItem())
        .build()

    private val RECIPE_ANCIENT_ICE = ShapedRecipeConfig.Builder("bedrock/ancient_ice")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.ANCIENT_ICE.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.BLUE_ICE)
        .unlockedBy(Items.BLUE_ICE)
        .build()

    private val RECIPE_ANCIENT_ICE_BY_INGOT = ShapedRecipeConfig.Builder("bedrock/ancient_ice_by_ingot")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.ANCIENT_ICE.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Material.ICE_INGOT.get())
        .unlockedBy(Material.ICE_INGOT.get())
        .build()

    private val RECIPE_ASH_BY_WASTE = ShapedRecipeConfig.Builder("bedrock/ash_by_waste")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.ASH.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Material.WASTE.get())
        .unlockedBy(Material.WASTE.get())
        .build()

    private val RECIPE_BLACK_FLOWER_BLOCK = ShapedRecipeConfig.Builder("bedrock/black_flower_block")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.BLACK_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.WITHER_ROSE)
        .unlockedBy(Items.WITHER_ROSE)
        .build()

    private val RECIPE_BLUE_FLOWER_BLOCK1 = ShapedRecipeConfig.Builder("bedrock/blue_flower_block1")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.BLUE_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.BLUE_ORCHID)
        .unlockedBy(Items.BLUE_ORCHID)
        .build()

    private val RECIPE_BLUE_FLOWER_BLOCK10 = ShapedRecipeConfig.Builder("bedrock/blue_flower_block10")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.BLUE_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.CORNFLOWER)
        .unlockedBy(Items.CORNFLOWER)
        .build()

    private val RECIPE_CANDY_BLOCK = ShapedRecipeConfig.Builder("bedrock/candy_block")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.CANDY_BLOCK.get().asItem())
        .pattern(
            "###",
            "###",
            "###",
        )
        .define('#', ModItems.CANDY.get())
        .unlockedBy(ModItems.CANDY.get())
        .build()

    private val RECIPE_COMPRESS_FLOWER_BLOCK_BY_BLACK = ShapedRecipeConfig.Builder("bedrock/compress_flower_block_by_black")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.COMPRESS_FLOWER_BLOCK.get().asItem())
        .pattern(
            "YX",
            "XY",
        )
        .define('X', ModBlocks.BLACK_FLOWER_BLOCK.get().asItem())
        .define('Y', Material.STEEL_NUGGET.get())
        .unlockedBy(ModBlocks.BLACK_FLOWER_BLOCK.get().asItem())
        .build()

    private val RECIPE_COMPRESS_FLOWER_BLOCK_BY_BLUE = ShapedRecipeConfig.Builder("bedrock/compress_flower_block_by_blue")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.COMPRESS_FLOWER_BLOCK.get().asItem())
        .pattern(
            "YX",
            "XY",
        )
        .define('X', ModBlocks.BLUE_FLOWER_BLOCK.get().asItem())
        .define('Y', Material.STEEL_NUGGET.get())
        .unlockedBy(ModBlocks.BLUE_FLOWER_BLOCK.get().asItem())
        .build()

    private val RECIPE_COMPRESS_FLOWER_BLOCK_BY_PINK = ShapedRecipeConfig.Builder("bedrock/compress_flower_block_by_pink")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.COMPRESS_FLOWER_BLOCK.get().asItem())
        .pattern(
            "YX",
            "XY",
        )
        .define('X', ModBlocks.PINK_FLOWER_BLOCK.get().asItem())
        .define('Y', Material.STEEL_NUGGET.get())
        .unlockedBy(ModBlocks.PINK_FLOWER_BLOCK.get().asItem())
        .build()

    private val RECIPE_COMPRESS_FLOWER_BLOCK_BY_RED = ShapedRecipeConfig.Builder("bedrock/compress_flower_block_by_red")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.COMPRESS_FLOWER_BLOCK.get().asItem())
        .pattern(
            "YX",
            "XY",
        )
        .define('X', ModBlocks.RED_FLOWER_BLOCK.get().asItem())
        .define('Y', Material.STEEL_NUGGET.get())
        .unlockedBy(ModBlocks.RED_FLOWER_BLOCK.get().asItem())
        .build()

    private val RECIPE_COMPRESS_FLOWER_BLOCK_BY_WHITE = ShapedRecipeConfig.Builder("bedrock/compress_flower_block_by_white")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.COMPRESS_FLOWER_BLOCK.get().asItem())
        .pattern(
            "YX",
            "XY",
        )
        .define('X', ModBlocks.WHITE_FLOWER_BLOCK.get().asItem())
        .define('Y', Material.STEEL_NUGGET.get())
        .unlockedBy(ModBlocks.WHITE_FLOWER_BLOCK.get().asItem())
        .build()

    private val RECIPE_COMPRESS_FLOWER_BLOCK_BY_YELLOW = ShapedRecipeConfig.Builder("bedrock/compress_flower_block_by_yellow")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.COMPRESS_FLOWER_BLOCK.get().asItem())
        .pattern(
            "YX",
            "XY",
        )
        .define('X', ModBlocks.YELLOW_FLOWER_BLOCK.get().asItem())
        .define('Y', Material.STEEL_NUGGET.get())
        .unlockedBy(ModBlocks.YELLOW_FLOWER_BLOCK.get().asItem())
        .build()

    private val RECIPE_COMPRESSED_ICE = ShapedRecipeConfig.Builder("bedrock/compressed_ice")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.COMPRESSED_ICE.get().asItem())
        .pattern(
            "XX",
            "XX",
        )
        .define('X', Items.ICE)
        .unlockedBy(Items.ICE)
        .build()

    private val RECIPE_CRIMSON_LAMP = ShapedRecipeConfig.Builder("bedrock/crimson_lamp")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.CRIMSON_LAMP.get().asItem())
        .count(3)
        .pattern(
            "XAX",
            "X#X",
            "XAX",
        )
        .define('#', Items.CRIMSON_FUNGUS)
        .define('X', Items.SHROOMLIGHT)
        .define('A', Items.NETHER_WART_BLOCK)
        .unlockedBy(Items.CRIMSON_FUNGUS)
        .build()

    private val RECIPE_END_ALTAR = ShapedRecipeConfig.Builder("bedrock/end_altar")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.END_ALTAR.get().asItem())
        .pattern(
            "XAX",
            "B#B",
            "###",
        )
        .define('#', Items.END_STONE)
        .define('B', Items.END_STONE_BRICKS)
        .define('X', Material.ENDER_BREATH.get())
        .define('A', Material.ENDER_CORE.get())
        .unlockedBy(Items.END_STONE)
        .build()

    private val RECIPE_FLOWING_BLOCK = ShapedRecipeConfig.Builder("bedrock/flowing_block")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.FLOWING_BLOCK.get().asItem())
        .pattern(
            "OOO",
            "GGG",
            "OOO",
        )
        .define('O', Items.CRYING_OBSIDIAN)
        .define('G', Material.MAGIC_POWDER.get())
        .unlockedBy(Items.CRYING_OBSIDIAN)
        .build()

    private val RECIPE_FUSE = ShapedRecipeConfig.Builder("bedrock/fuse")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.FUSE.get().asItem())
        .count(4)
        .pattern(
            "XXX",
            "XAX",
            "XXX",
        )
        .define('X', Material.HEMP_ROPE.get())
        .define('A', Items.GUNPOWDER)
        .unlockedBy(Material.HEMP_ROPE.get())
        .build()

    private val RECIPE_GOLDEN_BOOKSHELF = ShapedRecipeConfig.Builder("bedrock/golden_bookshelf")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.GOLDEN_BOOKSHELF.get().asItem())
        .pattern(
            "###",
            " X ",
        )
        .define('#', Items.BOOK)
        .define('X', ModBlocks.GOLDEN_BOOKSHELF_FRAME.get().asItem())
        .unlockedBy(Items.BOOK)
        .build()

    private val RECIPE_GOLDEN_BOOKSHELF_FRAME = ShapedRecipeConfig.Builder("bedrock/golden_bookshelf_frame")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.GOLDEN_BOOKSHELF_FRAME.get().asItem())
        .count(6)
        .pattern(
            "XAX",
            "X#X",
            "XAX",
        )
        .define('#', Items.GOLD_INGOT)
        .define('X', Items.CRIMSON_PLANKS)
        .define('A', Items.RED_DYE)
        .unlockedBy(Items.GOLD_INGOT)
        .build()

    private val RECIPE_GOLDEN_CHAIN = ShapedRecipeConfig.Builder("bedrock/golden_chain")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.GOLDEN_CHAIN.get().asItem())
        .count(6)
        .pattern(
            "XBX",
            "X#X",
            "XAX",
        )
        .define('#', ModBlocks.LACE_BLOCK_BLACK.get().asItem())
        .define('X', Items.CHAIN)
        .define('A', Items.RED_DYE)
        .define('B', Items.GOLD_NUGGET)
        .unlockedBy(ModBlocks.LACE_BLOCK_BLACK.get().asItem())
        .build()

    private val RECIPE_GOLDEN_LAMP = ShapedRecipeConfig.Builder("bedrock/golden_lamp")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.GOLDEN_LAMP.get().asItem())
        .count(3)
        .pattern(
            "XAX",
            "X#X",
            "XAX",
        )
        .define('#', Items.GOLD_NUGGET)
        .define('X', Items.GLOWSTONE)
        .define('A', Items.RED_DYE)
        .unlockedBy(Items.GOLD_NUGGET)
        .build()

    private val RECIPE_ICE_BRICK_BLOCK = ShapedRecipeConfig.Builder("bedrock/ice_brick_block")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.ICE_BRICK_BLOCK.get().asItem())
        .pattern(
            "XX",
            "XX",
        )
        .define('X', Material.ICE_BRICK.get())
        .unlockedBy(Material.ICE_BRICK.get())
        .build()

    private val RECIPE_ICE_MIXED_BRICK = ShapedRecipeConfig.Builder("bedrock/ice_mixed_brick")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.ICE_MIXED_BRICK.get().asItem())
        .count(4)
        .pattern(
            "XA",
            "AX",
        )
        .define('X', ModBlocks.ICE_BRICK_BLOCK.get().asItem())
        .define('A', ModBlocks.SNOW_BRICK_BLOCK.get().asItem())
        .unlockedBy(ModBlocks.ICE_BRICK_BLOCK.get().asItem())
        .build()

    private val RECIPE_ITEM_PICKER = ShapedRecipeConfig.Builder("bedrock/item_picker")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.ITEM_PICKER.get().asItem())
        .pattern(
            "XBX",
            "A#A",
            "XAX",
        )
        .define('#', Items.SMOKER)
        .define('A', Material.ENDER_CORE.get())
        .define('B', Items.REDSTONE_BLOCK)
        .define('X', Material.ENDER_BREATH.get())
        .unlockedBy(Items.SMOKER)
        .build()

    private val RECIPE_LACE_BLOCK_BLACK = ShapedRecipeConfig.Builder("bedrock/lace_block_black")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.LACE_BLOCK_BLACK.get().asItem())
        .count(16)
        .pattern(
            "XXX",
            "X#X",
            "XXX",
        )
        .define('#', Items.COBWEB)
        .define('X', Items.BLACK_WOOL)
        .unlockedBy(Items.COBWEB)
        .build()

    private val RECIPE_LACE_BLOCK_LIGHT_RED = ShapedRecipeConfig.Builder("bedrock/lace_block_light_red")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.LACE_BLOCK_LIGHT_RED.get().asItem())
        .count(16)
        .pattern(
            "XXX",
            "X#X",
            "XXX",
        )
        .define('#', Items.COBWEB)
        .define('X', Items.RED_WOOL)
        .unlockedBy(Items.COBWEB)
        .build()

    private val RECIPE_LAMPSHADE = ShapedRecipeConfig.Builder("bedrock/lampshade")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.LAMPSHADE.get().asItem())
        .count(4)
        .pattern(
            " X ",
            "X#X",
            " X ",
        )
        .define('#', Items.RED_DYE)
        .define('X', Items.IRON_INGOT)
        .unlockedBy(Items.RED_DYE)
        .build()

    private val RECIPE_LIGHT_OBSIDIAN = ShapedRecipeConfig.Builder("bedrock/light_obsidian")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.LIGHT_OBSIDIAN.get().asItem())
        .count(6)
        .pattern(
            " # ",
            "#X#",
            " # ",
        )
        .define('#', Items.OBSIDIAN)
        .define('X', Items.SLIME_BALL)
        .unlockedBy(Items.OBSIDIAN)
        .build()

    private val RECIPE_LIGHTNING_SUMMONER = ShapedRecipeConfig.Builder("bedrock/lightning_summoner")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.LIGHTNING_SUMMONER.get().asItem())
        .pattern(
            "XAX",
            "X#X",
            "XXX",
        )
        .define('#', Items.IRON_BLOCK)
        .define('X', Items.REDSTONE)
        .define('A', Material.LIGHTNING_STONE.get())
        .unlockedBy(Items.IRON_BLOCK)
        .build()

    private val RECIPE_MAGIC_LETTER_BOX = ShapedRecipeConfig.Builder("bedrock/magic_letter_box")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.MAGIC_LETTER_BOX.get().asItem())
        .pattern(
            "BBB",
            "XCX",
            "BDB",
        )
        .define('X', ItemTags.LOGS)
        .define('B', ItemTags.PLANKS)
        .define('C', Material.MAGIC_POWDER.get())
        .define('D', Items.LAPIS_BLOCK)
        .unlockedBy(ItemTags.LOGS)
        .build()

    private val RECIPE_MINE = ShapedRecipeConfig.Builder("bedrock/mine")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.MINE.get().asItem())
        .pattern(
            "# ",
            "X ",
        )
        .define('X', Items.COARSE_DIRT)
        .define('#', Items.TNT)
        .unlockedBy(Items.COARSE_DIRT)
        .build()

    private val RECIPE_MINING_MACHINE = ShapedRecipeConfig.Builder("bedrock/mining_machine")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.MINING_MACHINE.get().asItem())
        .pattern(
            "XBX",
            "A#A",
            "XAX",
        )
        .define('#', Items.SMOKER)
        .define('A', Items.REDSTONE_BLOCK)
        .define('B', Items.TNT)
        .define('X', Items.ENDER_PEARL)
        .unlockedBy(Items.SMOKER)
        .build()

    private val RECIPE_NUKE_BLOCK = ShapedRecipeConfig.Builder("bedrock/nuke_block")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.NUKE_BLOCK.get().asItem())
        .pattern(
            "#A#",
            "AXA",
            "#A#",
        )
        .define('#', ModBlocks.URANIUM_BLOCK.get().asItem())
        .define('A', Items.TNT)
        .define('X', Material.ENRICHED_URANIUM.get())
        .unlockedBy(ModBlocks.URANIUM_BLOCK.get().asItem())
        .build()

    private val RECIPE_PINK_FLOWER_BLOCK2 = ShapedRecipeConfig.Builder("bedrock/pink_flower_block2")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.PINK_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.ALLIUM)
        .unlockedBy(Items.ALLIUM)
        .build()

    private val RECIPE_PINK_FLOWER_BLOCK7 = ShapedRecipeConfig.Builder("bedrock/pink_flower_block7")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.PINK_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.PINK_TULIP)
        .unlockedBy(Items.PINK_TULIP)
        .build()

    private val RECIPE_PINK_FLOWER_BLOCK_D1 = ShapedRecipeConfig.Builder("bedrock/pink_flower_block_d1")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.PINK_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.LILAC)
        .unlockedBy(Items.LILAC)
        .build()

    private val RECIPE_PINK_FLOWER_BLOCK_D5 = ShapedRecipeConfig.Builder("bedrock/pink_flower_block_d5")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.PINK_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.PEONY)
        .unlockedBy(Items.PEONY)
        .build()

    private val RECIPE_RADIATE_DIRT = ShapedRecipeConfig.Builder("bedrock/radiate_dirt")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.RADIATE_DIRT.get().asItem())
        .pattern(
            "# ",
            "X ",
        )
        .define('#', Material.URANIUM.get())
        .define('X', Items.DIRT)
        .unlockedBy(Material.URANIUM.get())
        .build()

    private val RECIPE_RADIATE_STONE = ShapedRecipeConfig.Builder("bedrock/radiate_stone")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.RADIATE_STONE.get().asItem())
        .pattern(
            "# ",
            "X ",
        )
        .define('#', Material.URANIUM.get())
        .define('X', Items.STONE)
        .unlockedBy(Material.URANIUM.get())
        .build()

    private val RECIPE_RADIATE_STONEBRICK = ShapedRecipeConfig.Builder("bedrock/radiate_stonebrick")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.RADIATE_STONEBRICK.get().asItem())
        .pattern(
            "# ",
            "X ",
        )
        .define('#', Material.URANIUM.get())
        .define('X', Items.STONE_BRICKS)
        .unlockedBy(Material.URANIUM.get())
        .build()

    private val RECIPE_RAINING_SUMMONER = ShapedRecipeConfig.Builder("bedrock/raining_summoner")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.RAINING_SUMMONER.get().asItem())
        .pattern(
            "XAX",
            "X#X",
            "XXX",
        )
        .define('#', Items.IRON_BLOCK)
        .define('X', Items.REDSTONE)
        .define('A', Material.STREAM_STONE.get())
        .unlockedBy(Items.IRON_BLOCK)
        .build()

    private val RECIPE_RED_FLOWER_BLOCK = ShapedRecipeConfig.Builder("bedrock/red_flower_block")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.RED_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.POPPY)
        .unlockedBy(Items.POPPY)
        .build()

    private val RECIPE_RED_FLOWER_BLOCK4 = ShapedRecipeConfig.Builder("bedrock/red_flower_block4")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.RED_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.RED_TULIP)
        .unlockedBy(Items.RED_TULIP)
        .build()

    private val RECIPE_RED_FLOWER_BLOCK_D4 = ShapedRecipeConfig.Builder("bedrock/red_flower_block_d4")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.RED_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.ROSE_BUSH)
        .unlockedBy(Items.ROSE_BUSH)
        .build()

    private val RECIPE_RED_PATTERNED_STONEBRICK = ShapedRecipeConfig.Builder("bedrock/red_patterned_stonebrick")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.RED_PATTERNED_STONEBRICK.get().asItem())
        .count(6)
        .pattern(
            "XAX",
            "X#X",
            "XAX",
        )
        .define('#', Items.GOLD_NUGGET)
        .define('X', ModBlocks.RED_STONEBRICK.get().asItem())
        .define('A', Items.RED_DYE)
        .unlockedBy(Items.GOLD_NUGGET)
        .build()

    private val RECIPE_RED_STONEBRICK = ShapedRecipeConfig.Builder("bedrock/red_stonebrick")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.RED_STONEBRICK.get().asItem())
        .count(8)
        .pattern(
            "###",
            "#X#",
            "###",
        )
        .define('#', Items.BRICKS)
        .define('X', Items.RED_DYE)
        .unlockedBy(Items.BRICKS)
        .build()

    private val RECIPE_ROTTEN_FLESH_BLOCK = ShapedRecipeConfig.Builder("bedrock/rotten_flesh_block")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.ROTTEN_FLESH_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.ROTTEN_FLESH)
        .unlockedBy(Items.ROTTEN_FLESH)
        .build()

    private val RECIPE_SMOOTH_AMETHYST_BLOCK = StonecuttingRecipeConfig.Builder("bedrock/smooth_amethyst_block")
        .category(RecipeCategory.BUILDING_BLOCKS).ingredient(Items.AMETHYST_BLOCK)
        .result(ModBlocks.SMOOTH_AMETHYST_BLOCK.get().asItem())
        .count(1)
        .unlockedBy(Items.AMETHYST_BLOCK)
        .build()

    private val RECIPE_SNOW_BRICK_BLOCK = ShapedRecipeConfig.Builder("bedrock/snow_brick_block")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.SNOW_BRICK_BLOCK.get().asItem())
        .pattern(
            "XX",
            "XX",
        )
        .define('X', Items.SNOW)
        .unlockedBy(Items.SNOW)
        .build()

    private val RECIPE_SOLIDIFIED_LAVA_BLOCK = ShapedRecipeConfig.Builder("bedrock/solidified_lava_block")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.SOLIDIFIED_LAVA_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Material.LAVA_INGOT.get())
        .unlockedBy(Material.LAVA_INGOT.get())
        .build()

    private val RECIPE_STEEL_BLOCK = ShapedRecipeConfig.Builder("bedrock/steel_block")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.STEEL_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Material.STEEL_INGOT.get())
        .unlockedBy(Material.STEEL_INGOT.get())
        .build()

    private val RECIPE_STONECUTTER_BROKEN_DIRT = StonecuttingRecipeConfig.Builder("bedrock/stonecutter_broken_dirt")
        .category(RecipeCategory.BUILDING_BLOCKS).ingredient(Items.COARSE_DIRT)
        .result(ModBlocks.BROKEN_DIRT.get().asItem())
        .count(2)
        .unlockedBy(Items.COARSE_DIRT)
        .build()

    private val RECIPE_STONECUTTER_STONE_ROAD = StonecuttingRecipeConfig.Builder("bedrock/stonecutter_stone_road")
        .category(RecipeCategory.BUILDING_BLOCKS).ingredient(Items.GRANITE)
        .result(ModBlocks.STONE_ROAD.get().asItem())
        .count(8)
        .unlockedBy(Items.GRANITE)
        .build()

    private val RECIPE_SUMMONER = ShapedRecipeConfig.Builder("bedrock/summoner")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.SUMMONER.get().asItem())
        .pattern(
            "###",
            "#A#",
            "###",
        )
        .define('#', Items.DIRT)
        .define('A', ItemTags.LOGS)
        .unlockedBy(Items.DIRT)
        .build()

    private val RECIPE_SUNNY_SUMMONER = ShapedRecipeConfig.Builder("bedrock/sunny_summoner")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.SUNNY_SUMMONER.get().asItem())
        .pattern(
            "XAX",
            "X#X",
            "XXX",
        )
        .define('#', Items.IRON_BLOCK)
        .define('X', Items.REDSTONE)
        .define('A', Material.SUN_STONE.get())
        .unlockedBy(Items.IRON_BLOCK)
        .build()

    private val RECIPE_SWEET_BERRIES_BLOCK = ShapedRecipeConfig.Builder("bedrock/sweet_berries_block")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.SWEET_BERRIES_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.SWEET_BERRIES)
        .unlockedBy(Items.SWEET_BERRIES)
        .build()

    private val RECIPE_URANIUM_BLOCK = ShapedRecipeConfig.Builder("bedrock/uranium_block")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.URANIUM_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Material.URANIUM.get())
        .unlockedBy(Material.URANIUM.get())
        .build()

    private val RECIPE_WHITE_FLOWER_BLOCK10 = ShapedRecipeConfig.Builder("bedrock/white_flower_block10")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.WHITE_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.LILY_OF_THE_VALLEY)
        .unlockedBy(Items.LILY_OF_THE_VALLEY)
        .build()

    private val RECIPE_WHITE_FLOWER_BLOCK3 = ShapedRecipeConfig.Builder("bedrock/white_flower_block3")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.WHITE_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.AZURE_BLUET)
        .unlockedBy(Items.AZURE_BLUET)
        .build()

    private val RECIPE_WHITE_FLOWER_BLOCK6 = ShapedRecipeConfig.Builder("bedrock/white_flower_block6")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.WHITE_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.WHITE_TULIP)
        .unlockedBy(Items.WHITE_TULIP)
        .build()

    private val RECIPE_WHITE_FLOWER_BLOCK8 = ShapedRecipeConfig.Builder("bedrock/white_flower_block8")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.WHITE_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.OXEYE_DAISY)
        .unlockedBy(Items.OXEYE_DAISY)
        .build()

    private val RECIPE_YELLOW_FLOWER_BLOCK = ShapedRecipeConfig.Builder("bedrock/yellow_flower_block")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.YELLOW_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.DANDELION)
        .unlockedBy(Items.DANDELION)
        .build()

    private val RECIPE_YELLOW_FLOWER_BLOCK5 = ShapedRecipeConfig.Builder("bedrock/yellow_flower_block5")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.YELLOW_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.ORANGE_TULIP)
        .unlockedBy(Items.ORANGE_TULIP)
        .build()

    private val RECIPE_YELLOW_FLOWER_BLOCK_D0 = ShapedRecipeConfig.Builder("bedrock/yellow_flower_block_d0")
        .category(RecipeCategory.BUILDING_BLOCKS)
        .result(ModBlocks.YELLOW_FLOWER_BLOCK.get().asItem())
        .pattern(
            "XXX",
            "XXX",
            "XXX",
        )
        .define('X', Items.SUNFLOWER)
        .unlockedBy(Items.SUNFLOWER)
        .build()

    fun build(context: RecipeContext) {
        RecipeDsl.save(context, RECIPE_AMETHYST_LANTERN)
        RecipeDsl.save(context, RECIPE_ANCIENT_ICE)
        RecipeDsl.save(context, RECIPE_ANCIENT_ICE_BY_INGOT)
        RecipeDsl.save(context, RECIPE_ASH_BY_WASTE)
        RecipeDsl.save(context, RECIPE_BLACK_FLOWER_BLOCK)
        RecipeDsl.save(context, RECIPE_BLUE_FLOWER_BLOCK1)
        RecipeDsl.save(context, RECIPE_BLUE_FLOWER_BLOCK10)
        RecipeDsl.save(context, RECIPE_CANDY_BLOCK)
        RecipeDsl.save(context, RECIPE_COMPRESS_FLOWER_BLOCK_BY_BLACK)
        RecipeDsl.save(context, RECIPE_COMPRESS_FLOWER_BLOCK_BY_BLUE)
        RecipeDsl.save(context, RECIPE_COMPRESS_FLOWER_BLOCK_BY_PINK)
        RecipeDsl.save(context, RECIPE_COMPRESS_FLOWER_BLOCK_BY_RED)
        RecipeDsl.save(context, RECIPE_COMPRESS_FLOWER_BLOCK_BY_WHITE)
        RecipeDsl.save(context, RECIPE_COMPRESS_FLOWER_BLOCK_BY_YELLOW)
        RecipeDsl.save(context, RECIPE_COMPRESSED_ICE)
        RecipeDsl.save(context, RECIPE_CRIMSON_LAMP)
        RecipeDsl.save(context, RECIPE_END_ALTAR)
        RecipeDsl.save(context, RECIPE_FLOWING_BLOCK)
        RecipeDsl.save(context, RECIPE_FUSE)
        RecipeDsl.save(context, RECIPE_GOLDEN_BOOKSHELF)
        RecipeDsl.save(context, RECIPE_GOLDEN_BOOKSHELF_FRAME)
        RecipeDsl.save(context, RECIPE_GOLDEN_CHAIN)
        RecipeDsl.save(context, RECIPE_GOLDEN_LAMP)
        RecipeDsl.save(context, RECIPE_ICE_BRICK_BLOCK)
        RecipeDsl.save(context, RECIPE_ICE_MIXED_BRICK)
        RecipeDsl.save(context, RECIPE_ITEM_PICKER)
        RecipeDsl.save(context, RECIPE_LACE_BLOCK_BLACK)
        RecipeDsl.save(context, RECIPE_LACE_BLOCK_LIGHT_RED)
        RecipeDsl.save(context, RECIPE_LAMPSHADE)
        RecipeDsl.save(context, RECIPE_LIGHT_OBSIDIAN)
        RecipeDsl.save(context, RECIPE_LIGHTNING_SUMMONER)
        RecipeDsl.save(context, RECIPE_MAGIC_LETTER_BOX)
        RecipeDsl.save(context, RECIPE_MINE)
        RecipeDsl.save(context, RECIPE_MINING_MACHINE)
        RecipeDsl.save(context, RECIPE_NUKE_BLOCK)
        RecipeDsl.save(context, RECIPE_PINK_FLOWER_BLOCK2)
        RecipeDsl.save(context, RECIPE_PINK_FLOWER_BLOCK7)
        RecipeDsl.save(context, RECIPE_PINK_FLOWER_BLOCK_D1)
        RecipeDsl.save(context, RECIPE_PINK_FLOWER_BLOCK_D5)
        RecipeDsl.save(context, RECIPE_RADIATE_DIRT)
        RecipeDsl.save(context, RECIPE_RADIATE_STONE)
        RecipeDsl.save(context, RECIPE_RADIATE_STONEBRICK)
        RecipeDsl.save(context, RECIPE_RAINING_SUMMONER)
        RecipeDsl.save(context, RECIPE_RED_FLOWER_BLOCK)
        RecipeDsl.save(context, RECIPE_RED_FLOWER_BLOCK4)
        RecipeDsl.save(context, RECIPE_RED_FLOWER_BLOCK_D4)
        RecipeDsl.save(context, RECIPE_RED_PATTERNED_STONEBRICK)
        RecipeDsl.save(context, RECIPE_RED_STONEBRICK)
        RecipeDsl.save(context, RECIPE_ROTTEN_FLESH_BLOCK)
        RecipeDsl.save(context, RECIPE_SMOOTH_AMETHYST_BLOCK)
        RecipeDsl.save(context, RECIPE_SNOW_BRICK_BLOCK)
        RecipeDsl.save(context, RECIPE_SOLIDIFIED_LAVA_BLOCK)
        RecipeDsl.save(context, RECIPE_STEEL_BLOCK)
        RecipeDsl.save(context, RECIPE_STONECUTTER_BROKEN_DIRT)
        RecipeDsl.save(context, RECIPE_STONECUTTER_STONE_ROAD)
        RecipeDsl.save(context, RECIPE_SUMMONER)
        RecipeDsl.save(context, RECIPE_SUNNY_SUMMONER)
        RecipeDsl.save(context, RECIPE_SWEET_BERRIES_BLOCK)
        RecipeDsl.save(context, RECIPE_URANIUM_BLOCK)
        RecipeDsl.save(context, RECIPE_WHITE_FLOWER_BLOCK10)
        RecipeDsl.save(context, RECIPE_WHITE_FLOWER_BLOCK3)
        RecipeDsl.save(context, RECIPE_WHITE_FLOWER_BLOCK6)
        RecipeDsl.save(context, RECIPE_WHITE_FLOWER_BLOCK8)
        RecipeDsl.save(context, RECIPE_YELLOW_FLOWER_BLOCK)
        RecipeDsl.save(context, RECIPE_YELLOW_FLOWER_BLOCK5)
        RecipeDsl.save(context, RECIPE_YELLOW_FLOWER_BLOCK_D0)
    }
}
