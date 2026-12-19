package com.dec.decisland.item.custom

import com.dec.decisland.DecIsland
import com.google.gson.JsonParser
import com.mojang.brigadier.arguments.StringArgumentType
import net.minecraft.core.component.DataComponents
import net.minecraft.network.chat.ClickEvent
import net.minecraft.network.chat.Component
import com.dec.decisland.network.BookScreenPayload
import net.neoforged.neoforge.network.PacketDistributor
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResultHolder
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.item.component.ItemLore
import net.minecraft.world.item.alchemy.PotionContents
import net.minecraft.world.item.alchemy.Potions
import net.minecraft.world.level.Level
import net.minecraft.core.registries.BuiltInRegistries
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.common.EventBusSubscriber
import net.neoforged.neoforge.event.RegisterCommandsEvent
import net.minecraft.commands.Commands
import java.util.Optional

class BlueMagicScrollItem(properties: Properties) : Item(properties) {
    override fun use(level: Level, player: net.minecraft.world.entity.player.Player, hand: InteractionHand): InteractionResultHolder<ItemStack> {
        val stack = player.getItemInHand(hand)
        if (!level.isClientSide && player is ServerPlayer) ScrollTasks.open(player, stack)
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide)
    }
}

@EventBusSubscriber(modid = DecIsland.MOD_ID)
object ScrollTasks {
    private data class Requirement(val item: String, val count: Int, val slot: String)
    private data class Reward(val item: String, val count: Int)
    private data class Task(val id: String, val xp: Int, val title: String, val body: String, val complete: String,
                            val requirements: List<Requirement>, val cost: List<Reward>, val reward: List<Reward>, val minLevel: Int)
    private val code = arrayOf("Ao", "Jf", "Sk", "Ch", "Om", "Bs", "Hd", "Oa", "Gx", "Xe")
    private fun encoded(id: String) = id.map { code[it.digitToInt()] }.joinToString(" ")
    private fun decoded(text: String): String? {
        val digits = text.split(' ').map { code.indexOf(it) }
        return if (digits.size == 3 && digits.all { it >= 0 }) digits.joinToString("") else null
    }
    private val tasks: Map<String, Task> by lazy {
        val stream = ScrollTasks::class.java.getResourceAsStream("/assets/decisland/scroll_tasks.json")!!
        val array = stream.reader(Charsets.UTF_8).use { JsonParser.parseReader(it).asJsonArray }
        array.associate { element ->
            val o = element.asJsonObject
            fun requirements() = o.getAsJsonArray("requirements").map { e -> val x=e.asJsonObject; Requirement(x.get("item").asString,x.get("count").asInt,x.get("slot").asString) }
            fun rewards(key: String) = o.getAsJsonArray(key).map { e -> val x=e.asJsonObject; Reward(x.get("item").asString,x.get("count").asInt) }
            val t=Task(o.get("id").asString,o.get("xp").asInt,o.get("title").asString,o.get("body").asString,o.get("complete").asString,requirements(),rewards("cost"),rewards("reward"),o.get("minLevel").asInt)
            t.id to t
        }
    }
    private fun item(id: String): Item? {
        val key=ResourceLocation.tryParse(id) ?: return null
        return if (BuiltInRegistries.ITEM.containsKey(key)) BuiltInRegistries.ITEM.get(key).takeUnless { it == Items.AIR } else null
    }
    private fun available(t: Task) = t.requirements.all { item(it.item) != null } && t.cost.all { item(it.item) != null }
    fun open(player: ServerPlayer, stack: ItemStack) {
        if (stack.get(DataComponents.LORE)?.lines()?.isEmpty() != false) {
            val pool=tasks.values.filter(::available).toList()
            if (pool.isEmpty()) return
            val selected=List(1+player.random.nextInt(3)) { pool[player.random.nextInt(pool.size)] }
            stack.set(DataComponents.LORE, ItemLore(selected.map { Component.literal(encoded(it.id)) }))
        }
        val ids = stack.get(DataComponents.LORE)?.lines()?.mapNotNull { decoded(it.string) }?.joinToString(",") ?: ""
        PacketDistributor.sendToPlayer(player, BookScreenPayload("scroll", ids, 0, 0, ""))
    }
    @SubscribeEvent @JvmStatic
    fun registerCommands(event: RegisterCommandsEvent) {
        event.dispatcher.register(Commands.literal("decscroll")
            .then(Commands.argument("id", StringArgumentType.word())
                .then(Commands.literal("info").executes { ctx -> show(ctx.source.playerOrException, StringArgumentType.getString(ctx,"id")); 1 })
                .then(Commands.literal("complete").executes { ctx -> complete(ctx.source.playerOrException, StringArgumentType.getString(ctx,"id")); 1 })))
    }
    private fun held(player: ServerPlayer, id: String): ItemStack? {
        for (stack in listOf(player.mainHandItem, player.offhandItem)) {
            if (stack.item is BlueMagicScrollItem && stack.get(DataComponents.LORE)?.lines()?.any { decoded(it.string)==id } == true) return stack
        }
        return null
    }
    private fun show(player: ServerPlayer, id: String) {
        if (held(player,id)==null) return
        val t=tasks[id] ?: return
        player.sendSystemMessage(Component.literal(t.title))
        player.sendSystemMessage(Component.literal(t.body))
        player.sendSystemMessage(Component.literal("[完成任务]").withStyle { it.withClickEvent(ClickEvent(ClickEvent.Action.RUN_COMMAND,"/decscroll $id complete")) })
    }
    private fun count(player: ServerPlayer, target: Item): Int = (0 until player.inventory.containerSize).sumOf { i ->
        player.inventory.getItem(i).takeIf { it.`is`(target) }?.count ?: 0
    }
    private fun requirementMet(player: ServerPlayer, r: Requirement): Boolean {
        val target=item(r.item) ?: return false
        val slot=when(r.slot) {
            "slot.armor.head" -> 3
            "slot.armor.chest" -> 2
            "slot.armor.legs" -> 1
            "slot.armor.feet" -> 0
            else -> -1
        }
        return if (slot >= 0) player.inventory.armor[slot].`is`(target) else count(player,target)>=r.count
    }
    private fun complete(player: ServerPlayer, id: String) {
        val stack=held(player,id) ?: return
        val t=tasks[id] ?: return
        if (player.experienceLevel<t.minLevel || !t.requirements.all { requirementMet(player,it) } || !t.cost.all { count(player,item(it.item) ?: return)>=it.count }) {
            player.sendSystemMessage(Component.literal("任务未完成"))
            return
        }
        for (cost in t.cost) {
            val target=item(cost.item) ?: return
            var remaining=cost.count
            for (i in 0 until player.inventory.containerSize) {
                val current=player.inventory.getItem(i)
                if (current.`is`(target)) {
                    val taken=minOf(remaining,current.count)
                    current.shrink(taken)
                    remaining-=taken
                    if (remaining==0) break
                }
            }
        }
        player.giveExperiencePoints(t.xp)
        for (reward in t.reward) {
            val target=item(reward.item) ?: continue
            var remaining=reward.count
            while (remaining>0) {
                val amount=minOf(remaining,target.defaultMaxStackSize)
                val prize=ItemStack(target,amount)
                if (!player.addItem(prize)) player.drop(prize,false)
                remaining-=amount
            }
        }
        // Bedrock task 009 rolls the nested potion_all table five times.
        if (id == "009") repeat(5) {
            val potion = listOf(Potions.HEALING, Potions.SWIFTNESS, Potions.STRENGTH,
                Potions.POISON, Potions.WEAKNESS, Potions.HARMING)[player.random.nextInt(6)]
            val bottle = listOf(Items.POTION, Items.SPLASH_POTION, Items.LINGERING_POTION)[player.random.nextInt(3)]
            val prize = ItemStack(bottle)
            prize.set(DataComponents.POTION_CONTENTS, PotionContents(Optional.of(potion), Optional.empty(), emptyList()))
            if (!player.addItem(prize)) player.drop(prize,false)
        }
        stack.shrink(1)
        player.sendSystemMessage(Component.literal(t.complete))
    }
}
