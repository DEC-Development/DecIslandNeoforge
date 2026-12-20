package com.dec.decisland.block.custom

import com.dec.decisland.item.category.Material
import net.minecraft.core.BlockPos
import net.minecraft.sounds.SoundEvents
import net.minecraft.sounds.SoundSource
import net.minecraft.world.InteractionHand
import net.minecraft.world.ItemInteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.StateDefinition
import net.minecraft.world.level.block.state.properties.BooleanProperty
import net.minecraft.world.phys.BlockHitResult

class CrateBlock(properties: BlockBehaviour.Properties) : Block(properties) {
    companion object { val UNLOCKED: BooleanProperty = BooleanProperty.create("unlocked") }

    init { registerDefaultState(stateDefinition.any().setValue(UNLOCKED, false)) }

    override fun createBlockStateDefinition(builder: StateDefinition.Builder<Block, BlockState>) {
        builder.add(UNLOCKED)
    }

    override fun useItemOn(
        stack: ItemStack, state: BlockState, level: Level, pos: BlockPos,
        player: Player, hand: InteractionHand, hitResult: BlockHitResult,
    ): ItemInteractionResult {
        if (hand != InteractionHand.MAIN_HAND || state.getValue(UNLOCKED) || !stack.`is`(Material.IRON_KEY.get())) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION
        }
        if (!level.isClientSide) {
            level.setBlock(pos, state.setValue(UNLOCKED, true), UPDATE_ALL)
            level.playSound(null, pos, SoundEvents.ANVIL_LAND, SoundSource.BLOCKS, 1.0f, 1.0f)
            if (!player.isCreative) stack.shrink(1)
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide)
    }
}
