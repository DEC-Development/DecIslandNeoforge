package com.dec.decisland.events

import com.dec.decisland.DecIsland
import com.dec.decisland.block.ModBlocks
import com.dec.decisland.block.category.SimplePlant
import net.minecraft.core.BlockPos
import net.minecraft.server.level.ServerLevel
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.common.EventBusSubscriber
import net.neoforged.neoforge.event.tick.PlayerTickEvent

/** Bedrock block.mcfunction lights ordinary mushrooms in an 11×11×11 area around each player. */
@EventBusSubscriber(modid = DecIsland.MOD_ID)
object LurkMushroomLightEvents {
    @SubscribeEvent
    @JvmStatic
    fun onPlayerTick(event: PlayerTickEvent.Post) {
        val player = event.entity
        val level = player.level() as? ServerLevel ?: return
        if (player.tickCount % 4 != 0) return

        val center = player.blockPosition()
        val unlit = SimplePlant.LURK_MUSHROOM.get()
        val lit = ModBlocks.LURK_MUSHROOM_LIT.get().defaultBlockState()
        for (candidate in BlockPos.betweenClosed(center.offset(-5, -5, -5), center.offset(5, 5, 5))) {
            if (level.hasChunkAt(candidate) && level.getBlockState(candidate).`is`(unlit)) {
                level.setBlock(candidate, lit, 3)
            }
        }
    }
}
