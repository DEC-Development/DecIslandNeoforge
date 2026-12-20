package com.dec.decisland.block

import com.dec.decisland.DecIsland
import com.dec.decisland.block.category.SimplePlant
import com.dec.decisland.block.custom.FlowerGhostBlock
import com.dec.decisland.block.custom.GoldenBookshelfBlock
import com.dec.decisland.block.custom.NightmareBlock
import com.dec.decisland.block.custom.SimpleCropBlock
import com.dec.decisland.block.custom.SimplePlantBlock
import com.dec.decisland.block.custom.ShapedBlock
import com.dec.decisland.block.custom.HorizontalShapedBlock
import com.dec.decisland.block.custom.SnowPortalBlock
import com.dec.decisland.block.custom.CornCropBlock
import com.dec.decisland.block.custom.TallDecorationBlock
import com.dec.decisland.block.custom.TrellisBlock
import com.dec.decisland.block.custom.DirtGhostBlock
import com.dec.decisland.block.custom.IceRopeBlock
import com.dec.decisland.block.custom.CrateBlock
import com.dec.decisland.block.custom.FlowingBlock
import com.dec.decisland.block.custom.MagicLetterBoxBlock
import com.dec.decisland.block.custom.FleshBlock
import com.dec.decisland.block.custom.RitualSummonerBlock
import com.dec.decisland.datagen.ModBlockLootTablesProvider
import com.dec.decisland.item.ModCreativeModeTabs
import com.dec.decisland.item.ModItems
import com.dec.decisland.item.category.Material
import com.dec.decisland.item.category.Food
import com.dec.decisland.item.category.Crop
import com.dec.decisland.item.category.Weapon
import com.dec.decisland.item.category.Fashion
import com.google.gson.JsonArray
import com.google.gson.JsonObject
import net.minecraft.core.Direction
import net.minecraft.data.models.BlockModelGenerators
import net.minecraft.data.models.model.DelegatedModel
import net.minecraft.data.models.model.ModelLocationUtils
import net.minecraft.data.models.model.ModelTemplates
import net.minecraft.data.models.model.TextureMapping
import net.minecraft.data.models.model.TextureSlot
import net.minecraft.data.models.blockstates.MultiVariantGenerator
import net.minecraft.data.models.blockstates.PropertyDispatch
import net.minecraft.data.models.blockstates.Variant
import net.minecraft.data.models.blockstates.VariantProperties
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.Holder
import net.minecraft.resources.ResourceLocation
import net.minecraft.tags.BlockTags
import net.minecraft.tags.TagKey
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.Item
import net.minecraft.world.item.Items
import net.minecraft.world.level.ItemLike
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.CropBlock
import net.minecraft.world.level.block.DoublePlantBlock
import net.minecraft.world.level.block.RotatedPillarBlock
import net.minecraft.world.level.block.SoundType
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.properties.BlockStateProperties
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf
import net.minecraft.world.level.block.state.properties.IntegerProperty
import net.minecraft.world.level.block.state.properties.Property
import net.minecraft.world.level.material.PushReaction
import net.minecraft.world.level.material.MapColor
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition
import net.minecraft.world.phys.shapes.Shapes
import net.minecraft.world.phys.shapes.VoxelShape
import net.minecraft.advancements.critereon.StatePropertiesPredicate
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.registries.DeferredBlock
import net.neoforged.neoforge.registries.DeferredRegister
import java.util.function.Consumer
import java.util.function.Function
import java.util.function.Supplier

// Model and loot helpers for hand-written block registrations.
internal val BEDROCK_BLOCK_MODELS = setOf(
    "red_lantern",
    "christmas_gift_block",
    "golden_chain",
    "lampshade",
    "stone_heap",
    "stone_road",
    "small_stone_block_entity",
)

