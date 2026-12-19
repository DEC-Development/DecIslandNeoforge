package com.dec.decisland.item.custom

import com.dec.decisland.block.ModBlocks
import net.minecraft.core.BlockPos
import net.minecraft.sounds.SoundEvents
import net.minecraft.sounds.SoundSource
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResultHolder
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Blocks

class GhostDirtWallItem(properties: Properties) : Item(properties) {
    override fun use(level: Level, player: Player, hand: InteractionHand): InteractionResultHolder<ItemStack> {
        val stack = player.getItemInHand(hand)
        if (player.cooldowns.isOnCooldown(this)) return InteractionResultHolder.fail(stack)
        if (level.isClientSide) return InteractionResultHolder.success(stack)
        val center = player.blockPosition()
        for (y in -2..2) for (x in -2..2) for (z in -2..2) {
            if (maxOf(kotlin.math.abs(x), kotlin.math.abs(z)) != 2) continue
            val pos = center.offset(x, y, z)
            val state = level.getBlockState(pos)
            if (state.isAir || state.`is`(Blocks.SHORT_GRASS) || state.`is`(Blocks.TALL_GRASS)
                || state.`is`(Blocks.POPPY) || state.`is`(Blocks.DANDELION) || state.`is`(Blocks.VINE)) {
                level.setBlock(pos, ModBlocks.DIRT_GHOST_BLOCK.get().defaultBlockState(), 3)
            }
        }
        stack.consume(1, player)
        player.cooldowns.addCooldown(this, 1200)
        level.playSound(null, player.x, player.y, player.z, SoundEvents.CONDUIT_ACTIVATE, SoundSource.PLAYERS, 1f, 1f)
        return InteractionResultHolder.consume(stack)
    }
}
