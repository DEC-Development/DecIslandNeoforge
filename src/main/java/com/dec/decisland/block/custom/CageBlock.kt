package com.dec.decisland.block.custom

import com.dec.decisland.DecIsland
import com.dec.decisland.events.CageProtectionEvents
import com.dec.decisland.network.Networking
import net.minecraft.core.BlockPos
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerLevel
import net.minecraft.util.RandomSource
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.entity.EquipmentSlot
import net.minecraft.world.entity.item.ItemEntity
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.AABB
import net.minecraft.world.phys.Vec3

class CageBlock(properties: BlockBehaviour.Properties, private val kind: Kind) : Block(properties) {
    enum class Kind { ASH, FROZEN }

    private fun delay() = if (kind == Kind.ASH) 200 else 20

    override fun onPlace(state: BlockState, level: Level, pos: BlockPos, oldState: BlockState, movedByPiston: Boolean) {
        super.onPlace(state, level, pos, oldState, movedByPiston)
        if (!level.isClientSide && oldState.block !== this) level.scheduleTick(pos, this, delay())
    }

    private fun hasItem(player: Player, id: String): Boolean {
        val item = BuiltInRegistries.ITEM.getOptional(ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, id)).orElse(null) ?: return false
        return player.inventory.items.any { it.`is`(item) } || player.offhandItem.`is`(item)
    }

    private fun hasWinterArmor(player: Player): Boolean = listOf(
        EquipmentSlot.HEAD to "everlasting_winter_helmet",
        EquipmentSlot.CHEST to "everlasting_winter_chestplate",
        EquipmentSlot.LEGS to "everlasting_winter_leggings",
        EquipmentSlot.FEET to "everlasting_winter_boots",
    ).any { (slot, id) ->
        val item = BuiltInRegistries.ITEM.getOptional(ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, id)).orElse(null)
        item != null && player.getItemBySlot(slot).`is`(item)
    }

    override fun tick(state: BlockState, level: ServerLevel, pos: BlockPos, random: RandomSource) {
        if (!level.getBlockState(pos).`is`(this)) return
        val radius = if (kind == Kind.ASH) 40.0 else 35.0
        val area = if (kind == Kind.ASH) AABB(pos).move(0.0, 10.0, 0.0).inflate(radius)
                   else AABB(pos.x - radius, level.minBuildHeight.toDouble(), pos.z - radius,
                             pos.x + radius + 1.0, level.maxBuildHeight.toDouble(), pos.z + radius + 1.0)
        val ashCenter = Vec3.atCenterOf(pos).add(0.0, 10.0, 0.0)
        fun inside(entity: net.minecraft.world.entity.Entity) = kind != Kind.ASH || entity.position().distanceToSqr(ashCenter) <= radius * radius
        level.getEntitiesOfClass(Player::class.java, area).filter(::inside).forEach { player ->
            val exempt = player.isCreative || player.isSpectator ||
                if (kind == Kind.ASH) hasItem(player, "dust_ring") else hasWinterArmor(player)
            if (!exempt) {
                CageProtectionEvents.protect(player, 300)
                if (kind == Kind.ASH) CageProtectionEvents.heavy(player, 300)
                player.addEffect(MobEffectInstance(MobEffects.DIG_SLOWDOWN, 320, 2, true, false))
            }
        }
        level.getEntities(null, area).filter(::inside).forEach { entity ->
            val id = BuiltInRegistries.ENTITY_TYPE.getKey(entity.type).path
            val exempt = if (kind == Kind.ASH) id == "ash_explode" else id.startsWith("everlasting_winter")
            if (entity !is ItemEntity && !exempt) CageProtectionEvents.damp(entity, 300)
        }
        if (kind == Kind.ASH) {
            level.getEntitiesOfClass(LivingEntity::class.java, area).filter(::inside).forEach { it.removeEffect(MobEffects.FIRE_RESISTANCE) }
            emit(level, "ash_cage_huge_particle", Vec3.atCenterOf(pos))
            emit(level, "ash_cage_small_particle", Vec3.atCenterOf(pos))
        } else {
            emit(level, "frozen_cage_huge_particle", Vec3.atCenterOf(pos).add(0.0, -64.0, 0.0))
            emit(level, "frozen_cage_small_particle", Vec3.atCenterOf(pos))
        }
        level.scheduleTick(pos, this, delay())
    }

    private fun emit(level: ServerLevel, name: String, position: Vec3) {
        Networking.sendBedrockEmitterToNearby(level, ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, name), position, 256.0, 2)
    }
}