internal data class BlockModelSpec(
    val kind: Kind,
    val sideTexture: String? = null,
    val topTexture: String? = null,
    val bottomTexture: String? = null,
    val texture: String? = null,
    val customPath: String? = null,
) {
    enum class Kind {
        CUBE_ALL,
        CUBE_BOTTOM_TOP,
        COLUMN,
        CUSTOM,
    }

    companion object {
        fun cubeAll(): BlockModelSpec = BlockModelSpec(Kind.CUBE_ALL)

        fun cubeAll(texture: String): BlockModelSpec = BlockModelSpec(Kind.CUBE_ALL, texture = texture)

        fun cubeBottomTop(
            sideTexture: String,
            topTexture: String,
            bottomTexture: String,
        ): BlockModelSpec = BlockModelSpec(Kind.CUBE_BOTTOM_TOP, sideTexture, topTexture, bottomTexture)

        fun column(
            sideTexture: String,
            topTexture: String,
        ): BlockModelSpec = BlockModelSpec(Kind.COLUMN, sideTexture, topTexture)

        fun custom(path: String): BlockModelSpec = BlockModelSpec(Kind.CUSTOM, customPath = path)
    }
}

internal data class SimpleBlockSpec(
    val name: String,
    val destroyTime: Float,
    val explosionResistance: Float,
    val sound: SoundType,
    val lightLevel: Int = 0,
    val friction: Float? = null,
    val requiresCorrectTool: Boolean = false,
    val noOcclusion: Boolean = false,
    val tags: List<TagKey<Block>> = emptyList(),
    val model: BlockModelSpec = BlockModelSpec.cubeAll(),
    val creativeTab: Supplier<CreativeModeTab> = ModCreativeModeTabs.DECISLAND_BLOCKS_TAB,
    val factory: Function<BlockBehaviour.Properties, out Block> = Function(::Block),
    val loot: LootSpec = LootSpec.self(),
)

internal data class SimplePlantSpec(
    val name: String,
    val textureName: String = name,
    val langMap: Map<String, String>,
    val selectionWidth: Double,
    val selectionHeight: Double,
    val placement: (BlockState) -> Boolean,
    val creativeTab: Supplier<CreativeModeTab> = ModCreativeModeTabs.DECISLAND_NATURE_TAB,
    val lightLevel: Int = 0,
)

internal data class SimpleCropSpec(
    val name: String,
    val factory: Function<BlockBehaviour.Properties, out SimpleCropBlock>,
    val ageToModelStage: IntArray,
    val seedItem: Supplier<out ItemLike>,
    val cropItem: Supplier<out ItemLike>,
    val crossModel: Boolean,
)

internal data class WeightedDrop(
    val item: Supplier<out ItemLike>,
    val weight: Int,
    val maxCount: Int = 1,
)

internal data class LootSpec(
    val dropItem: Supplier<out ItemLike>? = null,
    val minCount: Float = 1.0f,
    val maxCount: Float = 1.0f,
    val silkTouch: Boolean = false,
    val chance: Float? = null,
    val weighted: List<WeightedDrop>? = null,
    val noDrop: Boolean = false,
) {
    companion object {
        fun self(): LootSpec = LootSpec()

        fun none(): LootSpec = LootSpec(noDrop = true)

        fun drop(
            item: Supplier<out ItemLike>,
            minCount: Float = 1.0f,
            maxCount: Float = 1.0f,
            silkTouch: Boolean = false,
        ): LootSpec = LootSpec(item, minCount, maxCount, silkTouch)

        fun chance(
            item: Supplier<out ItemLike>,
            chance: Float,
        ): LootSpec = LootSpec(item, chance = chance)

        fun weighted(entries: List<WeightedDrop>): LootSpec = LootSpec(weighted = entries)
    }
}

