package com.dec.decisland.block.custom

import com.dec.decisland.item.category.Material
import net.minecraft.core.BlockPos
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.InteractionHand
import net.minecraft.world.ItemInteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.BlockHitResult

class WeatherConsoleBlock(properties: BlockBehaviour.Properties, private val weather: Weather) : Block(properties) {
    enum class Weather { THUNDER, RAIN, CLEAR }

    override fun useItemOn(
        stack: ItemStack, state: BlockState, level: Level, pos: BlockPos,
        player: Player, hand: InteractionHand, hitResult: BlockHitResult,
    ): ItemInteractionResult {
        if (hand != InteractionHand.MAIN_HAND || !stack.`is`(Material.PULSE_STONE.get())) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION
        }
        if (level is ServerLevel) {
            when (weather) {
                Weather.THUNDER -> level.setWeatherParameters(0, 12000, true, true)
                Weather.RAIN -> level.setWeatherParameters(0, 12000, true, false)
                Weather.CLEAR -> level.setWeatherParameters(12000, 0, false, false)
            }
            if (!player.isCreative) stack.shrink(1)
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide)
    }
}
