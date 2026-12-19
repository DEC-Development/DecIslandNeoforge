package com.dec.decisland.events

import com.dec.decisland.DecIsland
import com.dec.decisland.client.DizzinessClient
import com.dec.decisland.client.RecoilClient
import com.dec.decisland.client.bedrock.BedrockEmitterManager
import com.dec.decisland.client.renderer.BedrockProjectileRenderer
import com.dec.decisland.client.renderer.BedrockSpriteProjectileRenderer
import com.dec.decisland.client.renderer.DartRenderer
import com.dec.decisland.client.renderer.ElfOfLeavesRenderer
import com.dec.decisland.client.renderer.EmptyRenderer
import com.dec.decisland.client.renderer.EnergyBallBedrockRenderer
import com.dec.decisland.client.renderer.GeneratedMobClient
import com.dec.decisland.client.renderer.FashionArmorClientItemExtensions
import com.dec.decisland.client.renderer.LeavesGolemRenderer
import com.dec.decisland.client.renderer.MaskClientItemExtensions
import com.dec.decisland.client.renderer.PumpkinBombRenderer
import com.dec.decisland.client.renderer.ZombieWarriorRenderer
import com.dec.decisland.client.gui.ClientManaOverlay
import com.dec.decisland.entity.ModEntities
import com.dec.decisland.entity.projectile.BedrockSpecialProjectile
import com.dec.decisland.entity.projectile.AmethystEnergyBall
import com.dec.decisland.entity.projectile.ConcentratedSoulBullet
import com.dec.decisland.entity.projectile.DeepEnergy
import com.dec.decisland.entity.projectile.FrozenEnergyBall
import com.dec.decisland.entity.projectile.GoldenEnergyBall
import com.dec.decisland.entity.projectile.JellyfishStaffProjectile
import com.dec.decisland.entity.projectile.LapisBullet
import com.dec.decisland.entity.projectile.PureEnergyBall
import com.dec.decisland.entity.projectile.SoulWakeBullet
import com.dec.decisland.entity.projectile.SpotsByBook
import com.dec.decisland.entity.projectile.StreamEnergyBall
import com.dec.decisland.entity.projectile.SpotsOverflow
import com.dec.decisland.entity.projectile.ThunderBall
import com.dec.decisland.entity.projectile.WaveEnergy
import com.dec.decisland.entity.projectile.WinterEnergy
import com.dec.decisland.entity.projectile.dart.ModDarts
import com.dec.decisland.item.category.Fashion
import com.dec.decisland.item.category.Mask
import com.dec.decisland.particles.ModParticles
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.entity.EntityRenderers
import net.minecraft.client.renderer.entity.EntityRendererProvider
import net.minecraft.client.renderer.entity.ThrownItemRenderer
import net.minecraft.resources.ResourceLocation
import net.neoforged.api.distmarker.Dist
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.common.EventBusSubscriber
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent
import net.neoforged.neoforge.client.event.EntityRenderersEvent
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent

