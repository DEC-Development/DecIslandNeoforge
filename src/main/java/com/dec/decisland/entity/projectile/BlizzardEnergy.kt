package com.dec.decisland.entity.projectile

import com.dec.decisland.DecIsland
import com.dec.decisland.entity.ModEntities
import com.dec.decisland.particles.ModParticles
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level
import net.minecraft.world.phys.Vec3

class BlizzardEnergy(entityType: EntityType<BlizzardEnergy>, level: Level) : ParticleRayProjectile(entityType, level) {
    constructor(level: Level, owner: LivingEntity, spawnedFrom: ItemStack) : this(ModEntities.BLIZZARD_ENERGY.get(), level) {
        setOwner(owner)
        setPos(
            owner.x + 0.5 * owner.bbWidth * owner.getViewVector(0.0f).x,
            owner.eyeY + 0.5 * owner.bbWidth * owner.getViewVector(0.0f).y,
            owner.z + 0.5 * owner.bbWidth * owner.getViewVector(0.0f).z,
        )
    }

    override val baseDamage: Float = 9.0f
    override val maxLifetimeTicks: Int = 60
    override val airInertia: Double = 1.3
    override val waterInertia: Double = 1.0
    override val trailParticleId: ResourceLocation = ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "blizzard_wake_particle")

    override fun spawnAdditionalTrailParticles(serverLevel: ServerLevel, pos: Vec3) {
        // The Bedrock client entity animates this wake every tick. Send a native
        // particle as well so the tiny wake stays visible on the projectile path.
        serverLevel.sendParticles(ModParticles.BLIZZARD_WAKE_PARTICLE.get(), pos.x, pos.y, pos.z, 2, 0.1, 0.1, 0.1, 0.0)
    }

    override fun onEntityDamaged(serverLevel: ServerLevel, target: Entity) {
        if (target is LivingEntity) {
            target.addEffect(MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 0))
        }
    }

    companion object {
        fun launch(level: ServerLevel, owner: LivingEntity, stack: ItemStack): BlizzardEnergy {
            val projectile = BlizzardEnergy(level, owner, stack)
            projectile.shootFromRotationAtBedrockSpeed(owner, owner.xRot, owner.yRot, 0.0f, 0.05f, 30.0f)
            level.addFreshEntity(projectile)
            return projectile
        }
    }
}
