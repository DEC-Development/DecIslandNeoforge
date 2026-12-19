package com.dec.decisland.entity.projectile

import com.dec.decisland.entity.ModEntities
import com.dec.decisland.item.category.Weapon
import com.dec.decisland.network.Networking
import net.minecraft.resources.ResourceLocation
import net.minecraft.core.particles.ParticleTypes
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.level.Level
import net.minecraft.world.phys.EntityHitResult
import net.minecraft.world.phys.HitResult

class FrozenBallProjectile(entityType: EntityType<FrozenBallProjectile>, level: Level) :
    CustomInertiaProjectile(entityType, level) {
    private var fuseTicksRemaining = 60

    constructor(level: Level, owner: LivingEntity, item: ItemStack) : this(ModEntities.FROZEN_BALL.get(), level) {
        setOwner(owner)
        setItem(item.copyWithCount(1))
    }

    constructor(level: Level, x: Double, y: Double, z: Double, item: ItemStack) : this(ModEntities.FROZEN_BALL.get(), level) {
        setPos(x, y, z)
        setItem(item.copyWithCount(1))
    }

    override fun getDefaultItem(): Item = Weapon.FROZEN_BALL.get()

    override fun tick() {
        if (!level().isClientSide && fuseTicksRemaining > 0) {
            fuseTicksRemaining--
            if (fuseTicksRemaining == 0) {
                discard()
                return
            }
        }
        super.tick()
        // The Bedrock behavior animation controller emits one wake particle
        // on every entity tick (the inaccurate variant uses its own 0.3 s
        // timer and is handled by BedrockSpecialProjectile's interval).
        if (!level().isClientSide && isAlive) {
            val serverLevel = level() as? ServerLevel ?: return
            Networking.sendBedrockEmitterToNearby(
                serverLevel,
                ResourceLocation.fromNamespaceAndPath(
                    com.dec.decisland.DecIsland.MOD_ID,
                    "everlasting_winter_wake_particle",
                ),
                position(),
                64.0,
                2,
            )
        }
    }

    override fun onHitEntity(result: EntityHitResult) {
        super.onHitEntity(result)
        val entity: Entity = result.entity
        entity.hurt(damageSources().thrown(this, getOwner()), 5.0f)
        spawnHitParticles()
        discard()
    }

    override fun onHit(result: HitResult) {
        super.onHit(result)
        if (level().isClientSide) {
            return
        }

        if (level() !is ServerLevel) return
        spawnHitParticles()
        discard()
    }

    private fun spawnHitParticles() {
        val serverLevel = level() as? ServerLevel ?: return
        serverLevel.sendParticles(
            ParticleTypes.ITEM_SNOWBALL,
            x,
            y,
            z,
            6,
            0.15,
            0.15,
            0.15,
            0.0,
        )
    }

    override fun getDefaultGravity(): Double = 0.0

    override val airInertia: Float
        get() = 1.0f

    override val waterInertia: Float
        get() = 1.0f

}
