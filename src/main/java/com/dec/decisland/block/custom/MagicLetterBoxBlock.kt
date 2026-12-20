package com.dec.decisland.block.custom

import com.dec.decisland.item.category.Gift
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.server.level.ServerLevel
import net.minecraft.util.RandomSource
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.ItemInteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.context.BlockPlaceContext
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.StateDefinition
import net.minecraft.world.level.block.state.properties.BlockStateProperties
import net.minecraft.world.level.block.state.properties.BooleanProperty
import net.minecraft.world.phys.BlockHitResult

class MagicLetterBoxBlock(properties: BlockBehaviour.Properties) : Block(properties) {
    companion object { val HAS_LETTER: BooleanProperty = BooleanProperty.create("has_letter") }

    init { registerDefaultState(stateDefinition.any().setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH).setValue(HAS_LETTER, false)) }

    override fun createBlockStateDefinition(builder: StateDefinition.Builder<Block, BlockState>) {
        builder.add(BlockStateProperties.HORIZONTAL_FACING, HAS_LETTER)
    }

    override fun getStateForPlacement(context: BlockPlaceContext): BlockState =
        defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, context.horizontalDirection.opposite)

    override fun isRandomlyTicking(state: BlockState): Boolean = !state.getValue(HAS_LETTER)

    override fun randomTick(state: BlockState, level: ServerLevel, pos: BlockPos, random: RandomSource) {
        if (!state.getValue(HAS_LETTER) && random.nextInt(6) == 0) {
            level.setBlock(pos, state.setValue(HAS_LETTER, true), UPDATE_ALL)
        }
    }

    private fun takeLetter(state: BlockState, level: Level, pos: BlockPos, player: Player): Boolean {
        if (!state.getValue(HAS_LETTER)) return false
        if (!level.isClientSide) {
            level.setBlock(pos, state.setValue(HAS_LETTER, false), UPDATE_ALL)
            val scroll = ItemStack(Gift.MAGIC_SCROLL_BLUE.get())
            if (!player.addItem(scroll)) popResource(level, pos, scroll)
        }
        return true
    }

    override fun useItemOn(
        stack: ItemStack, state: BlockState, level: Level, pos: BlockPos,
        player: Player, hand: InteractionHand, hitResult: BlockHitResult,
    ): ItemInteractionResult = if (takeLetter(state, level, pos, player))
        ItemInteractionResult.sidedSuccess(level.isClientSide) else ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION

    override fun useWithoutItem(
        state: BlockState, level: Level, pos: BlockPos, player: Player, hitResult: BlockHitResult,
    ): InteractionResult = if (takeLetter(state, level, pos, player))
        InteractionResult.sidedSuccess(level.isClientSide) else InteractionResult.PASS
}
