package com.dec.decisland.block.custom

import com.mojang.serialization.MapCodec
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.world.item.context.BlockPlaceContext
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.DoublePlantBlock
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.StateDefinition
import net.minecraft.world.level.block.state.properties.BlockStateProperties
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf
import net.minecraft.world.phys.shapes.CollisionContext
import net.minecraft.world.phys.shapes.Shapes
import net.minecraft.world.phys.shapes.VoxelShape

class TallDecorationBlock(properties: BlockBehaviour.Properties, private val fence: Boolean) : DoublePlantBlock(properties) {
    init {
        registerDefaultState(defaultBlockState().setValue(HALF, DoubleBlockHalf.LOWER).setValue(FACING, Direction.NORTH))
    }

    override fun codec(): MapCodec<TallDecorationBlock> = if (fence) FENCE_CODEC else VASE_CODEC

    override fun createBlockStateDefinition(builder: StateDefinition.Builder<Block, BlockState>) {
        builder.add(FACING)
        super.createBlockStateDefinition(builder)
    }

    override fun getStateForPlacement(context: BlockPlaceContext): BlockState? =
        super.getStateForPlacement(context)?.setValue(FACING, context.horizontalDirection.opposite)

    override fun mayPlaceOn(state: BlockState, level: BlockGetter, pos: BlockPos): Boolean =
        state.isFaceSturdy(level, pos, Direction.UP)

    override fun getShape(state: BlockState, level: BlockGetter, pos: BlockPos, context: CollisionContext): VoxelShape {
        if (!fence) return if (state.getValue(HALF) == DoubleBlockHalf.UPPER)
            Shapes.box(0.0, 0.0, 0.0, 1.0, 5.0 / 16.0, 1.0) else Shapes.block()
        val upper = state.getValue(HALF) == DoubleBlockHalf.UPPER
        val height = if (upper) 9.0 / 16.0 else 1.0
        return when (state.getValue(FACING).axis) {
            Direction.Axis.X -> Shapes.box(6.0 / 16.0, 0.0, 0.0, 10.0 / 16.0, height, 1.0)
            else -> Shapes.box(0.0, 0.0, 6.0 / 16.0, 1.0, height, 10.0 / 16.0)
        }
    }

    override fun getCollisionShape(state: BlockState, level: BlockGetter, pos: BlockPos, context: CollisionContext): VoxelShape =
        getShape(state, level, pos, context)

    companion object {
        val FENCE_CODEC: MapCodec<TallDecorationBlock> = simpleCodec { properties -> TallDecorationBlock(properties, true) }
        val VASE_CODEC: MapCodec<TallDecorationBlock> = simpleCodec { properties -> TallDecorationBlock(properties, false) }
        val FACING = BlockStateProperties.HORIZONTAL_FACING
    }
}
