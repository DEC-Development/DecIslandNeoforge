package com.dec.decisland.events

import com.dec.decisland.DecIsland
import com.dec.decisland.item.category.Accessory
import com.dec.decisland.entity.GeneratedMobs
import net.minecraft.sounds.SoundEvents
import net.minecraft.sounds.SoundSource
import com.dec.decisland.mana.ManaManager
import com.dec.decisland.network.Networking
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.common.EventBusSubscriber
import net.neoforged.neoforge.event.tick.PlayerTickEvent

@EventBusSubscriber(modid = DecIsland.MOD_ID)
object HeldTotemEffects {
    private val whiteStar = ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "white_star_particle")

    @SubscribeEvent
    @JvmStatic
    fun onPlayerTick(event: PlayerTickEvent.Post) {
        val player = event.entity
        val level = player.level() as? ServerLevel ?: return
        val tick = level.gameTime

        if (tick % 40L == 0L && holds(player, Accessory.GINGERBREAD_TOTEM.get()) && ManaManager.getCurrentMana(player) >= 5.0f) {
            val minion = GeneratedMobs.GINGERBREAD_MAN_BY_TOTEM.get().create(level)
            if (minion != null) {
                minion.moveTo(player.x, player.y, player.z, player.yRot, 0f)
                minion.health = 3f
                level.addFreshEntity(minion)
                ManaManager.reduceMana(player, 5.0f)
                level.playSound(null, player.blockPosition(), SoundEvents.GENERIC_EAT, SoundSource.PLAYERS, 1f, 1f)
            }
        }

        // Bedrock DecClient.ts evaluates ocean before fire when both are held.
        if (tick % 120L == 0L) {
            if (holds(player, Accessory.OCEAN_TOTEM.get()) && ManaManager.getCurrentMana(player) >= 15.0f) {
                player.addEffect(MobEffectInstance(MobEffects.WATER_BREATHING, 30 * 20, 0))
                ManaManager.reduceMana(player, 15.0f)
            }
            if (holds(player, Accessory.FIRE_TOTEM.get()) && ManaManager.getCurrentMana(player) >= 20.0f) {
                player.addEffect(MobEffectInstance(MobEffects.FIRE_RESISTANCE, 29 * 20, 0))
                ManaManager.reduceMana(player, 15.0f)
            }
        }

        if (tick % 4L == 0L && holds(player, Accessory.ENERGY_TOTEM.get()) && ManaManager.getCurrentMana(player) <= 19.0f) {
            ManaManager.addManaIgnoringMax(player, 1.0f)
            Networking.sendBedrockEmitterToNearby(level, whiteStar, player.position().add(0.0, 1.0, 0.0), 64.0, 2)
        }
    }

    private fun holds(player: Player, item: Item): Boolean =
        player.mainHandItem.`is`(item) || player.offhandItem.`is`(item)
}
