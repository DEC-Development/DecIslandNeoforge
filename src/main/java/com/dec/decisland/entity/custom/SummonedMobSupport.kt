package com.dec.decisland.entity.custom

import com.dec.decisland.network.Networking
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.Mob
import net.minecraft.world.entity.monster.Monster
import net.minecraft.world.entity.player.Player
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

/** Runtime owner/lifetime state for Bedrock summon projectiles. */
object SummonedMobSupport {
    private data class State(
        val owner: UUID,
        val expiresAt: Long,
        val despawnParticleId: ResourceLocation?,
    )

    private val states: MutableMap<UUID, State> = ConcurrentHashMap()

    fun mark(
        mob: Mob,
        owner: LivingEntity,
        lifetimeTicks: Int,
        despawnParticleId: ResourceLocation? = null,
    ) {
        states[mob.uuid] = State(owner.uuid, owner.level().gameTime + lifetimeTicks, despawnParticleId)
        mob.addTag(SUMMON_TAG)
        mob.addTag("${OWNER_TAG_PREFIX}${owner.uuid}")
        mob.target = null
    }

    fun tick(mob: Mob) {
        val state = states[mob.uuid] ?: return
        val level = mob.level() as? ServerLevel ?: return
        if (!mob.isAlive || level.gameTime >= state.expiresAt) {
            states.remove(mob.uuid)
            state.despawnParticleId?.let { particleId ->
                Networking.sendBedrockEmitterToNearby(level, particleId, mob.position(), 64.0, 6)
            }
            mob.discard()
            return
        }
        val target = mob.target
        if (target != null && (target.uuid == state.owner || target is Player || isOwnedBy(target, state.owner))) {
            mob.target = null
            mob.navigation.stop()
        }
        val ownerPlayer = level.getPlayerByUUID(state.owner) ?: return
        if (mob.target == null) {
            val ownerTarget = ownerPlayer.lastHurtMob
            if (ownerTarget is Monster && ownerTarget.isAlive && mob.distanceToSqr(ownerTarget) <= 64.0 * 64.0) {
                mob.target = ownerTarget
            } else if (mob.distanceToSqr(ownerPlayer) > 25.0) {
                mob.navigation.moveTo(ownerPlayer, 1.0)
            } else if (mob.distanceToSqr(ownerPlayer) < 1.0) {
                mob.navigation.stop()
            }
        }
    }

    fun isOwnedBy(entity: net.minecraft.world.entity.Entity, owner: UUID): Boolean =
        entity.tags.contains("${OWNER_TAG_PREFIX}${owner}")

    fun owner(mob: Mob): Player? {
        val state = states[mob.uuid] ?: return null
        val level = mob.level() as? ServerLevel ?: return null
        return level.getPlayerByUUID(state.owner)
    }

    private const val SUMMON_TAG = "decisland_summoned"
    private const val OWNER_TAG_PREFIX = "decisland_owner_"
}
