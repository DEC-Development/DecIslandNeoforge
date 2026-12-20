package com.dec.decisland.worldgen

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import net.minecraft.core.BlockPos
import net.minecraft.util.RandomSource
import net.minecraft.world.level.levelgen.placement.PlacementContext
import net.minecraft.world.level.levelgen.placement.PlacementFilter
import net.minecraft.world.level.levelgen.placement.PlacementModifierType

/** Picks one deterministic chunk in each 8 by 8 chunk region. */
class GridCellPlacement(private val salt: Int) : PlacementFilter() {
    companion object {
        val CODEC: MapCodec<GridCellPlacement> = Codec.INT.fieldOf("salt")
            .xmap(::GridCellPlacement, GridCellPlacement::salt)
    }

    override fun shouldPlace(context: PlacementContext, random: RandomSource, pos: BlockPos): Boolean {
        val chunkX = Math.floorDiv(pos.x, 16)
        val chunkZ = Math.floorDiv(pos.z, 16)
        val regionX = Math.floorDiv(chunkX, 8)
        val regionZ = Math.floorDiv(chunkZ, 8)
        val seed = context.level.seed xor (regionX.toLong() * 341873128712L) xor
            (regionZ.toLong() * 132897987541L) xor salt.toLong()
        val regionRandom = RandomSource.create(seed)
        val selectedX = regionRandom.nextInt(8)
        val selectedZ = regionRandom.nextInt(8)
        return Math.floorMod(chunkX, 8) == selectedX && Math.floorMod(chunkZ, 8) == selectedZ
    }

    override fun type(): PlacementModifierType<*> = ModWorldgen.GRID_CELL_PLACEMENT.get()
}
