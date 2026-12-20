package com.dec.decisland.block.custom

import com.dec.decisland.item.category.Armor
import net.minecraft.core.BlockPos
import net.minecraft.server.level.ServerLevel
import net.minecraft.util.RandomSource
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.entity.EquipmentSlot
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.AABB

class WatchingBlock(properties: BlockBehaviour.Properties, private val kind: Kind) : Block(properties) {
    enum class Kind { NATURE, MONITOR }

    override fun onPlace(state: BlockState, level: Level, pos: BlockPos, oldState: BlockState, movedByPiston: Boolean) {
        super.onPlace(state, level, pos, oldState, movedByPiston)
        if (!level.isClientSide && oldState.block !== this) level.scheduleTick(pos, this, interval(level.random))
    }

    private fun interval(random: RandomSource): Int = if (kind == Kind.NATURE) 200 else 40 + random.nextInt(41)

    override fun tick(state: BlockState, level: ServerLevel, pos: BlockPos, random: RandomSource) {
        if (!level.getBlockState(pos).`is`(this)) return
        val radius = if (kind == Kind.NATURE) 6.0 else 10.0
        level.getEntitiesOfClass(net.minecraft.world.entity.player.Player::class.java, AABB(pos).inflate(radius)).forEach { player ->
            if (kind == Kind.NATURE) {
                val protected = player.getItemBySlot(EquipmentSlot.HEAD).`is`(Armor.WOOD_HELMET.get()) ||
                    player.getItemBySlot(EquipmentSlot.CHEST).`is`(Armor.WOOD_CHESTPLATE.get()) ||
                    player.getItemBySlot(EquipmentSlot.LEGS).`is`(Armor.WOOD_LEGGINGS.get()) ||
                    player.getItemBySlot(EquipmentSlot.FEET).`is`(Armor.WOOD_BOOTS.get())
                if (!protected) player.addEffect(MobEffectInstance(MobEffects.DIG_SLOWDOWN, 220, 1))
            } else player.addEffect(MobEffectInstance(MobEffects.DIG_SLOWDOWN, 100, 0))
        }
        level.scheduleTick(pos, this, interval(random))
    }
}
