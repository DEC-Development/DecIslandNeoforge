package com.dec.decisland.item.custom

import com.dec.decisland.entity.custom.SummonedMobSupport
import com.dec.decisland.item.compat.asEquipmentSlot
import com.dec.decisland.mana.ManaManager
import com.dec.decisland.network.Networking
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerLevel
import net.minecraft.sounds.SoundEvent
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.Mob
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level

/** Shared Bedrock-style item for items that launch a tameable summon entity. */
class BedrockSummonWeapon(
    properties: Properties,
    private val manaCost: Float,
    private val entityFactory: (ServerLevel) -> Mob,
    private val lifetimeTicks: Int = 200,
    private val cooldownTicks: Int = 0,
    private val spawnVerticalOffset: Double = 0.0,
    private val spawnForwardOffset: Double = 0.9,
    private val launchPower: Double = 0.18,
    private val spawnParticleId: ResourceLocation? = null,
    private val despawnParticleId: ResourceLocation? = null,
    private val castSound: SoundEvent = net.minecraft.sounds.SoundEvents.AMETHYST_BLOCK_BREAK,
    private val spawnEffects: (Mob) -> Unit = {},
) : MagicWeapon(properties) {
    override fun getCooldownTicks(): Int = cooldownTicks
    override fun getCastSound(): SoundEvent = castSound
    override fun judge(level: Level, player: Player): Boolean = ManaManager.getCurrentMana(player) > manaCost

    override fun shoot(attackCounter: Int, serverLevel: ServerLevel, source: LivingEntity, stack: ItemStack) {
        if (source !is Player) return
        val summon = entityFactory(serverLevel)
        val view = source.getViewVector(0.0f)
        val position = source.eyePosition
            .add(0.0, spawnVerticalOffset, 0.0)
            .add(view.scale(spawnForwardOffset))
        summon.setPos(position.x, position.y, position.z)
        summon.yRot = source.yRot
        summon.yHeadRot = source.yRot
        summon.xRot = source.xRot
        summon.setDeltaMovement(view.scale(launchPower))
        spawnEffects(summon)
        if (serverLevel.addFreshEntity(summon)) {
            SummonedMobSupport.mark(summon, source, lifetimeTicks, despawnParticleId)
            spawnParticleId?.let { particleId ->
                Networking.sendBedrockEmitterToNearby(serverLevel, particleId, position, 64.0, 6)
            }
            ManaManager.reduceMana(source, manaCost)
            stack.hurtAndBreak(1, source, source.usedItemHand?.asEquipmentSlot() ?: net.minecraft.world.entity.EquipmentSlot.MAINHAND)
        }
    }
}
