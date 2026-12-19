package com.dec.decisland.entity.projectile

import com.dec.decisland.block.ModBlocks
import com.dec.decisland.item.category.Gift
import net.minecraft.core.BlockPos
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.damagesource.DamageSource
import net.minecraft.world.entity.projectile.ProjectileDeflection
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.level.Level
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.EntityHitResult
import net.minecraft.world.phys.Vec3

class UtilityProjectile(type: EntityType<UtilityProjectile>, level: Level, private val kind: Kind) : CustomInertiaProjectile(type, level) {
    enum class Kind { ROPE, ICE_ROPE, WALL }

    init {
        val displayItem = when (kind) {
            Kind.ROPE -> Gift.HOOK_ROPE.get()
            Kind.ICE_ROPE -> Gift.ICE_HOOK_ROPE.get()
            Kind.WALL -> Gift.LEVITATION_DIRT_WALL.get()
        }
        setItem(ItemStack(displayItem))
    }

    override val airInertia: Float = 1f
    override val waterInertia: Float = 1f

    // ThrowableItemProjectile calls this from its constructor, before kind is initialized.
    override fun getDefaultItem(): Item = Items.SNOWBALL

    override fun getDefaultGravity(): Double = if (kind == Kind.WALL) 0.0 else 0.035

    override fun hurt(source: DamageSource, amount: Float): Boolean {
        if (kind != Kind.WALL) return super.hurt(source, amount)
        if (!level().isClientSide) {
            val attacker = source.entity
            if (attacker != null && attacker !== owner) deflect(ProjectileDeflection.AIM_DEFLECT, attacker, owner, true)
            else setDeltaMovement(deltaMovement.scale(-1.0))
        }
        return true
    }

    override fun tick() {
        if (!level().isClientSide) {
            if (tickCount >= if (kind == Kind.WALL) 200 else 100) { discard(); return }
        }
        super.tick()
        if (!level().isClientSide && !isRemoved) {
            if (kind == Kind.WALL) placeWall() else placeRope()
        }
    }

    private fun placeRope() {
        val block = if (kind == Kind.ICE_ROPE) ModBlocks.ICE_ROPE_BLOCK.get() else ModBlocks.THIN_ROPE_BLOCK.get()
        val center = blockPosition().below(2)
        for (x in -1..1) for (z in -1..1) {
            val pos = center.offset(x, 0, z)
            if (level().getBlockState(pos).isAir) level().setBlock(pos, block.defaultBlockState(), 3)
        }
    }

    private fun placeWall() {
        val thrower = owner
        // The 5x5 plane would surround a thrower when placed at the launch point.
        // Let the slow projectile clear the player's space before building its trail.
        if (thrower != null && position().distanceToSqr(thrower.position()) < 3.5 * 3.5) return
        val motion = deltaMovement
        if (motion.lengthSqr() < 1.0E-8) return
        val normal = motion.normalize()
        val guide = if (kotlin.math.abs(normal.x) > 0.9) Vec3(0.0, 1.0, 0.0) else Vec3(1.0, 0.0, 0.0)
        val u = normal.cross(guide).normalize()
        val v = normal.cross(u).normalize()
        for (i in -2..2) for (j in -2..2) {
            val point = position().add(u.scale(i.toDouble())).add(v.scale(j.toDouble()))
            val pos = BlockPos.containing(point)
            if (thrower != null && thrower.boundingBox.inflate(0.25).intersects(
                    net.minecraft.world.phys.AABB(pos)
                )) continue
            if (level().getBlockState(pos).isAir) level().setBlock(pos, ModBlocks.DIRT_GHOST_BLOCK.get().defaultBlockState(), 3)
        }
    }

    override fun onHitEntity(result: EntityHitResult) {
        super.onHitEntity(result)
        if (!level().isClientSide) {
            val target = result.entity
            target.hurt(damageSources().thrown(this, owner), if (kind == Kind.WALL) 4f else 8f)
            if (kind == Kind.ICE_ROPE && target is LivingEntity) target.addEffect(MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 1))
            discard()
        }
    }

    override fun onHitBlock(result: BlockHitResult) {
        if (kind == Kind.WALL && level().getBlockState(result.blockPos).`is`(ModBlocks.DIRT_GHOST_BLOCK.get())) return
        super.onHitBlock(result)
        if (!level().isClientSide) discard()
    }
}
