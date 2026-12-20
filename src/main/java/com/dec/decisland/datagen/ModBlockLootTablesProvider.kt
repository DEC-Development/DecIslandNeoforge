package com.dec.decisland.datagen

import com.dec.decisland.block.BlockConfig
import com.dec.decisland.block.ModBlocks
import com.dec.decisland.block.custom.CornCropBlock
import com.dec.decisland.block.custom.CrateBlock
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.core.Holder
import net.minecraft.core.HolderLookup
import net.minecraft.data.loot.BlockLootSubProvider
import net.minecraft.world.flag.FeatureFlags
import net.minecraft.world.item.Item
import net.minecraft.world.level.ItemLike
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.DoublePlantBlock
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf
import net.minecraft.world.level.storage.loot.LootTable
import net.minecraft.world.level.storage.loot.entries.LootItem
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction
import net.minecraft.world.level.storage.loot.functions.SetItemDamageFunction
import net.minecraft.world.level.storage.loot.functions.EnchantWithLevelsFunction
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator
import net.minecraft.world.level.storage.loot.LootPool
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition
import net.minecraft.advancements.critereon.StatePropertiesPredicate
import java.util.function.Function

class ModBlockLootTablesProvider(registries: HolderLookup.Provider) :
    BlockLootSubProvider(setOf(), FeatureFlags.DEFAULT_FLAGS, registries) {
    private val lootRegistries = registries
    override fun generate() {
        ModBlocks.BLOCKS.getEntries().forEach { block ->
            val config: BlockConfig = BlockConfig.getConfig(block.value()) ?: return@forEach
            config.blockLootTableGenerator.accept(this)
        }
    }

    override fun getKnownBlocks(): Iterable<Block> =
        Iterable { ModBlocks.BLOCKS.getEntries().map(Holder<Block>::value).iterator() }

    override fun dropSelf(block: Block) {
        super.dropSelf(block)
    }

    fun addDropSelf(block: Block) {
        super.dropSelf(block)
    }

    fun addSingleItemDrop(
        block: Block,
        item: ItemLike,
    ) {
        super.add(block, createSingleItemTable(item))
    }

    fun addTallDrop(block: Block, item: ItemLike, min: Float = 1.0f, max: Float = 1.0f) {
        super.add(
            block,
            LootTable.lootTable().withPool(
                LootPool.lootPool().setRolls(ConstantValue.exactly(1.0f))
                    .add(LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max)))),
            ),
        )
    }

    fun addRangeDrop(
        block: Block,
        item: ItemLike,
        min: Float,
        max: Float,
    ) {
        super.add(block, createSingleItemTable(item, UniformGenerator.between(min, max)))
    }

    fun addSilkTouchRangeDrop(
        block: Block,
        item: ItemLike,
        min: Float,
        max: Float,
    ) {
        super.add(block, createSingleItemTableWithSilkTouch(block, item, UniformGenerator.between(min, max)))
    }

    fun addNoDrop(block: Block) {
        super.add(block, LootTable.lootTable())
    }

    fun addChanceDrop(
        block: Block,
        item: ItemLike,
        chance: Float,
    ) {
        super.add(
            block,
            LootTable.lootTable().withPool(
                LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1.0f))
                    .add(LootItem.lootTableItem(item))
                    .`when`(LootItemRandomChanceCondition.randomChance(chance)),
            ),
        )
    }

    fun addWeightedDrop(
        block: Block,
        entries: List<Triple<ItemLike, Int, Int>>,
    ) {
        val pool = LootPool.lootPool().setRolls(ConstantValue.exactly(1.0f))
        entries.forEach { (item, weight, maxCount) ->
            val entry = LootItem.lootTableItem(item).setWeight(weight)
            if (maxCount > 1) {
                entry.apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0f, maxCount.toFloat())))
            }
            pool.add(entry)
        }
        super.add(block, LootTable.lootTable().withPool(pool))
    }

    fun addCrateDrop(block: Block, crate: String) {
        val rewards = requireNotNull(CrateLootData.entries[crate]) { "Unknown crate: $crate" }
        val unlocked = LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
            .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(CrateBlock.UNLOCKED, true))
        val pool = LootPool.lootPool().setRolls(ConstantValue.exactly(1.0f)).`when`(unlocked)
        rewards.forEach { reward ->
            val id = ResourceLocation.parse(reward.item)
            val item = BuiltInRegistries.ITEM.getOptional(id).orElseThrow { IllegalArgumentException("Missing crate reward: $id") }
            val entry = LootItem.lootTableItem(item).setWeight(reward.weight)
            if (reward.min != 1 || reward.max != 1) {
                entry.apply(SetItemCountFunction.setCount(UniformGenerator.between(reward.min.toFloat(), reward.max.toFloat())))
            }
            if (reward.damage > 0f) {
                entry.apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.0f, reward.damage)))
            }
            if (reward.enchantLevel > 0) {
                entry.apply(EnchantWithLevelsFunction.enchantWithLevels(lootRegistries, ConstantValue.exactly(reward.enchantLevel.toFloat())))
            }
            pool.add(entry)
        }
        add(block, LootTable.lootTable().withPool(pool))
    }

    override fun add(block: Block, factory: Function<Block, LootTable.Builder>) {
        super.add(block, factory)
    }

    override fun add(block: Block, builder: LootTable.Builder) {
        super.add(block, builder)
    }

    fun addCropDrop(
        block: Block,
        cropItem: Item,
        seedItem: Item,
        condition: LootItemCondition.Builder,
    ) {
        super.add(block, createCropDrops(block, cropItem, seedItem, condition))
    }

    fun addCornCropDrop(
        block: Block,
        item: ItemLike,
    ) {
        val matureLower = LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
            .setProperties(
                StatePropertiesPredicate.Builder.properties()
                    .hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER)
                    .hasProperty(CornCropBlock.AGE, CornCropBlock.LOWER_MAX_AGE),
            )
        val matureUpper = LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
            .setProperties(
                StatePropertiesPredicate.Builder.properties()
                    .hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER)
                    .hasProperty(CornCropBlock.AGE, CornCropBlock.UPPER_MAX_AGE),
            )
        super.add(
            block,
            LootTable.lootTable().withPool(
                LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1.0f))
                    .add(
                        LootItem.lootTableItem(item)
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0f, 3.0f))),
                    )
                    .`when`(AnyOfCondition.anyOf().or(matureLower).or(matureUpper)),
            ),
        )
    }
}