@EventBusSubscriber(modid = DecIsland.MOD_ID, value = [Dist.CLIENT])
object ModClientEvents {
    @SubscribeEvent
    @JvmStatic
    fun onClientSetup(event: FMLClientSetupEvent) {
        EntityRenderers.register(ModEntities.SNOW_ENERGY.get(), ::EmptyRenderer)
        ModDarts.ALL.forEach { definition ->
            EntityRenderers.register(definition.entityType(), ::DartRenderer)
        }
        EntityRenderers.register(ModEntities.THROWN_ASH_PUFFERFISH.get(), ::ThrownItemRenderer)
        EntityRenderers.register(ModEntities.HOOK_ROPE.get(), ::ThrownItemRenderer)
        EntityRenderers.register(ModEntities.ICE_HOOK_ROPE.get(), ::ThrownItemRenderer)
        EntityRenderers.register(ModEntities.LEVITATION_DIRT_WALL.get(), ::ThrownItemRenderer)
        EntityRenderers.register(ModEntities.STICKY_ASH.get()) { context ->
            ThrownItemRenderer(context, 1.35f, false)
        }
        EntityRenderers.register(ModEntities.FROZEN_BALL.get()) { context ->
            ThrownItemRenderer(context, 1.2f, false)
        }
        EntityRenderers.register(ModEntities.FAKE_FIREBALL.get()) { context ->
            BedrockSpriteProjectileRenderer(
                context,
                ResourceLocation.fromNamespaceAndPath("minecraft", "textures/item/fire_charge.png"),
                0.35f,
            )
        }
        EntityRenderers.register(ModEntities.DRAGON_FIREBALL_BY_PLAYER.get()) { context ->
            BedrockSpriteProjectileRenderer(context, itemTexture("dragon_fireball_by_player"), 0.35f)
        }
        EntityRenderers.register(ModEntities.FROZEN_BALL_INACCURATED.get()) { context ->
            BedrockSpriteProjectileRenderer(context, itemTexture("frozen_ball"), 0.35f)
        }
        EntityRenderers.register(ModEntities.LEAVES_KNIFE.get()) { context ->
            BedrockProjectileRenderer<BedrockSpecialProjectile>(
                context,
                ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "bedrock/models/entity/dart.geometry.json"),
                ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "bedrock/animations/entity/facing.animation.json"),
                "animation.facing.direct",
                itemTexture("leaves_knife"),
                1.0f,
                useEnergySwirl = false,
                renderWithoutCulling = true,
            )
        }
        EntityRenderers.register(ModEntities.LEVITATION_CLOUD.get()) { context ->
            BedrockSpriteProjectileRenderer(context, itemTexture("levitation_cloud"), 0.35f)
        }
        EntityRenderers.register(ModEntities.POISON_POWDER.get(), ::EmptyRenderer)
        EntityRenderers.register(ModEntities.SOUL_FIREBALL.get()) { context ->
            BedrockSpriteProjectileRenderer(context, itemTexture("soul_fireball"), 0.35f)
        }
        EntityRenderers.register(ModEntities.MIND_CONTROLLER.get()) { context ->
            ThrownItemRenderer(context, 1.15f, false)
        }
        EntityRenderers.register(ModEntities.MUDDY_BALL.get()) { context ->
            ThrownItemRenderer(context, 1.15f, false)
        }
        EntityRenderers.register(ModEntities.FIREFLY_BOTTLE.get()) { context ->
            ThrownItemRenderer(context, 1.0f, false)
        }
        EntityRenderers.register(ModEntities.SMOKE_BOMB.get()) { context ->
            ThrownItemRenderer(context, 1.0f, false)
        }
        EntityRenderers.register(ModEntities.GAS_BOMB.get()) { context ->
            ThrownItemRenderer(context, 1.0f, false)
        }
        EntityRenderers.register(ModEntities.THROWABLE_BOMB.get()) { context ->
            ThrownItemRenderer(context, 1.0f, false)
        }
        EntityRenderers.register(ModEntities.ENERGY_BALL.get(), ::EnergyBallBedrockRenderer)
        EntityRenderers.register(ModEntities.AMETHYST_ENERGY_BALL.get()) { context ->
            ballRenderer<AmethystEnergyBall>(context, "amethyst_energy_ball", 0.8f)
        }
        EntityRenderers.register(ModEntities.GOLDEN_ENERGY_BALL.get()) { context ->
            ballRenderer<GoldenEnergyBall>(context, "golden_energy_ball", 0.8f)
        }
        EntityRenderers.register(ModEntities.LAPIS_BULLET.get()) { context ->
            ThrownItemRenderer<LapisBullet>(context, 1.0f, false)
        }
        EntityRenderers.register(ModEntities.CONCENTRATED_SOUL_BULLET.get()) { context ->
            ballRenderer<ConcentratedSoulBullet>(context, "concentrated_soul_bullet", 0.8f)
        }
        EntityRenderers.register(ModEntities.JELLYFISH_BY_JELLYFISH_STAFF.get()) { context ->
            ThrownItemRenderer<JellyfishStaffProjectile>(context, 1.0f, false)
        }
        EntityRenderers.register(ModEntities.SOUL_WAKE_BULLET.get()) { context ->
            ThrownItemRenderer<SoulWakeBullet>(context, 0.5f, false)
        }
        EntityRenderers.register(ModEntities.STREAM_ENERGY_BALL.get()) { context ->
            ballRenderer<StreamEnergyBall>(context, "stream_energy_ball", 0.8f)
        }
        EntityRenderers.register(ModEntities.PURE_ENERGY_BALL.get()) { context ->
            ballRenderer<PureEnergyBall>(context, "pure_energy_ball", 0.8f)
        }
        EntityRenderers.register(ModEntities.SPOTS_BY_BOOK.get()) { context ->
            BedrockProjectileRenderer<SpotsByBook>(
                context,
                ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "bedrock/models/entity/spots.geometry.json"),
                ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "bedrock/animations/entity/spots.animation.json"),
                "animation.spots.spinning",
                entityTexture("spots"),
                1.0f,
            )
        }
        EntityRenderers.register(ModEntities.SPOTS_OVERFLOW.get(), ::EmptyRenderer)
        EntityRenderers.register(ModEntities.DEEP_ENERGY.get()) { context ->
            ballRenderer<DeepEnergy>(context, "deep_energy", 0.8f)
        }
        EntityRenderers.register(ModEntities.FROZEN_ENERGY_BALL.get()) { context ->
            ballRenderer<FrozenEnergyBall>(context, "frozen_energy_ball", 0.6f)
        }
        EntityRenderers.register(ModEntities.WINTER_ENERGY.get()) { context ->
            ballRenderer<WinterEnergy>(context, "winter_energy", 0.8f)
        }
        EntityRenderers.register(ModEntities.THUNDER_BALL.get()) { context ->
            ballRenderer<ThunderBall>(context, "thunder_ball", 0.9f)
        }
        EntityRenderers.register(ModEntities.ENERGY_RAY.get(), ::EmptyRenderer)
        EntityRenderers.register(ModEntities.AMETHYST_ENERGY_RAY.get(), ::EmptyRenderer)
        EntityRenderers.register(ModEntities.FROZEN_RAY.get(), ::EmptyRenderer)
        EntityRenderers.register(ModEntities.GROWING_ENERGY_RAY.get(), ::EmptyRenderer)
        EntityRenderers.register(ModEntities.PUMPKIN_BOMB.get(), ::PumpkinBombRenderer)
        EntityRenderers.register(ModEntities.WITHER_CLOUD.get(), ::EmptyRenderer)
        EntityRenderers.register(ModEntities.ZOMBIE_WARRIOR.get(), ::ZombieWarriorRenderer)
        EntityRenderers.register(ModEntities.LEAVES_GOLEM.get(), ::LeavesGolemRenderer)
        EntityRenderers.register(ModEntities.ELF_OF_LEAVES.get(), ::ElfOfLeavesRenderer)
        EntityRenderers.register(ModEntities.NIGHTMARE_SPORE.get(), ::EmptyRenderer)
        EntityRenderers.register(ModEntities.NIGHTMARE_RAY.get(), ::EmptyRenderer)
        EntityRenderers.register(ModEntities.WAVE_ENERGY.get(), ::EmptyRenderer)
        EntityRenderers.register(ModEntities.BLIZZARD_ENERGY.get(), ::EmptyRenderer)
        EntityRenderers.register(ModEntities.STORM_FUSE.get(), ::EmptyRenderer)
        EntityRenderers.register(ModEntities.ANGEL_PURIFICATION_BLADE.get()) { context ->
            EmptyRenderer(context)
        }
        EntityRenderers.register(ModEntities.BAMBOO_YATAGHAN_PROJECTILE.get()) { context ->
            BedrockProjectileRenderer<BedrockSpecialProjectile>(
                context,
                ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "bedrock/models/entity/dart.geometry.json"),
                ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "bedrock/animations/entity/dart.animation.json"),
                "animation.dart.spin",
                itemTexture("bamboo_yataghan"),
                1.0f,
                useEnergySwirl = false,
                renderWithoutCulling = true,
                additionalAnimations = listOf(
                    ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "bedrock/animations/entity/facing.animation.json") to
                        "animation.facing.direct",
                ),
            )
        }
        EntityRenderers.register(ModEntities.HARD_BUBBLE.get()) { context ->
            BedrockSpriteProjectileRenderer<BedrockSpecialProjectile>(context, entityTexture("hard_bubble"), 0.35f)
        }
        EntityRenderers.register(ModEntities.BULLET_BY_ECHO_OF_DEEP.get()) { context ->
            BedrockProjectileRenderer<BedrockSpecialProjectile>(
                context,
                ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "bedrock/models/entity/bullet.geometry.json"),
                ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "bedrock/animations/entity/bullet.animation.json"),
                "animation.bullet.wake",
                entityTexture("bullet_by_echo_of_deep"),
                1.0f,
                useEnergySwirl = false,
            )
        }
        EntityRenderers.register(ModEntities.SUN_ENERGY.get()) { context ->
            // Use the same proven energy-ball renderer configuration as the
            // golden staff projectile. The projectile profile still supplies
            // the Sun Energy behavior and fire wake particle.
            ballRenderer<BedrockSpecialProjectile>(context, "sun_energy", 0.8f)
        }
        EntityRenderers.register(ModEntities.RADIATE_CLOUD.get(), ::EmptyRenderer)
        EntityRenderers.register(ModEntities.RADIATE_FOG.get(), ::EmptyRenderer)
        EntityRenderers.register(ModEntities.SPOTS_BY_SWORD.get()) { context ->
            BedrockProjectileRenderer<BedrockSpecialProjectile>(
                context,
                ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "bedrock/models/entity/spots.geometry.json"),
                ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "bedrock/animations/entity/spots.animation.json"),
                "animation.spots.spinning",
                entityTexture("spots"),
                1.0f,
            )
        }
        EntityRenderers.register(ModEntities.STORM_ENERGY.get(), ::EmptyRenderer)
        EntityRenderers.register(ModEntities.BULLET_BY_CATAPULT_NORMAL.get()) { context ->
            BedrockProjectileRenderer<BedrockSpecialProjectile>(
                context,
                ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "bedrock/models/entity/bullet.geometry.json"),
                entityTexture("bullet_by_flintlock"),
                1.0f,
                useEnergySwirl = false,
            )
        }
        EntityRenderers.register(ModEntities.BULLET_BY_CATAPULT_EXPLODE.get()) { context ->
            BedrockProjectileRenderer<BedrockSpecialProjectile>(
                context,
                ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "bedrock/models/entity/bullet.geometry.json"),
                entityTexture("bullet_by_flintlock"),
                1.0f,
                useEnergySwirl = false,
            )
        }
        EntityRenderers.register(ModEntities.VILLAGE_PORTAL.get()) { context ->
            BedrockSpriteProjectileRenderer<com.dec.decisland.entity.custom.VillagePortalEntity>(context, entityTexture("village_portal"), 1.5f)
        }
        EntityRenderers.register(ModEntities.BULLET_BY_FLINTLOCK.get(), ::ThrownItemRenderer)
        EntityRenderers.register(ModEntities.BULLET_BY_FLINTLOCK_PRO.get(), ::ThrownItemRenderer)
        EntityRenderers.register(ModEntities.BULLET_BY_SHORT_FLINTLOCK.get(), ::ThrownItemRenderer)
        EntityRenderers.register(ModEntities.BULLET_BY_EVERLASTING_WINTER_FLINTLOCK.get(), ::ThrownItemRenderer)
        EntityRenderers.register(ModEntities.BULLET_BY_GHOST_FLINTLOCK.get(), ::ThrownItemRenderer)
        EntityRenderers.register(ModEntities.BULLET_BY_LAVA_FLINTLOCK.get(), ::ThrownItemRenderer)
        EntityRenderers.register(ModEntities.BULLET_BY_STAR_FLINTLOCK.get(), ::ThrownItemRenderer)
        EntityRenderers.register(ModEntities.BULLET_BY_STORM_FLINTLOCK.get(), ::ThrownItemRenderer)
        GeneratedMobClient.registerAll()
    }

    @SubscribeEvent
    @JvmStatic
    fun registerParticleFactories(event: RegisterParticleProvidersEvent) {
        ModParticles.getParticleConfigs().forEach { config ->
            if (config.factoryProvider != null && config.registeredType != null) {
                config.factoryProvider!!.register(event, config.registeredType!!.get())
            }
        }
    }

    @SubscribeEvent
    @JvmStatic
    fun registerClientExtensions(event: RegisterClientExtensionsEvent) {
        event.registerItem(MaskClientItemExtensions, *Mask.allItems())
        event.registerItem(FashionArmorClientItemExtensions, *Fashion.allItems())
    }

    @SubscribeEvent
    @JvmStatic
    fun registerRenderers(event: EntityRenderersEvent.RegisterRenderers) {
    }
    private fun entityTexture(path: String): ResourceLocation =
        ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "textures/entity/$path.png")

    private fun itemTexture(path: String): ResourceLocation =
        ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "textures/item/$path.png")

    private fun <T : net.minecraft.world.entity.Entity> ballRenderer(
        context: EntityRendererProvider.Context,
        texturePath: String,
        scale: Float,
    ): BedrockProjectileRenderer<T> = BedrockProjectileRenderer(
        context,
        ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "bedrock/models/entity/energy_ball.geometry.json"),
        ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "bedrock/animations/entity/energy_ball.animation.json"),
        "animation.energy_ball.fly",
        entityTexture(texturePath),
        scale,
    )
}
