package com.dec.decisland.item.custom.accessory

import com.dec.decisland.DecIsland
import com.dec.decisland.network.Networking
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack

class HeartRingItem(properties: Properties) : Item(properties), AccessoryProcItem {
    override val accessoryProcChance: Double = 0.2
    override val accessoryProcCooldownTicks: Long = 100L

    override fun triggerAccessoryProc(serverLevel: ServerLevel, player: Player, weaponStack: ItemStack, accessoryStack: ItemStack) {
        player.heal(4.0f)
        if (player.random.nextDouble() < 0.5) {
            player.addEffect(MobEffectInstance(MobEffects.DAMAGE_BOOST, 100, 0))
        }

        Networking.sendBedrockEmitterToNearby(
            serverLevel,
            ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "blood_spore_sweep_particle"),
            player.position(),
            64.0,
            2,
        )
    }
}
