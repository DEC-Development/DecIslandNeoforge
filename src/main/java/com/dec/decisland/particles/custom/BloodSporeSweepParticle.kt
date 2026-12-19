package com.dec.decisland.particles.custom

import com.dec.decisland.particles.ModParticles
import net.minecraft.client.multiplayer.ClientLevel
import net.minecraft.client.particle.NoRenderParticle
import net.minecraft.client.particle.Particle
import net.minecraft.client.particle.ParticleProvider
import net.minecraft.client.particle.ParticleRenderType
import net.minecraft.client.particle.SingleQuadParticle
import net.minecraft.client.particle.SpriteSet
import net.minecraft.client.particle.TextureSheetParticle
import net.minecraft.core.particles.SimpleParticleType
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

/** Bedrock blood_spore_sweep_particle: twenty particles over a radius-two disc. */
class BloodSporeSweepSeed(level: ClientLevel, x: Double, y: Double, z: Double) :
    NoRenderParticle(level, x, y, z, 0.0, 0.0, 0.0) {
    init { lifetime = 1 }

    override fun tick() {
        if (age == 0) {
            repeat(20) {
                val angle = random.nextDouble() * Math.PI * 2.0
                val distance = sqrt(random.nextDouble()) * 2.0
                val dx = random.nextDouble() * 2.0 - 1.0
                val dy = random.nextDouble() * 1.1 - 0.1
                val dz = random.nextDouble() * 2.0 - 1.0
                val length = sqrt(dx * dx + dy * dy + dz * dz).coerceAtLeast(1.0E-6)
                level.addParticle(
                    ModParticles.BLOOD_SPORE_SWEEP_PARTICLE.get(),
                    x + cos(angle) * distance,
                    y,
                    z + sin(angle) * distance,
                    dx / length * 0.25,
                    dy / length * 0.25,
                    dz / length * 0.25,
                )
            }
        }
        super.tick()
    }

    class Provider : ParticleProvider<SimpleParticleType> {
        override fun createParticle(
            particleType: SimpleParticleType,
            level: ClientLevel,
            x: Double,
            y: Double,
            z: Double,
            xSpeed: Double,
            ySpeed: Double,
            zSpeed: Double,
        ): Particle = BloodSporeSweepSeed(level, x, y, z)
    }
}

class BloodSporeSweepParticle(
    level: ClientLevel,
    x: Double,
    y: Double,
    z: Double,
    xSpeed: Double,
    ySpeed: Double,
    zSpeed: Double,
    sprites: SpriteSet,
) : TextureSheetParticle(level, x, y, z) {
    init {
        lifetime = 20
        quadSize = 0.2f
        friction = 0.95f
        hasPhysics = false
        setParticleSpeed(xSpeed, ySpeed, zSpeed)
        setSprite(sprites.get(0, lifetime))
    }

    private fun frame(): Int = (age * 5 / lifetime).coerceIn(0, 4)

    override fun getV0(): Float = sprite.v0 + (sprite.v1 - sprite.v0) * frame() / 5.0f
    override fun getV1(): Float = sprite.v0 + (sprite.v1 - sprite.v0) * (frame() + 1) / 5.0f
    override fun getRenderType(): ParticleRenderType = ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT
    override fun getFacingCameraMode(): SingleQuadParticle.FacingCameraMode = SingleQuadParticle.FacingCameraMode.LOOKAT_XYZ

    class Provider(private val sprites: SpriteSet) : ParticleProvider<SimpleParticleType> {
        override fun createParticle(
            particleType: SimpleParticleType,
            level: ClientLevel,
            x: Double,
            y: Double,
            z: Double,
            xSpeed: Double,
            ySpeed: Double,
            zSpeed: Double,
        ): Particle = BloodSporeSweepParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, sprites)
    }
}
