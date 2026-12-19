package com.dec.decisland.block.custom

import com.mojang.serialization.MapCodec
import net.minecraft.core.BlockPos
import net.minecraft.server.level.ServerLevel
import net.minecraft.util.RandomSource
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.StateDefinition
import net.minecraft.world.level.block.state.properties.IntegerProperty

class IceRopeBlock(properties: BlockBehaviour.Properties) : Block(properties) {
    init { registerDefaultState(stateDefinition.any().setValue(STAGE, 0)) }
    override fun codec(): MapCodec<IceRopeBlock> = CODEC
    override fun createBlockStateDefinition(builder: StateDefinition.Builder<Block, BlockState>) { builder.add(STAGE) }

    override fun onPlace(state: BlockState, level: Level, pos: BlockPos, oldState: BlockState, movedByPiston: Boolean) {
        super.onPlace(state, level, pos, oldState, movedByPiston)
        if (!level.isClientSide && oldState.block !== this) scheduleNext(level, pos, 0)
    }

    override fun tick(state: BlockState, level: ServerLevel, pos: BlockPos, random: RandomSource) {
        val stage = state.getValue(STAGE)
        if (stage == 2) level.removeBlock(pos, false)
        else {
            level.setBlock(pos, state.setValue(STAGE, stage + 1), 3)
            scheduleNext(level, pos, stage + 1)
        }
    }

    override fun isRandomlyTicking(state: BlockState): Boolean = true
    override fun randomTick(state: BlockState, level: ServerLevel, pos: BlockPos, random: RandomSource) {
        if (!level.blockTicks.hasScheduledTick(pos, this)) scheduleNext(level, pos, state.getValue(STAGE))
    }

    companion object {
        val CODEC: MapCodec<IceRopeBlock> = simpleCodec(::IceRopeBlock)
        val STAGE: IntegerProperty = IntegerProperty.create("stage", 0, 2)

        private fun scheduleNext(level: Level, pos: BlockPos, stage: Int) {
            val seconds = when (stage) { 0 -> 20 to 30; 1 -> 10 to 20; else -> 5 to 10 }
            level.scheduleTick(pos, level.getBlockState(pos).block, (seconds.first + level.random.nextInt(seconds.second - seconds.first + 1)) * 20)
        }
    }
}