internal fun generateSimpleBlockModel(
    spec: SimpleBlockSpec,
    blockModels: BlockModelGenerators,
) {
    val block = ModBlocks.getBlockByName("block.${DecIsland.MOD_ID}.${spec.name}").value()
    if (block is RitualSummonerBlock) {
        val models = (0..2).associateWith { phase ->
            ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "block/${spec.name}_phase$phase").also { location ->
                blockModels.modelOutput.accept(location) {
                    JsonObject().apply {
                        val unlockedPhase = if (phase == 0 && RitualSummonerBlock.RITUALS.getValue(spec.name).unlockItem == null) 1 else phase
                        val suffix = when (unlockedPhase) { 0 -> "_locked"; 2 -> "_activated"; else -> "" }
                        val special = spec.name == "enchanted_summoner" || spec.name == "plain_tower_summoner"
                        addProperty("parent", if (special) "minecraft:block/cube_bottom_top" else "minecraft:block/cube_all")
                        add("textures", JsonObject().apply {
                            if (special) {
                                val side = if (spec.name == "enchanted_summoner" && phase == 2) "${spec.name}_activated_side" else "${spec.name}_side"
                                val top = if (spec.name == "plain_tower_summoner" && phase == 2) "${spec.name}_activated_up" else "${spec.name}_up"
                                addProperty("side", "${DecIsland.MOD_ID}:block/$side")
                                addProperty("top", "${DecIsland.MOD_ID}:block/$top")
                                addProperty("bottom", "${DecIsland.MOD_ID}:block/$top")
                            } else addProperty("all", "${DecIsland.MOD_ID}:block/${spec.name}$suffix")
                        })
                    }
                }
            }
        }
        blockModels.blockStateOutput.accept(
            MultiVariantGenerator.multiVariant(block).with(
                PropertyDispatch.property(RitualSummonerBlock.PHASE).generate { phase ->
                    Variant.variant().with(VariantProperties.MODEL, models.getValue(phase))
                },
            ),
        )
        delegateItemModel(blockModels, block, models.getValue(if (RitualSummonerBlock.RITUALS.getValue(spec.name).unlockItem == null) 1 else 0))
        return
    }
    if (block is FleshBlock) {
        val model = ModelTemplates.CUBE_ALL.create(block, TextureMapping.cube(blockTexture("flesh_block")), blockModels.modelOutput)
        blockModels.blockStateOutput.accept(
            MultiVariantGenerator.multiVariant(block).with(
                PropertyDispatch.property(FleshBlock.AGE).generate { Variant.variant().with(VariantProperties.MODEL, model) },
            ),
        )
        delegateItemModel(blockModels, block, model)
        return
    }
    if (block is FlowingBlock) {
        val models = (0..4).associateWith { energy ->
            ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "block/flowing_block_$energy").also { location ->
                blockModels.modelOutput.accept(location) {
                    JsonObject().apply {
                        addProperty("parent", "minecraft:block/cube_bottom_top")
                        add("textures", JsonObject().apply {
                            addProperty("side", "${DecIsland.MOD_ID}:block/flowing_block_side_$energy")
                            addProperty("top", "${DecIsland.MOD_ID}:block/flowing_block_up")
                            addProperty("bottom", "${DecIsland.MOD_ID}:block/flowing_block_down")
                        })
                    }
                }
            }
        }
        blockModels.blockStateOutput.accept(
            MultiVariantGenerator.multiVariant(block).with(
                PropertyDispatch.property(FlowingBlock.ENERGY).generate { energy ->
                    Variant.variant().with(VariantProperties.MODEL, models.getValue(energy))
                },
            ),
        )
        delegateItemModel(blockModels, block, models.getValue(0))
        return
    }
    if (block is MagicLetterBoxBlock) {
        val empty = ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "block/magic_letter_box")
        val filled = ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "block/magic_letter_box_filled")
        blockModels.modelOutput.accept(filled) {
            JsonObject().apply {
                addProperty("parent", "${DecIsland.MOD_ID}:block/magic_letter_box")
                add("textures", JsonObject().apply {
                    addProperty("front", "${DecIsland.MOD_ID}:block/magic_letter_box_front_with_magic_scroll_blue")
                })
            }
        }
        blockModels.blockStateOutput.accept(
            MultiVariantGenerator.multiVariant(block).with(
                PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, MagicLetterBoxBlock.HAS_LETTER)
                    .generate { facing, hasLetter ->
                        val rotation = when (facing) {
                            Direction.SOUTH -> VariantProperties.Rotation.R180
                            Direction.WEST -> VariantProperties.Rotation.R270
                            Direction.EAST -> VariantProperties.Rotation.R90
                            else -> VariantProperties.Rotation.R0
                        }
                        Variant.variant().with(VariantProperties.MODEL, if (hasLetter) filled else empty)
                            .with(VariantProperties.Y_ROT, rotation)
                    },
            ),
        )
        delegateItemModel(blockModels, block, empty)
        return
    }
    if (block is CrateBlock) {
        fun model(unlocked: Boolean): ResourceLocation {
            val suffix = if (unlocked) "unlocked" else "locked"
            val location = ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "block/${spec.name}_$suffix")
            blockModels.modelOutput.accept(location) {
                JsonObject().apply {
                    val frozen = spec.name == "frozen_crate"
                    addProperty("parent", if (frozen) "minecraft:block/cube_bottom_top" else "minecraft:block/cube_all")
                    add("textures", JsonObject().apply {
                        if (frozen) {
                            addProperty("side", "${DecIsland.MOD_ID}:block/frozen_crate${if (unlocked) "" else "_locked"}")
                            addProperty("top", "${DecIsland.MOD_ID}:block/frozen_crate_up")
                            addProperty("bottom", "${DecIsland.MOD_ID}:block/${if (unlocked) "crate" else "crate_locked"}")
                        } else {
                            addProperty("all", "${DecIsland.MOD_ID}:block/${spec.name}${if (unlocked) "" else "_locked"}")
                        }
                    })
                }
            }
            return location
        }
        val lockedModel = model(false)
        val unlockedModel = model(true)
        blockModels.blockStateOutput.accept(
            MultiVariantGenerator.multiVariant(block).with(
                PropertyDispatch.property(CrateBlock.UNLOCKED)
                    .select(false, Variant.variant().with(VariantProperties.MODEL, lockedModel))
                    .select(true, Variant.variant().with(VariantProperties.MODEL, unlockedModel)),
            ),
        )
        delegateItemModel(blockModels, block, lockedModel)
        return
    }
    if (block is IceRopeBlock) {
        val variants = (0..2).associateWith { stage ->
            ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "block/ice_rope_block_$stage")
        }
        variants.forEach { (stage, location) ->
            blockModels.modelOutput.accept(location) {
                JsonObject().apply {
                    addProperty("parent", "minecraft:block/cube_all")
                    add("textures", JsonObject().apply { addProperty("all", "${DecIsland.MOD_ID}:block/ice_rope_block_$stage") })
                }
            }
        }
        blockModels.blockStateOutput.accept(
            MultiVariantGenerator.multiVariant(block).with(
                PropertyDispatch.property(IceRopeBlock.STAGE).generate { stage ->
                    Variant.variant().with(VariantProperties.MODEL, variants.getValue(stage))
                },
            ),
        )
        delegateItemModel(blockModels, block, variants.getValue(0))
        return
    }
    if (block is TallDecorationBlock) {
        val lower = ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "block/${spec.name}_lower")
        val upper = ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "block/${spec.name}_upper")
        val geometryName = if (spec.name == "patterned_vase_red_block") "patterned_vase_red" else spec.name
        val geometry = "${DecIsland.MOD_ID}:bedrock/models/blocks/$geometryName.geo.json"
        val texture = "${DecIsland.MOD_ID}:block/${spec.name}"
        blockModels.modelOutput.accept(lower) {
            JsonObject().apply {
                addProperty("loader", "${DecIsland.MOD_ID}:bedrock_block")
                addProperty("geometry", geometry)
                add("textures", JsonObject().apply {
                    addProperty("texture", texture)
                    addProperty("particle", texture)
                })
            }
        }
        blockModels.modelOutput.accept(upper) {
            if (spec.name == "patterned_vase_red_block") {
                JsonObject().apply {
                    addProperty("loader", "${DecIsland.MOD_ID}:bedrock_block")
                    addProperty("geometry", geometry)
                    addProperty("geometry_identifier", "geometry.patterned_vase_red_up")
                    add("textures", JsonObject().apply {
                        addProperty("texture", texture)
                        addProperty("particle", texture)
                    })
                }
            } else {
                JsonObject().apply {
                    addProperty("parent", "minecraft:block/block")
                    add("textures", JsonObject().apply { addProperty("particle", texture) })
                }
            }
        }
        blockModels.blockStateOutput.accept(
            MultiVariantGenerator.multiVariant(block).with(
                PropertyDispatch.properties(DoublePlantBlock.HALF, TallDecorationBlock.FACING).generate { half, facing ->
                    val variant = Variant.variant().with(VariantProperties.MODEL, if (half == DoubleBlockHalf.UPPER) upper else lower)
                    val rotation = when (facing) {
                        Direction.SOUTH -> VariantProperties.Rotation.R180
                        Direction.WEST -> VariantProperties.Rotation.R90
                        Direction.EAST -> VariantProperties.Rotation.R270
                        else -> VariantProperties.Rotation.R0
                    }
                    variant.with(VariantProperties.Y_ROT, rotation)
                },
            ),
        )
        if (block.asItem() != Items.AIR) delegateItemModel(blockModels, block, lower)
        return
    }
    when (spec.model.kind) {
        BlockModelSpec.Kind.CUBE_ALL -> {
            val texture = spec.model.texture
            if (texture != null) {
                val model = ModelTemplates.CUBE_ALL.create(
                    block,
                    TextureMapping.cube(blockTexture(texture)),
                    blockModels.modelOutput,
                )
                blockModels.blockStateOutput.accept(simpleBlock(block, model))
                delegateItemModel(blockModels, block, model)
            } else {
                blockModels.createTrivialCube(block)
                // createTrivialCube 只生成方块模型与 blockstate，需要为 BlockItem 补一个委托物品模型
                if (block.asItem() != Items.AIR) {
                    delegateItemModel(blockModels, block, ModelLocationUtils.getModelLocation(block))
                }
            }
        }

        BlockModelSpec.Kind.CUSTOM -> {
            val customPath = spec.model.customPath!!
            if (customPath !in BEDROCK_BLOCK_MODELS) {
                delegateItemModel(
                    blockModels,
                    block,
                    ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "block/$customPath"),
                )
            } else {
            val geometryPath = when (customPath) {
                "stone_heap" -> "bedrock/models/entity/stone_heap.geo.json"
                "stone_road" -> "bedrock/models/entity/stone_road.json"
                "small_stone_block_entity" -> "bedrock/models/entity/small_stone.geo.json"
                else -> "bedrock/models/blocks/$customPath.geo.json"
            }
            val texturePath = when (customPath) {
                "stone_heap", "stone_road", "small_stone_block_entity" -> "small_stone"
                else -> customPath
            }
            val modelLocation = ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "block/$customPath")
            blockModels.modelOutput.accept(modelLocation) {
                JsonObject().apply {
                    addProperty("loader", "${DecIsland.MOD_ID}:bedrock_block")
                    addProperty("geometry", "${DecIsland.MOD_ID}:$geometryPath")
                    add("textures", JsonObject().apply {
                        addProperty("texture", "${DecIsland.MOD_ID}:block/$texturePath")
                        addProperty("particle", "${DecIsland.MOD_ID}:block/$texturePath")
                    })
                    // Keep the vanilla block-item GUI presentation. A
                    // custom geometry has no inherited display transform,
                    // so without this it is rendered front-on in the
                    // inventory instead of with Minecraft's isometric tilt.
                    add("display", JsonObject().apply {
                        add("gui", JsonObject().apply {
                            add("rotation", JsonArray().apply {
                                add(30)
                                add(225)
                                add(0)
                            })
                            add("translation", JsonArray().apply {
                                add(0)
                                add(0)
                                add(0)
                            })
                            add("scale", JsonArray().apply {
                                add(0.625)
                                add(0.625)
                                add(0.625)
                            })
                        })
                    })
                }
            }
            val stateGenerator = if (customPath == "lampshade") {
                MultiVariantGenerator.multiVariant(block, Variant.variant().with(VariantProperties.MODEL, modelLocation))
                    .with(
                        PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                            .select(Direction.NORTH, Variant.variant().with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                            .select(Direction.EAST, Variant.variant().with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                            .select(Direction.SOUTH, Variant.variant())
                            .select(Direction.WEST, Variant.variant().with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)),
                    )
            } else {
                simpleBlock(block, modelLocation)
            }
            blockModels.blockStateOutput.accept(stateGenerator)
            delegateItemModel(blockModels, block, modelLocation)
            /*
            // 手写模型放在 assets/decisland/models/block/ 与 blockstates/ 下，这里仅委托物品模型
            delegateItemModel(
                blockModels,
                block,
                ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "block/" + spec.model.customPath),
            )
        }

            */
            }
        }

        BlockModelSpec.Kind.CUBE_BOTTOM_TOP -> {
            val model = ModelTemplates.CUBE_BOTTOM_TOP.create(
                block,
                TextureMapping()
                    .put(TextureSlot.SIDE, blockTexture(spec.model.sideTexture!!))
                    .put(TextureSlot.TOP, blockTexture(spec.model.topTexture!!))
                    .put(TextureSlot.BOTTOM, blockTexture(spec.model.bottomTexture!!)),
                blockModels.modelOutput,
            )
            blockModels.blockStateOutput.accept(simpleBlock(block, model))
            delegateItemModel(blockModels, block, model)
        }

        BlockModelSpec.Kind.COLUMN -> {
            val model = ModelTemplates.CUBE_COLUMN.create(
                block,
                TextureMapping.column(
                    blockTexture(spec.model.sideTexture!!),
                    blockTexture(spec.model.topTexture!!),
                ),
                blockModels.modelOutput,
            )
            blockModels.blockStateOutput.accept(axisAlignedPillarBlock(block, model))
            delegateItemModel(blockModels, block, model)
        }
    }
}

