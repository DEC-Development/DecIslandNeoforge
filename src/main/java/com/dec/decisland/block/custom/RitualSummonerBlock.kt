package com.dec.decisland.block.custom

import com.dec.decisland.DecIsland
import com.dec.decisland.network.Networking
import net.minecraft.core.BlockPos
import net.minecraft.core.particles.ParticleTypes
import net.minecraft.network.chat.Component
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerLevel
import net.minecraft.sounds.SoundEvents
import net.minecraft.sounds.SoundSource
import net.minecraft.util.RandomSource
import net.minecraft.world.InteractionHand
import net.minecraft.world.ItemInteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.StateDefinition
import net.minecraft.world.level.block.state.properties.IntegerProperty
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.Vec3

/** Block-side ritual flow. Entity implementations are registered independently. */
class RitualSummonerBlock(properties: BlockBehaviour.Properties, private val ritual: Ritual) : Block(properties) {
    data class Ritual(val unlockItem: String?, val activateItem: String, val summonItem: String, val entityId: String)

    companion object {
        val PHASE: IntegerProperty = IntegerProperty.create("phase", 0, 2)
        val RITUALS = mapOf(
            "ash_summoner" to Ritual("ash_key", "challenge_of_ash", "iron_key", "ash_knight"),
            "abyssal_summoner" to Ritual("iron_key", "dark_stone", "iron_key", "abyssal_controller"),
            "bat_summoner" to Ritual(null, "bat_bait", "iron_key", "predators"),
            "deep_summoner" to Ritual(null, "book_of_deep", "iron_key", "host_of_deep"),
            "enchanted_summoner" to Ritual(null, "dark_pearl", "iron_key", "enchant_illager"),
            "everlasting_winter_summoner" to Ritual("frozen_power", "ice_ingot", "iron_key", "everlasting_winter_ghast"),
            "forest_summoner" to Ritual(null, "nature_essence", "iron_key", "leaves_golem"),
            "plain_tower_summoner" to Ritual(null, "lapis_lazuli", "mysterious_key", "king_of_pillager"),
            "soul_summoner" to Ritual(null, "entity_soul", "soul_key", "escaped_soul"),
        )
    }

    init { registerDefaultState(stateDefinition.any().setValue(PHASE, if (ritual.unlockItem == null) 1 else 0)) }

    override fun createBlockStateDefinition(builder: StateDefinition.Builder<Block, BlockState>) { builder.add(PHASE) }

    private fun matches(stack: ItemStack, name: String): Boolean {
        val id = ResourceLocation.fromNamespaceAndPath(if (name == "lapis_lazuli") "minecraft" else DecIsland.MOD_ID, name)
        return BuiltInRegistries.ITEM.getOptional(id).map(stack::`is`).orElse(false)
    }

    private fun schedule(level: Level, pos: BlockPos) {
        if (!level.isClientSide) level.scheduleTick(pos, this, 12000 + level.random.nextInt(12001))
    }

    override fun onPlace(state: BlockState, level: Level, pos: BlockPos, oldState: BlockState, movedByPiston: Boolean) {
        super.onPlace(state, level, pos, oldState, movedByPiston)
        if (oldState.block !== this && state.getValue(PHASE) == 1) schedule(level, pos)
    }

    override fun tick(state: BlockState, level: ServerLevel, pos: BlockPos, random: RandomSource) {
        if (level.getBlockState(pos).`is`(this) && state.getValue(PHASE) == 1) activate(level, pos, state)
    }

    private fun activate(level: Level, pos: BlockPos, state: BlockState) {
        level.setBlock(pos, state.setValue(PHASE, 2), UPDATE_ALL)
        level.playSound(null, pos, SoundEvents.CONDUIT_ACTIVATE, SoundSource.BLOCKS, 1f, 1f)
    }

