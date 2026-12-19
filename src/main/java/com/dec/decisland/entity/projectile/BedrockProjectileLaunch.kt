package com.dec.decisland.entity.projectile

import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.projectile.Projectile

/** Launch with Bedrock's speed semantics: speed is the emitted velocity's length. */
fun Projectile.shootFromRotationAtBedrockSpeed(
    shooter: Entity,
    xRot: Float,
    yRot: Float,
    yOffset: Float,
    speed: Float,
    inaccuracy: Float,
): Projectile {
    shootFromRotation(shooter, xRot, yRot, yOffset, speed, inaccuracy)
    val motion = deltaMovement
    val length = motion.length()
    if (length > 1.0E-7) setDeltaMovement(motion.scale(speed.toDouble() / length))
    return this
}
