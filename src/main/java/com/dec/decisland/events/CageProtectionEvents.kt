package com.dec.decisland.events

import com.dec.decisland.DecIsland
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.world.entity.player.Player
import net.minecraft.world.entity.Entity
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.item.Items
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.common.EventBusSubscriber
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent
import net.neoforged.neoforge.event.level.BlockEvent
import net.neoforged.neoforge.event.level.ExplosionEvent
import java.util.UUID

/** The Bedrock cages refresh i_inviolable/i_soft for 300 ticks; keep the same lifetime here. */
@EventBusSubscriber(modid = DecIsland.MOD_ID)
object CageProtectionEvents {
    private val protectedUntil = mutableMapOf<UUID, Long>()
    private val explosionDampUntil = mutableMapOf<UUID, Long>()
    private val heavyUntil = mutableMapOf<UUID, Long>()

    fun protect(player: Player, ticks: Int) {
        protectedUntil[player.uuid] = player.level().gameTime + ticks
    }

    fun damp(entity: Entity, ticks: Int) {
        explosionDampUntil[entity.uuid] = entity.level().gameTime + ticks
    }

    fun heavy(player: Player, ticks: Int) {
        heavyUntil[player.uuid] = player.level().gameTime + ticks
    }

    private fun protected(player: Player): Boolean = (protectedUntil[player.uuid] ?: -1) > player.level().gameTime

    @SubscribeEvent
    @JvmStatic
    fun onBreak(event: BlockEvent.BreakEvent) {
        val player = event.player
        if (!player.isCreative && protected(player)) event.isCanceled = true
    }

    @SubscribeEvent
    @JvmStatic
    fun onExplosion(event: ExplosionEvent.Start) {
        val source = event.explosion.directSourceEntity ?: return
        if ((explosionDampUntil[source.uuid] ?: -1) > source.level().gameTime) event.isCanceled = true
    }

    @SubscribeEvent
    @JvmStatic
    fun onInteract(event: PlayerInteractEvent.RightClickBlock) {
        val player = event.entity
        if (player.isCreative || !protected(player)) return
        val block = event.level.getBlockState(event.pos).block
        val name = BuiltInRegistries.BLOCK.getKey(block).path
        val itemName = BuiltInRegistries.ITEM.getKey(event.itemStack.item).path
        val allowedItem = itemName in setOf("iron_key", "frozen_power", "ash_key", "challenge_of_ash", "ice_ingot")
        val allowedBlock = block in setOf(Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.ENDER_CHEST, Blocks.CRAFTING_TABLE,
            Blocks.ENCHANTING_TABLE, Blocks.BARREL, Blocks.GRINDSTONE, Blocks.BREWING_STAND, Blocks.SMITHING_TABLE,
            Blocks.CARTOGRAPHY_TABLE, Blocks.LECTERN, Blocks.ANVIL, Blocks.CHIPPED_ANVIL, Blocks.DAMAGED_ANVIL,
            Blocks.FURNACE, Blocks.BLAST_FURNACE, Blocks.SMOKER, Blocks.COMPOSTER) ||
            name.endsWith("_shulker_box") || name.endsWith("_door") || name.endsWith("_trapdoor")
        if (player.isShiftKeyDown || (!allowedBlock && !allowedItem)) event.isCanceled = true
    }

    @SubscribeEvent
    @JvmStatic
    fun onUseItem(event: PlayerInteractEvent.RightClickItem) {
        val player = event.entity
        if (event.itemStack.`is`(Items.ENDER_PEARL) && (heavyUntil[player.uuid] ?: -1) > player.level().gameTime)
            event.isCanceled = true
    }
}
