package com.dec.decisland.block.custom

import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.core.particles.ParticleTypes
import net.minecraft.server.level.ServerLevel
import net.minecraft.util.RandomSource
import net.minecraft.world.InteractionHand
import net.minecraft.world.ItemInteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.StateDefinition
import net.minecraft.world.level.block.state.properties.IntegerProperty
import net.minecraft.world.phys.BlockHitResult

class FleshBlock(properties: BlockBehaviour.Properties) : Block(properties) {
    companion object { val AGE: IntegerProperty = IntegerProperty.create("age", 0, 15) }

    init { registerDefaultState(stateDefinition.any().setValue(AGE, 0)) }

    override fun createBlockStateDefinition(builder: StateDefinition.Builder<Block, BlockState>) { builder.add(AGE) }

    override fun isRandomlyTicking(state: BlockState): Boolean = true

    override fun randomTick(state: BlockState, level: ServerLevel, pos: BlockPos, random: RandomSource) {
        if (random.nextInt(5) == 0) spread(state, level, pos, random)
        else level.setBlock(pos, state.setValue(AGE, (state.getValue(AGE) + 1).coerceAtMost(15)), UPDATE_ALL)
    }

    private fun spread(state: BlockState, level: ServerLevel, pos: BlockPos, random: RandomSource) {
        val age = state.getValue(AGE)
        if (age >= 15) {
            level.setBlock(pos, Blocks.AIR.defaultBlockState(), UPDATE_ALL)
            return
        }
        val neighbors = Direction.entries.map(pos::relative).filter { level.getBlockState(it).isAir }
        if (neighbors.isNotEmpty()) level.setBlock(neighbors[random.nextInt(neighbors.size)], defaultBlockState().setValue(AGE, age + 1), UPDATE_ALL)
    }

    override fun useItemOn(
        stack: ItemStack, state: BlockState, level: Level, pos: BlockPos,
        player: Player, hand: InteractionHand, hitResult: BlockHitResult,
    ): ItemInteractionResult {
        if (hand != InteractionHand.MAIN_HAND || !stack.`is`(Items.BONE_MEAL)) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION
        if (level is ServerLevel) {
            if (!player.isCreative) stack.shrink(1)
            level.sendParticles(ParticleTypes.HAPPY_VILLAGER, pos.x + 0.5, pos.y + 0.5, pos.z + 0.5, 8, 0.3, 0.3, 0.3, 0.0)
            if (level.random.nextInt(5) == 0) spread(state, level, pos, level.random)
            else level.setBlock(pos, state.setValue(AGE, (state.getValue(AGE) + 1).coerceAtMost(15)), UPDATE_ALL)
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide)
    }
}
