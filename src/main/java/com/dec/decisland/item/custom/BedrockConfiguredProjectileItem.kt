package com.dec.decisland.item.custom

import com.dec.decisland.events.AccessoryCombatEffects
import com.dec.decisland.entity.projectile.shootFromRotationAtBedrockSpeed
import com.dec.decisland.item.compat.asEquipmentSlot
import net.minecraft.server.level.ServerLevel
import net.minecraft.sounds.SoundEvent
import net.minecraft.sounds.SoundEvents
import net.minecraft.sounds.SoundSource
import net.minecraft.stats.Stats
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResultHolder
import net.minecraft.world.entity.player.Player
import net.minecraft.world.entity.projectile.Projectile
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level

/**
 * Shared adapter for Bedrock items whose `on_use`/`throwable` component emits
 * one or more projectiles.  The shot list is evaluated at use time so items
 * such as the bomber can choose ammunition before creating entities.
 */
class BedrockConfiguredProjectileItem(
    properties: Properties,
    private val shots: (ServerLevel, Player, ItemStack) -> List<Shot>,
    private val cooldownTicks: Int,
    private val consumeSelf: Boolean = true,
    private val durabilityCost: Int = 0,
    private val findAmmo: ((Player) -> ItemStack?)? = null,
    private val consumeAmmo: Boolean = false,
    private val beforeLaunch: (ServerLevel, Player) -> Unit = { _, _ -> },
    private val afterLaunch: (ServerLevel, Player) -> Unit = { _, _ -> },
    private val launchSound: SoundEvent? = SoundEvents.SNOWBALL_THROW,
) : Item(properties) {
    data class Shot(
        val factory: (ServerLevel, Player, ItemStack) -> Projectile,
        val power: Float,
        val inaccuracy: Float,
    )

    override fun use(level: Level, player: Player, hand: InteractionHand): InteractionResultHolder<ItemStack> {
        val stack = player.getItemInHand(hand)
        if (player.cooldowns.isOnCooldown(this)) {
            return InteractionResultHolder.fail(stack)
        }
        if (level.isClientSide) {
            return InteractionResultHolder.success(stack)
        }

        val serverLevel = level as? ServerLevel ?: return InteractionResultHolder.pass(stack)
        val ammo = findAmmo?.invoke(player)
        if (findAmmo != null && (ammo == null || ammo.isEmpty)) {
            return InteractionResultHolder.fail(stack)
        }

        val selectedShots = shots(serverLevel, player, stack)
        if (selectedShots.isEmpty()) {
            return InteractionResultHolder.fail(stack)
        }

        beforeLaunch(serverLevel, player)
        selectedShots.forEach { shot ->
            val projectile = shot.factory(serverLevel, player, stack)
            projectile.shootFromRotationAtBedrockSpeed(player, player.xRot, player.yRot, 0.0f, shot.power, shot.inaccuracy)
            serverLevel.addFreshEntity(projectile)
        }
        afterLaunch(serverLevel, player)

        if (consumeAmmo && ammo != null && !player.abilities.instabuild) {
            ammo.shrink(1)
        }
        if (consumeSelf && !player.abilities.instabuild) {
            stack.consume(1, player)
        }
        if (durabilityCost > 0 && !player.abilities.instabuild) {
            stack.hurtAndBreak(durabilityCost, player, hand.asEquipmentSlot())
        }

        launchSound?.let { sound ->
            serverLevel.playSound(null, player.x, player.y, player.z, sound, SoundSource.PLAYERS, 0.5f, 0.8f)
        }
        player.awardStat(Stats.ITEM_USED.get(this))
        AccessoryCombatEffects.onSuccessfulWeaponUse(player, stack)
        player.swing(hand, true)
        if (cooldownTicks > 0) {
            player.cooldowns.addCooldown(this, cooldownTicks)
        }
        return InteractionResultHolder.consume(stack)
    }

}
