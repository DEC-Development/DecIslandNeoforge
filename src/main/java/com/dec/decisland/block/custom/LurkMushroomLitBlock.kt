package com.dec.decisland.block.custom

import com.dec.decisland.block.ModBlocks
import com.dec.decisland.block.category.SimplePlant
import net.minecraft.core.BlockPos
import net.minecraft.server.level.ServerLevel
import net.minecraft.util.RandomSource
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState

/** The lit Bedrock mushroom switches back to the ordinary mushroom after 3–5 seconds. */
class LurkMushroomLitBlock(properties: BlockBehaviour.Properties) : SimplePlantBlock(
    properties,
    ModBlocks.placementOfPaths("end_stone", "lurk_end_stone"),
    10.0,
    9.0,
) {
    override fun onPlace(state: BlockState, level: Level, pos: BlockPos, oldState: BlockState, movedByPiston: Boolean) {
        super.onPlace(state, level, pos, oldState, movedByPiston)
        if (!level.isClientSide && oldState.block !== this) {
            level.scheduleTick(pos, this, 60 + level.random.nextInt(41))
        }
    }

    override fun tick(state: BlockState, level: ServerLevel, pos: BlockPos, random: RandomSource) {
        if (!level.getBlockState(pos).`is`(this)) return
        val nearby = level.players().any { player ->
            val center = player.blockPosition()
            kotlin.math.abs(center.x - pos.x) <= 5 &&
                kotlin.math.abs(center.y - pos.y) <= 5 &&
                kotlin.math.abs(center.z - pos.z) <= 5
        }
        if (nearby) level.scheduleTick(pos, this, 60 + random.nextInt(41))
        else level.setBlock(pos, SimplePlant.LURK_MUSHROOM.get().defaultBlockState(), UPDATE_ALL)
    }

    override fun isRandomlyTicking(state: BlockState): Boolean = true

    override fun randomTick(state: BlockState, level: ServerLevel, pos: BlockPos, random: RandomSource) {
        if (!level.blockTicks.hasScheduledTick(pos, this)) {
            level.scheduleTick(pos, this, 60 + random.nextInt(41))
        }
    }
}
