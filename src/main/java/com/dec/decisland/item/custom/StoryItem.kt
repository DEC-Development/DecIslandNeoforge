package com.dec.decisland.item.custom

import com.dec.decisland.DecIsland
import com.google.gson.JsonParser
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResultHolder
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.level.Level
import java.io.InputStreamReader

class StoryItem(properties: Properties, private val bottle: Boolean) : Item(properties) {
    override fun isFoil(stack: ItemStack): Boolean = true

    override fun use(level: Level, player: Player, hand: InteractionHand): InteractionResultHolder<ItemStack> {
        val stack = player.getItemInHand(hand)
        if (player.cooldowns.isOnCooldown(this)) return InteractionResultHolder.fail(stack)
        if (level.isClientSide) return InteractionResultHolder.success(stack)
        val count = if (bottle) 1 + player.random.nextInt(2) else when (player.random.nextInt(12)) {
            0 -> 1
            1, 2, 3 -> 2
            4, 5, 6, 7 -> 3
            8, 9, 10 -> 4
            else -> 5
        }
        repeat(count) { advance(player) }
        player.setItemInHand(hand, ItemStack(if (bottle) Items.GLASS_BOTTLE else Items.BOOK))
        player.cooldowns.addCooldown(this, if (bottle) 60 else 20)
        return InteractionResultHolder.consume(stack)
    }

    private fun advance(player: Player) {
        val data = player.persistentData
        val page = data.getInt("decislandStoryPage") + 1
        data.putInt("decislandStoryPage", page)
        PAGES[page.toString()]?.asString?.let { player.sendSystemMessage(Component.literal(it)) }
        REWARDS[page.toString()]?.asJsonArray?.forEach { entry ->
            val parts = entry.asString.split(' ')
            val rawId = when (parts[0]) {
                "log" -> "minecraft:oak_log"
                "leaves" -> "minecraft:oak_leaves"
                "planks" -> "minecraft:oak_planks"
                "wool" -> "minecraft:green_wool"
                "fireball" -> "minecraft:fire_charge"
                "ender_eye" -> "minecraft:ender_eye"
                else -> parts[0].let { if (it.startsWith("dec:")) it.replaceFirst("dec:", "${DecIsland.MOD_ID}:") else if (':' in it) it else "minecraft:$it" }
            }
            val id = ResourceLocation.tryParse(rawId) ?: return@forEach
            if (!BuiltInRegistries.ITEM.containsKey(id)) return@forEach
            val item = BuiltInRegistries.ITEM.get(id)
            if (item == Items.AIR) return@forEach
            val reward = ItemStack(item, parts.getOrNull(1)?.toIntOrNull() ?: 1)
            if (!player.addItem(reward)) player.drop(reward, false)
        }
    }

    companion object {
        private val STORY by lazy {
            StoryItem::class.java.getResourceAsStream("/assets/decisland/story.json")!!.use {
                JsonParser.parseReader(InputStreamReader(it, Charsets.UTF_8)).asJsonObject
            }
        }
        private val PAGES get() = STORY.getAsJsonObject("pages")
        private val REWARDS get() = STORY.getAsJsonObject("rewards")
    }
}
