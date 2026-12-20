package com.dec.decisland.block.custom

import com.dec.decisland.DecIsland
import com.dec.decisland.mana.ManaManager
import net.minecraft.core.BlockPos
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState

class StepEffectBlock(properties: BlockBehaviour.Properties, private val effect: Effect) : Block(properties) {
    enum class Effect { BREAK, RADIATE, MINE }

    override fun stepOn(level: Level, pos: BlockPos, state: BlockState, entity: Entity) {
        super.stepOn(level, pos, state, entity)
        if (level !is ServerLevel) return
        when (effect) {
            Effect.BREAK -> level.destroyBlock(pos, true)
            Effect.RADIATE -> {
                if (entity is LivingEntity) entity.addEffect(MobEffectInstance(MobEffects.POISON, 100, 1))
                if (entity is Player) ManaManager.reduceMana(entity, 1.0f)
            }
            Effect.MINE -> {
                val type = BuiltInRegistries.ENTITY_TYPE.getOptional(ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "mine"))
                    .orElse(null) ?: return
                val mine = type.create(level) ?: return
                mine.moveTo(pos.x + 0.5, pos.y + 0.1, pos.z + 0.5)
                if (level.addFreshEntity(mine)) level.destroyBlock(pos, true)
            }
        }
    }
}
