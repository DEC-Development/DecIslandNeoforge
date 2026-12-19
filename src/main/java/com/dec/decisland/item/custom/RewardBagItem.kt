package com.dec.decisland.item.custom

import com.dec.decisland.block.ModBlocks
import com.dec.decisland.item.category.Mask
import com.dec.decisland.item.category.Material
import com.dec.decisland.item.category.Accessory
import com.dec.decisland.item.category.Fashion
import com.dec.decisland.item.category.Food
import com.dec.decisland.item.category.Weapon
import net.minecraft.sounds.SoundEvents
import net.minecraft.sounds.SoundSource
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResultHolder
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.level.Level

class RewardBagItem(properties: Properties, private val kind: Kind) : Item(properties) {
    enum class Kind { RED, MASK, SOCK }

    private data class Reward(val item: Item, val weight: Int, val minCount: Int, val maxCount: Int)

    override fun use(level: Level, player: Player, hand: InteractionHand): InteractionResultHolder<ItemStack> {
        val bag = player.getItemInHand(hand)
        if (player.cooldowns.isOnCooldown(this)) return InteractionResultHolder.fail(bag)
        if (level.isClientSide) return InteractionResultHolder.success(bag)

        val reward = when (kind) {
            Kind.RED -> drawRedReward(player)
            Kind.MASK -> {
                val masks = Mask.allItems()
                ItemStack(masks[player.random.nextInt(masks.size)])
            }
            Kind.SOCK -> drawWeighted(player, listOf(
                Reward(Fashion.CHRISTMAS_CAP.get(), 3, 1, 1),
                Reward(Accessory.GINGERBREAD_TOTEM.get(), 1, 1, 1),
                Reward(Weapon.GINGERBREAD_SWORD.get(), 2, 1, 1),
                Reward(Weapon.CANDY_CANE.get(), 3, 1, 1),
                Reward(Food.GINGERBREAD_MAN.get(), 5, 3, 7),
            ))
        }
        bag.consume(1, player)
        if (!player.addItem(reward)) player.drop(reward, false)
        player.cooldowns.addCooldown(this, 60)
        level.playSound(null, player.x, player.y, player.z, SoundEvents.VAULT_INSERT_ITEM, SoundSource.PLAYERS, 1.0f, 1.0f)
        return InteractionResultHolder.consume(bag)
    }

    private fun drawRedReward(player: Player): ItemStack {
        // Bedrock loot_tables/items/red_bag.json: one roll, these exact weights and count ranges.
        val rewards = listOf(
            Reward(Items.GOLD_NUGGET, 3, 9, 21),
            Reward(Items.GOLD_INGOT, 2, 1, 4),
            Reward(Items.DIAMOND, 1, 1, 2),
            Reward(Material.DIAMOND_NUGGET.get(), 2, 7, 18),
            Reward(Items.EMERALD, 1, 1, 3),
            Reward(ModBlocks.RED_LANTERN.get().asItem(), 2, 1, 2),
            Reward(Material.EMERALD_NUGGET.get(), 3, 7, 14),
            Reward(Material.GOLD_YUANBAO.get(), 2, 1, 3),
            Reward(Material.SLIVER_YUANBAO.get(), 2, 1, 4),
        )
        return drawWeighted(player, rewards)
    }

    private fun drawWeighted(player: Player, rewards: List<Reward>): ItemStack {
        var roll = player.random.nextInt(rewards.sumOf { it.weight })
        val selected = rewards.first { reward ->
            roll -= reward.weight
            roll < 0
        }
        return ItemStack(selected.item, selected.minCount + player.random.nextInt(selected.maxCount - selected.minCount + 1))
    }
}
