package com.dec.decisland.item.custom

import net.minecraft.network.chat.Component
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResultHolder
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level

/** A visible placeholder for Bedrock items whose gameplay systems are still being migrated. */
class PendingMigrationItem(properties: Properties, private val message: String, private val cooldownTicks: Int) : Item(properties) {
    override fun use(level: Level, player: Player, hand: InteractionHand): InteractionResultHolder<ItemStack> {
        val stack = player.getItemInHand(hand)
        if (player.cooldowns.isOnCooldown(this)) return InteractionResultHolder.fail(stack)
        if (!level.isClientSide) {
            player.sendSystemMessage(Component.literal(message))
            if (cooldownTicks > 0) player.cooldowns.addCooldown(this, cooldownTicks)
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide)
    }
}
