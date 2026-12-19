package com.dec.decisland.block.custom

import com.mojang.serialization.MapCodec
import net.minecraft.core.BlockPos
import net.minecraft.server.level.ServerLevel
import net.minecraft.sounds.SoundEvents
import net.minecraft.sounds.SoundSource
import net.minecraft.util.RandomSource
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState

/** Bedrock dirt_ghost_block: disappear after its 4–7 second ticking interval. */
class DirtGhostBlock(properties: BlockBehaviour.Properties) : Block(properties) {
    override fun codec(): MapCodec<DirtGhostBlock> = CODEC

    override fun onPlace(state: BlockState, level: Level, pos: BlockPos, oldState: BlockState, movedByPiston: Boolean) {
        super.onPlace(state, level, pos, oldState, movedByPiston)
        if (!level.isClientSide && oldState.block !== this) {
            level.scheduleTick(pos, this, 80 + level.random.nextInt(61))
        }
    }

    override fun tick(state: BlockState, level: ServerLevel, pos: BlockPos, random: RandomSource) {
        disappear(level, pos)
    }

    // Also clears blocks created by older versions that have no scheduled tick.
    override fun isRandomlyTicking(state: BlockState): Boolean = true

    override fun randomTick(state: BlockState, level: ServerLevel, pos: BlockPos, random: RandomSource) {
        if (!level.blockTicks.hasScheduledTick(pos, this)) {
            level.scheduleTick(pos, this, 80 + random.nextInt(61))
        }
    }

    private fun disappear(level: ServerLevel, pos: BlockPos) {
        if (!level.getBlockState(pos).`is`(this)) return
        level.playSound(null, pos, SoundEvents.GRAVEL_BREAK, SoundSource.BLOCKS, 1f, 1f)
        level.removeBlock(pos, false)
    }

    companion object {
        val CODEC: MapCodec<DirtGhostBlock> = simpleCodec(::DirtGhostBlock)
    }
}
