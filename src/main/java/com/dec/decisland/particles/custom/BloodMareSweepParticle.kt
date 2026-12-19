package com.dec.decisland.particles.custom

import net.minecraft.client.multiplayer.ClientLevel
import net.minecraft.client.particle.Particle
import net.minecraft.client.particle.ParticleProvider
import net.minecraft.client.particle.ParticleRenderType
import net.minecraft.client.particle.SingleQuadParticle
import net.minecraft.client.particle.SpriteSet
import net.minecraft.client.particle.TextureSheetParticle
import net.minecraft.core.particles.SimpleParticleType

/** Renders the ten 16x16 frames in Bedrock's blood_mare_particle.png. */
class BloodMareSweepParticle(level: ClientLevel, x: Double, y: Double, z: Double, sprites: SpriteSet) :
    TextureSheetParticle(level, x, y, z) {
    init {
        lifetime = 6
        quadSize = 1.0f
        hasPhysics = false
        xd = 0.0
        yd = 0.0
        zd = 0.0
        setSprite(sprites.get(0, lifetime))
    }

    private fun frame(): Int = (age * 10 / lifetime).coerceIn(0, 9)

    override fun getU0(): Float = sprite.u0
    override fun getU1(): Float = sprite.u1
    override fun getV0(): Float = sprite.v0 + (sprite.v1 - sprite.v0) * frame() / 10.0f
    override fun getV1(): Float = sprite.v0 + (sprite.v1 - sprite.v0) * (frame() + 1) / 10.0f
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
        ): Particle = BloodMareSweepParticle(level, x, y, z, sprites)
    }
}
