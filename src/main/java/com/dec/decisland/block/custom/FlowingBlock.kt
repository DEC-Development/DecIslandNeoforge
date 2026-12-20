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
import net.minecraft.world.level.block.state.properties.IntegerProperty
import net.minecraft.world.phys.BlockHitResult

class FlowingBlock(properties: BlockBehaviour.Properties) : Block(properties) {
    companion object { val ENERGY: IntegerProperty = IntegerProperty.create("energy", 0, 4) }

    init { registerDefaultState(stateDefinition.any().setValue(ENERGY, 0)) }

    override fun createBlockStateDefinition(builder: StateDefinition.Builder<Block, BlockState>) {
        builder.add(ENERGY)
    }

    override fun useItemOn(
        stack: ItemStack, state: BlockState, level: Level, pos: BlockPos,
        player: Player, hand: InteractionHand, hitResult: BlockHitResult,
    ): ItemInteractionResult {
        if (hand != InteractionHand.MAIN_HAND || !stack.`is`(Material.MAGIC_ARTICLE.get()) || state.getValue(ENERGY) == 4) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION
        }
        if (!level.isClientSide) {
            level.setBlock(pos, state.setValue(ENERGY, state.getValue(ENERGY) + 1), UPDATE_ALL)
            level.playSound(null, pos, SoundEvents.CONDUIT_ACTIVATE, SoundSource.BLOCKS, 1.0f, 1.0f)
            if (!player.isCreative) stack.shrink(1)
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide)
    }
}