internal fun generateSimplePlantModel(
    spec: SimplePlantSpec,
    blockModels: BlockModelGenerators,
) {
    val block = ModBlocks.getBlockByName("block.${DecIsland.MOD_ID}.${spec.name}").value()
    if (spec.name == "bracken_crop") {
        val model = ModelTemplates.CROP.create(
            block,
            TextureMapping.crop(blockTexture(spec.textureName)),
            blockModels.modelOutput,
        )
        blockModels.blockStateOutput.accept(simpleBlock(block, model))
        return
    }
    val model = ModelTemplates.CROSS.create(
        block,
        TextureMapping.cross(blockTexture(spec.textureName)),
        blockModels.modelOutput,
    )
    blockModels.blockStateOutput.accept(simpleBlock(block, model))
    if (block.asItem() != Items.AIR) {
        ModelTemplates.FLAT_ITEM.create(
            ModelLocationUtils.getModelLocation(block.asItem()),
            TextureMapping.layer0(blockTexture(spec.textureName)),
            blockModels.modelOutput,
        )
    }
}

internal fun generateSimpleCropModel(
    spec: SimpleCropSpec,
    blockModels: BlockModelGenerators,
) {
    val block = ModBlocks.getBlockByName("block.${DecIsland.MOD_ID}.${spec.name}").value()
    if (spec.crossModel) {
        createSimpleFlatItemModel(blockModels, spec.seedItem.get().asItem())
        val stageModels = mutableMapOf<Int, ResourceLocation>()
        blockModels.blockStateOutput.accept(
            MultiVariantGenerator.multiVariant(block).with(
                PropertyDispatch.property(CropBlock.AGE).generate { age ->
                    val stage = spec.ageToModelStage[age.toInt()]
                    val model = stageModels.getOrPut(stage) {
                        val suffix = "_stage$stage"
                        ModelTemplates.CROSS.createWithSuffix(
                            block,
                            suffix,
                            TextureMapping.cross(TextureMapping.getBlockTexture(block, suffix)),
                            blockModels.modelOutput,
                        )
                    }
                    Variant.variant().with(VariantProperties.MODEL, model)
                },
            ),
        )
    } else {
        createCropBlockModel(blockModels, block, CropBlock.AGE, spec.ageToModelStage)
    }
}

