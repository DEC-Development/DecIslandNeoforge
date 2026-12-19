package com.dec.decisland.item.custom

import com.dec.decisland.DecIsland
import com.dec.decisland.network.BookScreenPayload
import net.minecraft.commands.Commands
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResultHolder
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.level.Level
import net.minecraft.world.level.saveddata.SavedData
import net.minecraft.core.HolderLookup
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.common.EventBusSubscriber
import net.neoforged.neoforge.event.RegisterCommandsEvent
import net.neoforged.neoforge.network.PacketDistributor
import kotlin.math.floor
import kotlin.math.abs

class HunterBookItem(properties: Properties) : Item(properties) {
    override fun use(level: Level, player: net.minecraft.world.entity.player.Player, hand: InteractionHand): InteractionResultHolder<ItemStack> {
        val stack=player.getItemInHand(hand)
        if (!level.isClientSide && player is ServerPlayer) HunterBookTasks.open(player)
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide)
    }
}

private class HunterTargetData : SavedData() {
    var active = false
    var x = 0
    var z = 0

    override fun save(tag: CompoundTag, registries: HolderLookup.Provider): CompoundTag {
        tag.putBoolean("active", active)
        tag.putInt("x", x)
        tag.putInt("z", z)
        return tag
    }

    fun reset(player: ServerPlayer) {
        val random=player.level().random
        // Choose each axis independently. The Bedrock script's Math.random() > 0
        // check makes both directions positive almost every time.
        val dx=(if (random.nextBoolean()) 5000 else -5000) + random.nextDouble()*2000-1000
        val dz=(if (random.nextBoolean()) 5000 else -5000) + random.nextDouble()*2000-1000
        x=floor(player.x+dx).toInt()
        z=floor(player.z+dz).toInt()
        active=true
        setDirty()
    }

    companion object {
        fun load(tag: CompoundTag, registries: HolderLookup.Provider): HunterTargetData = HunterTargetData().apply {
            active=tag.getBoolean("active")
            x=tag.getInt("x")
            z=tag.getInt("z")
        }
    }
}

@EventBusSubscriber(modid = DecIsland.MOD_ID)
object HunterBookTasks {
    private fun data(player: ServerPlayer): HunterTargetData = player.server.overworld().dataStorage.computeIfAbsent(
        SavedData.Factory(::HunterTargetData, HunterTargetData::load, null), "decisland_hunter_target",
    )
    private val rewards = listOf(
        "decisland:blue_of_the_sea" to 1..1,
        "minecraft:sponge" to 7..13,
        "decisland:village_guardian" to 1..1,
        "decisland:vortex" to 1..1,
        "decisland:hunter_bullet_bag" to 1..1,
        "decisland:herb_bag" to 1..1,
        "decisland:decrepit_atlantis" to 1..1,
        "decisland:diamond_staff" to 1..1,
        "decisland:everlasting_winter_heart" to 1..1,
        "decisland:simple_car" to 1..1,
        "decisland:simple_glider" to 1..1,
        "decisland:glass_ingot" to 12..26,
        "decisland:experience_book" to 5..11,
        "decisland:health_nugget" to 3..7,
        "decisland:magic_powder" to 32..64,
        "minecraft:oak_log" to 128..512,
        "decisland:soybean" to 64..128,
        "minecraft:carrot" to 64..128,
    )
    private fun holds(player: ServerPlayer) = player.mainHandItem.item is HunterBookItem || player.offhandItem.item is HunterBookItem

    fun open(player: ServerPlayer) {
        if (!holds(player)) return
        val target=data(player)
        var status=""
        if (!target.active) {
            target.reset(player)
            status="新任务地点已发布"
            player.server.playerList.players.forEach { it.sendSystemMessage(Component.literal("猎人之书：新任务地点已发布")) }
        } else if (abs(player.x-target.x)<=3.0 && abs(player.z-target.z)<=3.0) {
            grantRewards(player)
            target.reset(player)
            status="你已到达任务地点！新地点已发布"
            player.server.playerList.players.forEach { it.sendSystemMessage(Component.literal("猎人任务已完成，新地点已发布")) }
        } else {
            status="你还没有到达任务地点"
        }
        PacketDistributor.sendToPlayer(player, BookScreenPayload("hunter", "", target.x, target.z, status))
    }

    private fun grantRewards(player: ServerPlayer) {
        val random=player.level().random
        player.giveExperiencePoints(5000+random.nextInt(4000))
        repeat(5) {
            val (id, range)=rewards[random.nextInt(rewards.size)]
            val key=ResourceLocation.parse(id)
            if (!BuiltInRegistries.ITEM.containsKey(key)) return@repeat
            val item=BuiltInRegistries.ITEM.get(key)
            if (item == Items.AIR) return@repeat
            var remaining=range.first+random.nextInt(range.last-range.first+1)
            while (remaining>0) {
                val amount=minOf(remaining,item.defaultMaxStackSize)
                val reward=ItemStack(item,amount)
                if (!player.addItem(reward)) player.drop(reward,false)
                remaining-=amount
            }
        }
    }

    @SubscribeEvent @JvmStatic
    fun registerCommands(event: RegisterCommandsEvent) {
        event.dispatcher.register(Commands.literal("dechunter").then(Commands.literal("check").executes { ctx ->
            open(ctx.source.playerOrException)
            1
        }))
    }
}
