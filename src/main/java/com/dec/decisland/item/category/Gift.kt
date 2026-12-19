package com.dec.decisland.item.category

import com.dec.decisland.block.ModBlocks
import com.dec.decisland.item.ItemConfig
import com.dec.decisland.item.ModCreativeModeTabs
import com.dec.decisland.item.ModItems
import com.dec.decisland.item.CustomItemProperties
import com.dec.decisland.item.custom.RewardBagItem
import com.dec.decisland.item.custom.GhostDirtWallItem
import com.dec.decisland.item.custom.BedrockConfiguredProjectileItem
import com.dec.decisland.item.custom.SimpleGliderItem
import com.dec.decisland.item.custom.PlaceBedrockEntityItem
import com.dec.decisland.item.custom.StoryItem
import com.dec.decisland.item.custom.PendingMigrationItem
import com.dec.decisland.item.custom.BlueMagicScrollItem
import com.dec.decisland.entity.ModEntities
import com.dec.decisland.entity.projectile.UtilityProjectile
import net.minecraft.world.item.Item
import net.minecraft.world.item.BlockItem
import net.neoforged.neoforge.registries.DeferredItem

object Gift {
    @JvmField val BLOOD_MEAT: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("blood_meat")
            .func { PendingMigrationItem(it, "血腥肉块：僵尸潮事件尚未实现。", 200) }
            .creativeTab(ModCreativeModeTabs.DECISLAND_MISC_TAB).build(),
    )
    @JvmField val EVERLASTING_WINTER_HEART: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("everlasting_winter_heart")
            .func { PendingMigrationItem(it, "永冬之心：寒潮事件尚未实现。", 200) }
            .creativeTab(ModCreativeModeTabs.DECISLAND_MISC_TAB).build(),
    )
    @JvmField val MAGIC_SCROLL_BLUE: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("magic_scroll_blue")
            .func(::BlueMagicScrollItem)
            .props { Item.Properties().stacksTo(1) }
            .creativeTab(ModCreativeModeTabs.DECISLAND_MISC_TAB).build(),
    )
    @JvmField val SIMPLE_CAR: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("simple_car")
            .func { PlaceBedrockEntityItem(it, PlaceBedrockEntityItem.Kind.CAR) }
            .props { Item.Properties().stacksTo(1) }
            .creativeTab(ModCreativeModeTabs.DECISLAND_MISC_TAB).build(),
    )
    @JvmField val SCARECROW: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("scarecrow")
            .func { PlaceBedrockEntityItem(it, PlaceBedrockEntityItem.Kind.SCARECROW) }
            .props { Item.Properties().stacksTo(1) }
            .creativeTab(ModCreativeModeTabs.DECISLAND_MISC_TAB).build(),
    )
    @JvmField val DRIFT_BOTTLE: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("drift_bottle")
            .func { StoryItem(it, true) }.props { Item.Properties().stacksTo(1) }
            .creativeTab(ModCreativeModeTabs.DECISLAND_MISC_TAB).build(),
    )
    @JvmField val UNKNOW_BOOK: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("unknow_book")
            .func { StoryItem(it, false) }.props { Item.Properties().stacksTo(1) }
            .creativeTab(ModCreativeModeTabs.DECISLAND_MISC_TAB).build(),
    )
    private fun utilityProjectile(
        name: String,
        kind: UtilityProjectile.Kind,
        power: Float,
        cooldown: Int,
    ): DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder(name)
            .func { properties ->
                BedrockConfiguredProjectileItem(properties, { level, player, _ ->
                    val type = when (kind) {
                        UtilityProjectile.Kind.ROPE -> ModEntities.HOOK_ROPE.get()
                        UtilityProjectile.Kind.ICE_ROPE -> ModEntities.ICE_HOOK_ROPE.get()
                        UtilityProjectile.Kind.WALL -> ModEntities.LEVITATION_DIRT_WALL.get()
                    }
                    listOf(BedrockConfiguredProjectileItem.Shot({ _, _, _ ->
                        UtilityProjectile(type, level, kind).apply {
                            owner = player
                            val spawnY = if (kind == UtilityProjectile.Kind.WALL)
                                player.y + player.bbHeight * 0.5 else player.eyeY - 0.1
                            setPos(player.x, spawnY, player.z)
                        }
                    }, power, 1.0f))
                }, cooldown)
            }
            .creativeTab(ModCreativeModeTabs.DECISLAND_MISC_TAB).build(),
    )

    @JvmField val HOOK_ROPE: DeferredItem<Item> = utilityProjectile("hook_rope", UtilityProjectile.Kind.ROPE, 1.8f, 30 * 20)
    @JvmField val ICE_HOOK_ROPE: DeferredItem<Item> = utilityProjectile("ice_hook_rope", UtilityProjectile.Kind.ICE_ROPE, 1.8f, 20 * 20)
    @JvmField val LEVITATION_DIRT_WALL: DeferredItem<Item> = utilityProjectile("levitation_dirt_wall", UtilityProjectile.Kind.WALL, 0.07f, 60 * 20)

    @JvmField val SIMPLE_GLIDER: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("simple_glider").func(::SimpleGliderItem)
            .props { Item.Properties().stacksTo(1) }
            .creativeTab(ModCreativeModeTabs.DECISLAND_MISC_TAB).build(),
    )

    @JvmField val PARAFFIN_BUCKET: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("paraffin_bucket")
            .props { Item.Properties().durability(20) }
            .customProp(CustomItemProperties.Builder().burnTime(100 * 20).build())
            .creativeTab(ModCreativeModeTabs.DECISLAND_MISC_TAB).build(),
    )

    @JvmField val CHRISTMAS_SOCK: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("christmas_sock")
            .func { properties -> RewardBagItem(properties, RewardBagItem.Kind.SOCK) }
            .creativeTab(ModCreativeModeTabs.DECISLAND_MISC_TAB).build(),
    )

    @JvmField val GHOST_DIRT_WALL: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("ghost_dirt_wall")
            .func(::GhostDirtWallItem)
            .creativeTab(ModCreativeModeTabs.DECISLAND_MISC_TAB).build(),
    )

    @JvmField val GOLDEN_FENCE: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("golden_fence")
            .func { properties -> BlockItem(ModBlocks.GOLDEN_FENCE_BLOCK.get(), properties) }
            .creativeTab(ModCreativeModeTabs.DECISLAND_BLOCKS_TAB).build(),
    )

    @JvmField val PATTERNED_VASE_RED: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("patterned_vase_red")
            .func { properties -> BlockItem(ModBlocks.PATTERNED_VASE_RED_BLOCK.get(), properties) }
            .creativeTab(ModCreativeModeTabs.DECISLAND_BLOCKS_TAB).build(),
    )
    @JvmField
    val RED_BAG: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("red_bag")
            .func { properties -> RewardBagItem(properties, RewardBagItem.Kind.RED) }
            .creativeTab(ModCreativeModeTabs.DECISLAND_MISC_TAB)
            .build(),
    )

    @JvmField
    val MAGIC_MASK_BAG: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("magic_mask_bag")
            .func { properties -> RewardBagItem(properties, RewardBagItem.Kind.MASK) }
            .creativeTab(ModCreativeModeTabs.DECISLAND_MISC_TAB)
            .build(),
    )

    @JvmStatic fun load() {}
}