internal fun blockTexture(name: String): ResourceLocation =
    if (':' in name) {
        val (namespace, path) = name.split(':', limit = 2)
        ResourceLocation.fromNamespaceAndPath(namespace, "block/$path")
    } else {
        ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "block/$name")
    }

internal fun generateSimpleBlockLoot(
    spec: SimpleBlockSpec,
    lootTables: ModBlockLootTablesProvider,
) {
    val block = ModBlocks.getBlockByName("block.${DecIsland.MOD_ID}.${spec.name}").value()
    if (block is CrateBlock) {
        lootTables.addCrateDrop(block, spec.name)
        return
    }
    val dropItem = spec.loot.dropItem?.get()
    when {
        spec.loot.noDrop -> lootTables.addNoDrop(block)
        spec.loot.weighted != null ->
            lootTables.addWeightedDrop(
                block,
                spec.loot.weighted.map { Triple(it.item.get(), it.weight, it.maxCount) },
            )
        spec.loot.chance != null && dropItem != null -> lootTables.addChanceDrop(block, dropItem, spec.loot.chance)
        dropItem == null -> lootTables.addDropSelf(block)
        spec.loot.silkTouch -> lootTables.addSilkTouchRangeDrop(block, dropItem, spec.loot.minCount, spec.loot.maxCount)
        spec.loot.minCount == 1.0f && spec.loot.maxCount == 1.0f -> lootTables.addSingleItemDrop(block, dropItem)
        else -> lootTables.addRangeDrop(block, dropItem, spec.loot.minCount, spec.loot.maxCount)
    }
}