    private fun canUnlockAbyss(level: Level, pos: BlockPos): Boolean {
        // The Bedrock command uses twelve `unless block` clauses. Keep that exact condition.
        val offsets = listOf(3 to 53, 2 to 47, 3 to 41)
        val scale = BuiltInRegistries.BLOCK.getOptional(ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "scale_block")).orElse(null)
            ?: return false
        return offsets.all { (radius, y) ->
            listOf(radius to radius, -radius to radius, radius to -radius, -radius to -radius).all { (x, z) ->
                !level.getBlockState(BlockPos(pos.x + x, y, pos.z + z)).`is`(scale)
            }
        }
    }

    private fun clearRegion(level: ServerLevel, origin: BlockPos, minX: Int, minY: Int, minZ: Int, maxX: Int, maxY: Int, maxZ: Int, preserveOrigin: Boolean = true) {
        for (x in minX..maxX) for (y in minY..maxY) for (z in minZ..maxZ) {
            val target = origin.offset(x, y, z)
            if ((!preserveOrigin || target != origin) && level.hasChunkAt(target) && !level.getBlockState(target).isAir) level.destroyBlock(target, true)
        }
    }

    private fun afterSummon(level: ServerLevel, pos: BlockPos) {
        val center = Vec3.atCenterOf(pos)
        when (ritual.entityId) {
            "host_of_deep" -> {
                clearRegion(level, pos, -4, -1, -4, -3, 5, 4)
                clearRegion(level, pos, 0, -1, 3, 4, 5, 4)
                clearRegion(level, pos, 3, -1, -4, 4, 5, 0)
                clearRegion(level, pos, 0, -1, -4, 0, 5, -3)
                clearRegion(level, pos, -2, 0, -2, -1, 5, 2)
                clearRegion(level, pos, 0, 0, 1, 2, 5, 2)
                clearRegion(level, pos, 1, 0, -2, 2, 5, 0)
                clearRegion(level, pos, 0, 0, -2, 0, 5, -1)
                clearRegion(level, pos, 0, 1, 0, 0, 5, 0)
                for (x in -1..1) for (z in -1..1) {
                    val below = pos.offset(x, -1, z)
                    if (level.getBlockState(below).isAir) level.setBlock(below, Blocks.CRIMSON_NYLIUM.defaultBlockState(), UPDATE_ALL)
                }
            }
            "enchant_illager" -> {
                clearRegion(level, pos, -2, 0, -2, -1, 5, 2)
                clearRegion(level, pos, 0, 0, 1, 2, 5, 2)
                clearRegion(level, pos, 1, 0, -2, 2, 5, 0)
                clearRegion(level, pos, 0, 0, -2, 0, 5, -1)
                clearRegion(level, pos, 0, 1, 0, 0, 5, 0)
            }
            "leaves_golem" -> {
                clearRegion(level, pos, -2, 0, -2, 2, 0, 2)
                clearRegion(level, pos, -3, 1, -3, 3, 1, 3)
                clearRegion(level, pos, -5, 2, -5, 5, 6, 5)
            }
            "king_of_pillager" -> {
                clearRegion(level, pos, -4, 0, -4, -1, 9, 4)
                clearRegion(level, pos, 0, 0, 1, 4, 9, 4)
                clearRegion(level, pos, 1, 0, -4, 4, 9, 0)
                clearRegion(level, pos, 0, 0, -4, 0, 9, -1)
                clearRegion(level, pos, 0, 1, 0, 0, 9, 0)
            }
            "escaped_soul" -> {
                for ((x, z) in listOf(24 to 0, -24 to 0, 0 to 24, 0 to -24, 17 to 17, -17 to -17, 17 to -17, -17 to 17))
                    clearRegion(level, pos.offset(x, 3, z), -1, 0, -1, 1, 6, 1, preserveOrigin = false)
            }
            "everlasting_winter_ghast" -> for (x in -4..4) for (z in -4..4) {
                val below = pos.offset(x, -1, z)
                if (level.getBlockState(below).isAir) level.setBlock(below, Blocks.SNOW.defaultBlockState(), UPDATE_ALL)
            }
        }
        when (ritual.entityId) {
            "ash_knight" -> emit(level, "ash_spawn_particle", center.add(0.0, 1.0, 0.0))
            "predators" -> {
                emit(level, "bat_dust_rising_particle", center)
                emit(level, "bat_dust_spurt_big_particle", center.add(0.0, 15.0, 0.0))
            }
            "host_of_deep" -> emit(level, "host_of_deep_spawn_particle", center.add(0.0, 1.0, 0.0))
            "escaped_soul" -> emit(level, "ghost_spurt_big_particle", center.add(0.0, 1.0, 0.0))
        }
        level.players().forEach { it.sendSystemMessage(Component.translatable("text.decisland.summon_${ritual.entityId}")) }
    }

    private fun emit(level: ServerLevel, name: String, position: Vec3) {
        Networking.sendBedrockEmitterToNearby(level, ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, name), position, 96.0, 2)
    }

    override fun useItemOn(
        stack: ItemStack, state: BlockState, level: Level, pos: BlockPos,
        player: Player, hand: InteractionHand, hitResult: BlockHitResult,
    ): ItemInteractionResult {
        if (hand != InteractionHand.MAIN_HAND) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION
        val phase = state.getValue(PHASE)
        val reagent = when (phase) {
            0 -> ritual.unlockItem ?: return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION
            1 -> ritual.activateItem
            else -> ritual.summonItem
        }
        if (!matches(stack, reagent)) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION
        if (level is ServerLevel) {
            when (phase) {
                0 -> {
                    if (ritual.entityId == "abyssal_controller" && !canUnlockAbyss(level, pos)) {
                        player.displayClientMessage(Component.translatable("text.decisland.abyssal_summoner_unlock_fail"), true)
                        level.playSound(null, pos, SoundEvents.ANVIL_BREAK, SoundSource.BLOCKS, 1f, 1f)
                        return ItemInteractionResult.FAIL
                    }
                    level.setBlock(pos, state.setValue(PHASE, 1), UPDATE_ALL)
                    schedule(level, pos)
                    level.sendParticles(ParticleTypes.CRIT, pos.x + 0.5, pos.y + 0.5, pos.z + 0.5, 12, 0.3, 0.3, 0.3, 0.02)
                }
                1 -> {
                    activate(level, pos, state)
                    if (!player.isCreative) stack.shrink(1)
                }
                else -> {
                    val type = BuiltInRegistries.ENTITY_TYPE.getOptional(ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, ritual.entityId))
                        .orElse(null) ?: return ItemInteractionResult.FAIL
                    val entity = type.create(level) ?: return ItemInteractionResult.FAIL
                    val spawnHeight = if (ritual.entityId == "predators") 15.0 else 1.0
                    entity.moveTo(pos.x + 0.5, pos.y + spawnHeight, pos.z + 0.5)
                    if (!level.addFreshEntity(entity)) return ItemInteractionResult.FAIL
                    level.setBlock(pos, state.setValue(PHASE, 1), UPDATE_ALL)
                    schedule(level, pos)
                    if (!player.isCreative) stack.shrink(1)
                    level.playSound(null, pos, SoundEvents.CONDUIT_ACTIVATE, SoundSource.BLOCKS, 1f, 1f)
                    afterSummon(level, pos)
                }
            }
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide)
    }
}
