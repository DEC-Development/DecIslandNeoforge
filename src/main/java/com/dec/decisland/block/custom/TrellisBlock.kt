package com.dec.decisland.block.custom

import com.mojang.serialization.MapCodec
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.server.level.ServerLevel
import net.minecraft.util.RandomSource
import net.minecraft.world.InteractionHand
import net.minecraft.world.ItemInteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.item.context.BlockPlaceContext
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.Level
import net.minecraft.world.level.LevelAccessor
import net.minecraft.world.level.LevelReader
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.StateDefinition
import net.minecraft.world.level.block.state.properties.BooleanProperty
import net.minecraft.world.level.block.state.properties.IntegerProperty
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.shapes.CollisionContext
import net.minecraft.world.phys.shapes.Shapes
import net.minecraft.world.phys.shapes.VoxelShape

class TrellisBlock(properties: BlockBehaviour.Properties, private val cover: Boolean) : Block(properties) {
    init { registerDefaultState(stateDefinition.any().setValue(BOTTOM, true).setValue(TOP, true).setValue(CROP, 0).setValue(GROWTH, 0).setValue(MAY_WITHER, false)) }
    override fun codec(): MapCodec<TrellisBlock> = if (cover) COVER_CODEC else UPRIGHT_CODEC
    override fun getStateForPlacement(context: BlockPlaceContext): BlockState = defaultBlockState().let { state ->
        if (cover) state else state
            .setValue(BOTTOM, !isUpright(context.level.getBlockState(context.clickedPos.below()).block))
            .setValue(TOP, !isUpright(context.level.getBlockState(context.clickedPos.above()).block))
    }
    override fun createBlockStateDefinition(builder: StateDefinition.Builder<Block, BlockState>) { builder.add(BOTTOM, TOP, CROP, GROWTH, MAY_WITHER) }
    override fun getShape(state: BlockState, level: BlockGetter, pos: BlockPos, context: CollisionContext): VoxelShape =
        if (cover) Shapes.box(0.0, 13.0/16, 0.0, 1.0, 1.0, 1.0) else Shapes.box(2.0/16, 0.0, 2.0/16, 14.0/16, 1.0, 14.0/16)
    override fun getCollisionShape(state: BlockState, level: BlockGetter, pos: BlockPos, context: CollisionContext): VoxelShape = getShape(state, level, pos, context)
    override fun canSurvive(state: BlockState, level: LevelReader, pos: BlockPos): Boolean {
        if (!cover) return level.getBlockState(pos.below()).let { it.`is`(Blocks.FARMLAND) || isUpright(it.block) }
        return Direction.Plane.HORIZONTAL.any { direction -> isUpright(level.getBlockState(pos.relative(direction)).block) }
    }
    override fun updateShape(state: BlockState, direction: Direction, neighborState: BlockState, level: LevelAccessor, pos: BlockPos, neighborPos: BlockPos): BlockState {
        if (!state.canSurvive(level, pos)) return Blocks.AIR.defaultBlockState()
        if (cover) return state
        val below = isUpright(level.getBlockState(pos.below()).block)
        val above = isUpright(level.getBlockState(pos.above()).block)
        return state.setValue(BOTTOM, !below).setValue(TOP, !above)
    }
    override fun useItemOn(stack: ItemStack, state: BlockState, level: Level, pos: BlockPos, player: Player, hand: InteractionHand, hitResult: BlockHitResult): ItemInteractionResult {
        if (stack.`is`(Items.APPLE) && state.getValue(CROP) == 0 && (!cover && state.getValue(BOTTOM))) {
            if (!level.isClientSide) { level.setBlock(pos, state.setValue(CROP, 1).setValue(GROWTH, 0), 3); stack.consume(1, player) }
            return ItemInteractionResult.SUCCESS
        }
        if (stack.`is`(Items.SHEARS) && state.getValue(CROP) != 0) {
            if (!level.isClientSide) {
                if (state.getValue(CROP) == 2 && !cover) {
                    var above = pos.above()
                    while (isUpright(level.getBlockState(above).block)) {
                        val upper = level.getBlockState(above)
                        level.setBlock(above, upper.setValue(MAY_WITHER, true), 3)
                        above = above.above()
                    }
                }
                level.setBlock(pos, state.setValue(CROP, 0).setValue(GROWTH, 0), 3)
                stack.hurtAndBreak(1, player, if (hand == InteractionHand.MAIN_HAND) net.minecraft.world.entity.EquipmentSlot.MAINHAND else net.minecraft.world.entity.EquipmentSlot.OFFHAND)
            }
            return ItemInteractionResult.SUCCESS
        }
        if (stack.`is`(Items.BONE_MEAL) && state.getValue(CROP) == 1) {
            if (!level.isClientSide) { grow(state, level as ServerLevel, pos); stack.consume(1, player) }
            return ItemInteractionResult.SUCCESS
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hitResult)
    }
    override fun isRandomlyTicking(state: BlockState): Boolean = state.getValue(CROP) == 1
    override fun randomTick(state: BlockState, level: ServerLevel, pos: BlockPos, random: RandomSource) { if (random.nextInt(5) == 0) grow(state, level, pos) }
    private fun grow(state: BlockState, level: ServerLevel, pos: BlockPos) {
        if (state.getValue(MAY_WITHER)) {
            level.setBlock(pos, state.setValue(CROP, 2).setValue(GROWTH, 0), 3)
            for (direction in Direction.Plane.HORIZONTAL) {
                val target = pos.relative(direction)
                val other = level.getBlockState(target)
                if (other.block is TrellisBlock && other.getValue(CROP) == 1)
                    level.setBlock(target, other.setValue(MAY_WITHER, true), 3)
            }
            return
        }
        if (state.getValue(GROWTH) == 0) { level.setBlock(pos, state.setValue(GROWTH, 1), 3); return }
        val options = listOf(pos.above(), pos.north(), pos.south(), pos.east(), pos.west()).filter { target ->
            val other = level.getBlockState(target)
            other.block is TrellisBlock && other.getValue(CROP) == 0
        }
        if (options.isNotEmpty()) {
            val target = options[level.random.nextInt(options.size)]
            val other = level.getBlockState(target)
            level.setBlock(target, other.setValue(CROP, 1).setValue(GROWTH, 0), 3)
        }
    }
    companion object {
        private fun isUpright(block: Block): Boolean = block is TrellisBlock && !block.cover
        val UPRIGHT_CODEC: MapCodec<TrellisBlock> = simpleCodec { TrellisBlock(it, false) }
        val COVER_CODEC: MapCodec<TrellisBlock> = simpleCodec { TrellisBlock(it, true) }
        val BOTTOM: BooleanProperty = BooleanProperty.create("bottom")
        val TOP: BooleanProperty = BooleanProperty.create("top")
        val CROP: IntegerProperty = IntegerProperty.create("crop", 0, 2)
        val GROWTH: IntegerProperty = IntegerProperty.create("growth", 0, 1)
        val MAY_WITHER: BooleanProperty = BooleanProperty.create("may_wither")
    }
}