internal fun generateSimpleCropLoot(
    spec: SimpleCropSpec,
    lootTables: ModBlockLootTablesProvider,
) {
    val block = ModBlocks.getBlockByName("block.${DecIsland.MOD_ID}.${spec.name}").value()
    lootTables.addCropDrop(
        block,
        spec.cropItem.get().asItem(),
        spec.seedItem.get().asItem(),
        LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
            .setProperties(
                StatePropertiesPredicate.Builder.properties()
                    .hasProperty(CropBlock.AGE, CropBlock.MAX_AGE),
            ),
    )
}

internal fun generateCornCropModel(blockModels: BlockModelGenerators) {
    val block = ModBlocks.getBlockByName("block.${DecIsland.MOD_ID}.corn_crop").value()
    createSimpleFlatItemModel(blockModels, Crop.CORN_SEEDS.get().asItem())
    val stageModels = mutableMapOf<String, ResourceLocation>()
    blockModels.blockStateOutput.accept(
        MultiVariantGenerator.multiVariant(block).with(
            PropertyDispatch.properties(CornCropBlock.AGE, DoublePlantBlock.HALF).generate { age, half ->
                val stage =
                    if (half == DoubleBlockHalf.UPPER) {
                        age.toInt().coerceAtMost(CornCropBlock.UPPER_MAX_AGE)
                    } else {
                        age.toInt()
                    }
                val halfName = if (half == DoubleBlockHalf.UPPER) "upper" else "lower"
                val suffix = "_${halfName}_stage$stage"
                val model = stageModels.getOrPut(suffix) {
                    val textureMapping = TextureMapping.cross(TextureMapping.getBlockTexture(block, suffix))
                    ModelTemplates.CROSS.createWithSuffix(block, suffix, textureMapping, blockModels.modelOutput)
                }
                Variant.variant().with(VariantProperties.MODEL, model)
            },
        ),
    )
}

// 1.21.1 ports of BlockModelGenerators' private/package-private helpers built on the public data-model classes.
internal fun simpleBlock(block: Block, modelLocation: ResourceLocation): MultiVariantGenerator =
    MultiVariantGenerator.multiVariant(block, Variant.variant().with(VariantProperties.MODEL, modelLocation))

internal fun axisAlignedPillarBlock(block: Block, modelLocation: ResourceLocation): MultiVariantGenerator =
    MultiVariantGenerator.multiVariant(block, Variant.variant().with(VariantProperties.MODEL, modelLocation))
        .with(
            PropertyDispatch.property(BlockStateProperties.AXIS)
                .select(Direction.Axis.Y, Variant.variant())
                .select(Direction.Axis.Z, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R90))
                .select(
                    Direction.Axis.X,
                    Variant.variant()
                        .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90),
                ),
        )

internal fun delegateItemModel(blockModels: BlockModelGenerators, block: Block, modelLocation: ResourceLocation) {
    blockModels.modelOutput.accept(ModelLocationUtils.getModelLocation(block.asItem()), DelegatedModel(modelLocation))
}

internal fun createSimpleFlatItemModel(blockModels: BlockModelGenerators, item: Item) {
    ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(item), TextureMapping.layer0(item), blockModels.modelOutput)
}

internal fun createCropBlockModel(
    blockModels: BlockModelGenerators,
    cropBlock: Block,
    ageProperty: IntegerProperty,
    ageToVisualStageMapping: IntArray,
) {
    require(ageProperty.possibleValues.size == ageToVisualStageMapping.size)
    val stageModels = mutableMapOf<Int, ResourceLocation>()
    val propertyDispatch = PropertyDispatch.property(ageProperty).generate { age ->
        val stage = ageToVisualStageMapping[age.toInt()]
        val model = stageModels.getOrPut(stage) {
            val suffix = "_stage$stage"
            ModelTemplates.CROP.createWithSuffix(
                cropBlock,
                suffix,
                TextureMapping.crop(TextureMapping.getBlockTexture(cropBlock, suffix)),
                blockModels.modelOutput,
            )
        }
        Variant.variant().with(VariantProperties.MODEL, model)
    }
    createSimpleFlatItemModel(blockModels, cropBlock.asItem())
    blockModels.blockStateOutput.accept(MultiVariantGenerator.multiVariant(cropBlock).with(propertyDispatch))
}

internal fun generateCornCropLoot(lootTables: ModBlockLootTablesProvider) {
    val block = ModBlocks.getBlockByName("block.${DecIsland.MOD_ID}.corn_crop").value()
    lootTables.addCornCropDrop(block, Food.CORN.get())
}


