package com.dec.decisland.item.category

import com.dec.decisland.block.ModBlocks
import com.dec.decisland.block.category.SimplePlant
import com.dec.decisland.DecIsland
import com.dec.decisland.item.CustomItemProperties
import com.dec.decisland.item.ItemConfig
import com.dec.decisland.item.ModCreativeModeTabs
import com.dec.decisland.item.ModItems
import com.dec.decisland.item.ModToolMaterial
import com.dec.decisland.entity.projectile.dart.DartDefinition
import com.dec.decisland.entity.projectile.dart.ModDarts
import com.dec.decisland.item.custom.*
import com.dec.decisland.entity.ModEntities
import com.dec.decisland.entity.GeneratedMobs
import com.dec.decisland.entity.projectile.BedrockSpecialProjectile
import com.dec.decisland.entity.projectile.FrozenBallProjectile
import com.dec.decisland.item.custom.dart.Dart
import com.dec.decisland.network.Networking
import com.dec.decisland.item.gun.EverlastingWinterFlintlock
import com.dec.decisland.item.gun.Flintlock
import com.dec.decisland.item.gun.FlintlockBullet
import com.dec.decisland.item.gun.FlintlockPro
import com.dec.decisland.item.gun.GhostFlintlock
import com.dec.decisland.item.gun.LavaFlintlock
import com.dec.decisland.item.gun.ShortFlintlock
import com.dec.decisland.item.gun.StarFlintlock
import com.dec.decisland.item.gun.StormFlintlock
import com.dec.decisland.tag.ModItemTags
import net.minecraft.data.models.model.ModelTemplate
import net.minecraft.data.models.model.ModelTemplates
import net.minecraft.core.Holder
import net.minecraft.core.component.DataComponents
import net.minecraft.resources.ResourceLocation
import net.minecraft.tags.ItemTags
import net.minecraft.tags.TagKey
import com.dec.decisland.item.ToolMaterial
import com.dec.decisland.item.compat.axe
import com.dec.decisland.item.compat.enchantable
import com.dec.decisland.item.compat.repairable
import com.dec.decisland.item.compat.sword
import com.dec.decisland.item.compat.useCooldown
import net.minecraft.world.food.FoodProperties
import net.minecraft.world.effect.MobEffect
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items.STICK
import net.minecraft.world.item.Items
import net.minecraft.world.item.component.Unbreakable
import net.minecraft.sounds.SoundEvents
import net.minecraft.sounds.SoundSource
import net.neoforged.neoforge.registries.DeferredItem
import java.util.function.Function
import java.util.function.Supplier

object Weapon {
    private val thrownWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.THROWN_WEAPON)
    private val dartWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.THROWN_WEAPON, ModItemTags.DART)
    private val sundriesThrownWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.THROWN_WEAPON, ModItemTags.SUNDRIES)
    private val gunWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.RANGE_WEAPON, ModItemTags.GUN)
    private val catapultWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.RANGE_WEAPON, ModItemTags.CATAPULT)
    private val staffWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MAGIC_WEAPON, ModItemTags.STAFF)
    private val magicBookWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MAGIC_WEAPON, ModItemTags.MAGIC_BOOK)
    private val swordWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MELEE_WEAPON, ModItemTags.SWORD)
    private val sickleWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MELEE_WEAPON, ModItemTags.SICKLE)
    private val katanaWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MELEE_WEAPON, ModItemTags.KATANA)
    private val daggerWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MELEE_WEAPON, ModItemTags.DAGGER)
    private val battleaxeWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MELEE_WEAPON, ModItemTags.AXE)
    private val rapierWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MELEE_WEAPON, ModItemTags.RAPIER)

    private fun configuredStaff(
        name: String,
        manaCost: Float,
        durability: Int,
        cooldown: Float,
        lang: Map<String, String>,
    ): DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder(name, lang)
            .func { properties -> BedrockConfiguredStaff(properties, manaCost) }
            .props { Item.Properties().stacksTo(1).durability(durability).useCooldown(cooldown).enchantable(15) }
            .tags(staffWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    private fun configuredSword(
        name: String,
        damage: Float,
        durability: Int,
        cooldown: Float,
        manaCost: Float,
        lang: Map<String, String>,
    ): DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder(name, lang)
            .func { properties -> BedrockConfiguredWeapon(properties, manaCost) }
            .props { Item.Properties().sword(ModToolMaterial.STEEL_SWORD, damage, -2.4f).stacksTo(1).durability(durability).useCooldown(cooldown).enchantable(15) }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    private fun configuredProjectileStaff(
        name: String,
        manaCost: Float,
        durability: Int,
        cooldown: Float,
        shots: Int = 1,
        launchPowers: List<Float>? = null,
        inaccuracy: Float = 2.0f,
        durabilityCost: Int = 1,
        projectile: (net.minecraft.world.level.Level, net.minecraft.world.entity.LivingEntity, net.minecraft.world.item.ItemStack) -> net.minecraft.world.entity.projectile.Projectile,
        lang: Map<String, String>,
    ): DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder(name, lang)
            .func { properties -> BedrockConfiguredProjectileStaff(properties, manaCost, projectile, launchPowers ?: List(shots) { 1.0f }, inaccuracy, durabilityCost, (cooldown * 20.0f).toInt()) }
            .props { Item.Properties().stacksTo(1).durability(durability).useCooldown(cooldown).enchantable(15) }
            .tags(staffWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    private fun configuredProjectileSword(
        name: String,
        damage: Float,
        durability: Int,
        cooldown: Float,
        manaCost: Float,
        shots: Int = 1,
        launchPowers: List<Float>? = null,
        inaccuracy: Float = 2.0f,
        durabilityCost: Int = 1,
        projectile: (net.minecraft.world.level.Level, net.minecraft.world.entity.LivingEntity, net.minecraft.world.item.ItemStack) -> net.minecraft.world.entity.projectile.Projectile,
        lang: Map<String, String>,
    ): DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder(name, lang)
            .func { properties -> BedrockConfiguredProjectileWeapon(properties, manaCost, projectile, launchPowers ?: List(shots) { 1.0f }, inaccuracy, durabilityCost, (cooldown * 20.0f).toInt()) }
            .props { Item.Properties().sword(ModToolMaterial.STEEL_SWORD, damage, -2.4f).stacksTo(1).durability(durability).useCooldown(cooldown).enchantable(15) }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    private fun configuredProjectileRanged(
        name: String,
        manaCost: Float,
        durability: Int,
        cooldown: Float,
        launchPowers: List<Float>,
        inaccuracy: Float,
        projectile: (net.minecraft.world.level.Level, net.minecraft.world.entity.LivingEntity, net.minecraft.world.item.ItemStack) -> net.minecraft.world.entity.projectile.Projectile,
        lang: Map<String, String>,
    ): DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder(name, lang)
            .func { properties -> BedrockConfiguredProjectileWeapon(properties, manaCost, projectile, launchPowers, inaccuracy, 1, (cooldown * 20.0f).toInt()) }
            .props { Item.Properties().stacksTo(1).durability(durability).useCooldown(cooldown).enchantable(15) }
            .tags(gunWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    private fun configuredSummon(
        name: String,
        manaCost: Float,
        durability: Int,
        cooldown: Float,
        tags: List<TagKey<Item>> = staffWeaponTags,
        lifetimeTicks: Int = 200,
        spawnVerticalOffset: Double = 0.0,
        spawnForwardOffset: Double = 0.9,
        launchPower: Double = 0.18,
        spawnParticleId: ResourceLocation? = null,
        despawnParticleId: ResourceLocation? = null,
        castSound: net.minecraft.sounds.SoundEvent = SoundEvents.AMETHYST_BLOCK_BREAK,
        enchantability: Int = 15,
        entityFactory: (net.minecraft.server.level.ServerLevel) -> net.minecraft.world.entity.Mob,
        lang: Map<String, String>,
        spawnEffects: (net.minecraft.world.entity.Mob) -> Unit = {},
    ): DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder(name, lang)
            .func { properties ->
                BedrockSummonWeapon(
                    properties,
                    manaCost,
                    entityFactory,
                    lifetimeTicks,
                    (cooldown * 20.0f).toInt(),
                    spawnVerticalOffset,
                    spawnForwardOffset,
                    launchPower,
                    spawnParticleId,
                    despawnParticleId,
                    castSound,
                    spawnEffects,
                )
            }
            .props { Item.Properties().stacksTo(1).durability(durability).useCooldown(cooldown).enchantable(enchantability) }
            .tags(tags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    private fun specialProjectile(
        entityType: java.util.function.Supplier<net.minecraft.world.entity.EntityType<BedrockSpecialProjectile>>,
        variant: String? = null,
    ): (net.minecraft.world.level.Level, net.minecraft.world.entity.LivingEntity, net.minecraft.world.item.ItemStack) -> net.minecraft.world.entity.projectile.Projectile =
        { level, owner, stack -> BedrockSpecialProjectile.create(level, owner, stack, entityType.get(), variant) }

    private fun bedrockShot(
        entityType: Supplier<net.minecraft.world.entity.EntityType<BedrockSpecialProjectile>>,
        power: Float,
        inaccuracy: Float,
    ): BedrockConfiguredProjectileItem.Shot =
        BedrockConfiguredProjectileItem.Shot(
            factory = { level, owner, stack -> BedrockSpecialProjectile.create(level, owner, stack, entityType.get()) },
            power = power,
            inaccuracy = inaccuracy,
        )

    @JvmField
    val AMETHYST_DART: DeferredItem<Item> = registerDart(ModDarts.AMETHYST_DART)

    @JvmField
    val COPPER_DART: DeferredItem<Item> = registerDart(ModDarts.COPPER_DART)

    @JvmField
    val CORAL_DART: DeferredItem<Item> = registerDart(ModDarts.CORAL_DART)

    @JvmField
    val DIAMOND_DART: DeferredItem<Item> = registerDart(ModDarts.DIAMOND_DART)

    @JvmField
    val EMERALD_DART: DeferredItem<Item> = registerDart(ModDarts.EMERALD_DART)

    @JvmField
    val EVERLASTING_WINTER_DART: DeferredItem<Item> = registerDart(ModDarts.EVERLASTING_WINTER_DART)

    @JvmField
    val FROZEN_DART: DeferredItem<Item> = registerDart(ModDarts.FROZEN_DART)

    @JvmField
    val GOLD_DART: DeferredItem<Item> = registerDart(ModDarts.GOLD_DART)

    @JvmField
    val IRON_DART: DeferredItem<Item> = registerDart(ModDarts.IRON_DART)

    @JvmField
    val LAVA_DART: DeferredItem<Item> = registerDart(ModDarts.LAVA_DART)

    @JvmField
    val NETHERITE_DART: DeferredItem<Item> = registerDart(ModDarts.NETHERITE_DART)

    @JvmField
    val POISON_DART: DeferredItem<Item> = registerDart(ModDarts.POISON_DART)

    @JvmField
    val STEEL_DART: DeferredItem<Item> = registerDart(ModDarts.STEEL_DART)

    @JvmField
    val STONE_DART: DeferredItem<Item> = registerDart(ModDarts.STONE_DART)

    @JvmField
    val STREAM_DART: DeferredItem<Item> = registerDart(ModDarts.STREAM_DART)

    @JvmField
    val WOOD_DART: DeferredItem<Item> = registerDart(ModDarts.WOOD_DART)

    @JvmField
    val WOODEN_STAFF: DeferredItem<Item> = registerStaff(
        "wooden_staff",
        ::WoodenStaff,
        durability = 60,
        cooldown = 0.8f,
        enchantability = 15,
        repairTag = ItemTags.PLANKS,
        burnTime = 10,
    )

    @JvmField
    val AMETHYST_RAY_STAFF: DeferredItem<Item> = registerStaff(
        "amethyst_ray_staff",
        ::AmethystRayStaff,
        durability = 354,
        cooldown = 1.0f,
        enchantability = 20,
        repairItem = Supplier { Items.AMETHYST_SHARD },
    )

    @JvmField
    val BLIZZARD_STAFF: DeferredItem<Item> = registerStaff(
        "blizzard_staff",
        ::BlizzardStaff,
        durability = 855,
        cooldown = 0.7f,
        enchantability = 24,
        repairItem = Supplier { Material.ICE_INGOT.get() },
    )

    @JvmField
    val DEEP_STAFF: DeferredItem<Item> = registerStaff(
        "deep_staff",
        ::DeepStaff,
        durability = 1045,
        cooldown = 1.0f,
        enchantability = 17,
    )

    @JvmField
    val DIAMOND_STAFF: DeferredItem<Item> = registerStaff(
        "diamond_staff",
        ::DiamondStaff,
        durability = 1671,
        cooldown = 1.8f,
    )

    @JvmField
    val EMERALD_STAFF: DeferredItem<Item> = registerStaff(
        "emerald_staff",
        ::EmeraldStaff,
        durability = 326,
        cooldown = 0.5f,
        enchantability = 27,
        repairItem = Supplier { Items.EMERALD },
    )

    @JvmField
    val EVERLASTING_WINTER_STAFF: DeferredItem<Item> = registerStaff(
        "everlasting_winter_staff",
        ::EverlastingWinterStaff,
        durability = 1700,
        cooldown = 1.0f,
        enchantability = 27,
        repairItem = Supplier { Material.ICE_INGOT.get() },
    )

    @JvmField
    val FLARE_MAGIC_BOOK: DeferredItem<Item> = registerMagicBook(
        "flare_magic_book",
        ::FlareMagicBook,
        durability = 4096,
        enchantability = 20,
        repairItem = Supplier { Material.STAR_DEBRIS.get() },
        burnTime = 20,
    )

    @JvmField
    val FROZEN_RAY_STAFF: DeferredItem<Item> = registerStaff(
        "frozen_ray_staff",
        ::FrozenRayStaff,
        durability = 476,
        cooldown = 0.6f,
        enchantability = 15,
        repairItem = Supplier { Material.ICE_INGOT.get() },
    )

    @JvmField
    val FROZEN_STAFF: DeferredItem<Item> = registerStaff(
        "frozen_staff",
        ::FrozenStaff,
        durability = 436,
        repairItem = Supplier { Material.ICE_INGOT.get() },
    )

    @JvmField
    val GIANT_IVY: DeferredItem<Item> = registerStaff(
        "giant_ivy",
        ::GiantIvy,
        durability = 288,
        cooldown = 0.2f,
        enchantability = 25,
    )

    @JvmField
    val GOLDEN_STAFF: DeferredItem<Item> = registerStaff(
        "golden_staff",
        ::GoldenStaff,
        durability = 33,
        cooldown = 0.6f,
        enchantability = 35,
    )

    @JvmField
    val IRON_STAFF: DeferredItem<Item> = registerStaff(
        "iron_staff",
        ::IronStaff,
        durability = 251,
        cooldown = 1.25f,
        enchantability = 17,
        repairItem = Supplier { Items.IRON_INGOT },
    )

    @JvmField
    val JELLYFISH_STAFF: DeferredItem<Item> = registerStaff(
        "jellyfish_staff",
        ::JellyfishStaff,
        durability = 275,
        cooldown = 0.3f,
        enchantability = 32,
    )

    @JvmField
    val LAPIS_STAFF: DeferredItem<Item> = registerStaff(
        "lapis_staff",
        ::LapisStaff,
        durability = 121,
        cooldown = 0.5f,
        enchantability = 40,
        repairItem = Supplier { Items.LAPIS_LAZULI },
    )

    @JvmField
    val LAPIS_MAGIC_BOOK: DeferredItem<Item> = registerMagicBook(
        "lapis_magic_book",
        ::LapisMagicBook,
        durability = 156,
        cooldown = 0.05f,
        repairItem = Supplier { Items.LAPIS_LAZULI },
        burnTime = 10,
        tags = emptyList(),
    )

    @JvmField
    val SNOWBALL_MAGIC_BOOK: DeferredItem<Item> = registerMagicBook(
        "snowball_magic_book",
        ::SnowballMagicBook,
        durability = 436,
        cooldown = 0.5f,
        enchantability = 5,
        repairItem = Supplier { Material.ICE_INGOT.get() },
        burnTime = 10,
    )

    @JvmField
    val STORM_STAFF: DeferredItem<Item> = registerStaff(
        "storm_staff",
        ::StormStaff,
        durability = 434,
        cooldown = 0.8f,
        enchantability = 24,
        repairItem = Supplier { Material.STREAM_STONE.get() },
    )

    @JvmField
    val SOUL_STAFF: DeferredItem<Item> = registerStaff(
        "soul_staff",
        ::SoulStaff,
        durability = 189,
        cooldown = 0.9f,
        enchantability = 14,
    )

    @JvmField
    val THUNDER_STAFF: DeferredItem<Item> = registerStaff(
        "thunder_staff",
        ::ThunderStaff,
        durability = 34,
        cooldown = 1.5f,
        enchantability = 1,
    )

    @JvmField
    val WAVE_MAGIC_BOOK: DeferredItem<Item> = registerMagicBook(
        "wave_magic_book",
        ::WaveMagicBook,
        durability = 533,
        cooldown = 0.6f,
        enchantability = 18,
        repairItem = Supplier { Material.STREAM_STONE.get() },
        burnTime = 10,
    )

    // Bedrock item definitions without a dedicated NeoForge implementation.
    // They use the shared configured adapters above so their registration,
    // mana usage, cooldowns, tags and models remain consistent.
    @JvmField val ANGEL_PURIFICATION = configuredProjectileSword("angel_purification", 7.0f, 502, 3.0f, 0.0f, launchPowers = listOf(1.0f), inaccuracy = 2.0f, projectile = specialProjectile(ModEntities.ANGEL_PURIFICATION_BLADE), lang = mapOf("en_us" to "Angel Purification", "zh_cn" to "净化使者"))
    @JvmField val BAMBOO_YATAGHAN = configuredProjectileSword("bamboo_yataghan", 6.0f, 60, 1.5f, 0.0f, launchPowers = listOf(3.0f), inaccuracy = 3.0f, durabilityCost = 7, projectile = specialProjectile(ModEntities.BAMBOO_YATAGHAN_PROJECTILE), lang = mapOf("en_us" to "Bamboo Yataghan", "zh_cn" to "竹长剑"))
    @JvmField val BLUE_OF_THE_SEA = configuredProjectileSword("blue_of_the_sea", 6.0f, 412, 0.7f, 3.0f, launchPowers = listOf(3.0f, 1.0f, 0.6f, 0.6f), inaccuracy = 12.0f, projectile = specialProjectile(ModEntities.HARD_BUBBLE), lang = mapOf("en_us" to "Blue Of The Sea", "zh_cn" to "海之忧伤"))
    @JvmField val RADIATE_SWORD = configuredProjectileSword("radiate_sword", 10.0f, 1024, 0.2f, 2.0f, launchPowers = listOf(0.4f), inaccuracy = 15.0f, projectile = specialProjectile(ModEntities.RADIATE_FOG), lang = mapOf("en_us" to "Radiate Sword", "zh_cn" to "堕落圣刃"))
    @JvmField val STAR_SWORD: DeferredItem<Item> = ModItems.registerItem(ItemConfig.Builder("star_sword", mapOf("en_us" to "The Bursting Star", "zh_cn" to "迸发之星")).func(::BedrockChargedStarSword).props { Item.Properties().sword(ModToolMaterial.STEEL_SWORD, 12.0f, -2.4f).stacksTo(1).durability(4096).enchantable(10) }.tags(swordWeaponTags).modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM).creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB).build())
    @JvmField val STORM_GIANT_SWORD: DeferredItem<Item> = ModItems.registerItem(ItemConfig.Builder("storm_giant_sword", mapOf("en_us" to "Storm Giant Sword", "zh_cn" to "风暴巨剑")).func(::BedrockStormGiantSword).props { Item.Properties().sword(ModToolMaterial.STEEL_SWORD, 6.0f, -2.4f).stacksTo(1).durability(533).useCooldown(2.0f) }.tags(swordWeaponTags).modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM).creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB).build())
    @JvmField val VILLAGE_GUARDIAN: DeferredItem<Item> = ModItems.registerItem(ItemConfig.Builder("village_guardian", mapOf("en_us" to "Village Guardian", "zh_cn" to "村庄守卫")).func(::BedrockVillageGuardianWeapon).props { Item.Properties().sword(ModToolMaterial.STEEL_SWORD, 6.0f, -2.4f).stacksTo(1).durability(513).useCooldown(60.0f).enchantable(15) }.tags(swordWeaponTags).modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM).creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB).build())
    @JvmField val DESTROY_STAFF: DeferredItem<Item> = ModItems.registerItem(ItemConfig.Builder("destroy_staff", mapOf("en_us" to "Destroy Staff", "zh_cn" to "破坏法杖")).func { properties -> BedrockBlockBreakerWeapon(properties, BedrockBlockBreakerWeapon.DESTROY_STAFF_BLOCKS) }.props { Item.Properties().sword(ModToolMaterial.STEEL_SWORD, 5.0f, -2.4f).stacksTo(1).durability(5651) }.tags(swordWeaponTags).modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM).creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB).build())
    @JvmField val GOD_OF_DESTROY: DeferredItem<Item> = ModItems.registerItem(ItemConfig.Builder("god_of_destroy", mapOf("en_us" to "God Of Destroy", "zh_cn" to "破坏之神")).func { properties -> BedrockBlockBreakerWeapon(properties, BedrockBlockBreakerWeapon.GOD_OF_DESTROY_BLOCKS) }.props { Item.Properties().sword(ModToolMaterial.STEEL_SWORD, 6.0f, -2.4f).stacksTo(1).durability(12310) }.tags(swordWeaponTags).modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM).creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB).build())
    @JvmField val CATAPULT: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("catapult", mapOf("en_us" to "Catapult", "zh_cn" to "弹弓"))
            .func(::CatapultItem)
            .props { Item.Properties().stacksTo(1).durability(75).useCooldown(1.5f) }
            .tags(catapultWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )
    @JvmField val ECHO_OF_DEEP = configuredProjectileRanged("echo_of_deep", 15.0f, 2012, 1.0f, launchPowers = listOf(1.0f, 0.2f), inaccuracy = 0.1f, projectile = specialProjectile(ModEntities.BULLET_BY_ECHO_OF_DEEP), lang = mapOf("en_us" to "Echo of Deep", "zh_cn" to "深渊回影"))
    @JvmField val BAT_STAFF = configuredSummon("bat_staff", 4.0f, 98, 0.9f, entityFactory = { GeneratedMobs.LITTLE_BAT.get().create(it)!! }, lang = mapOf("en_us" to "Bat Staff", "zh_cn" to "蝙蝠法杖"))
    @JvmField val BLAZE_STAFF = configuredSummon("blaze_staff", 6.0f, 346, 0.9f, entityFactory = { GeneratedMobs.FIRE_STORM.get().create(it)!! }, lang = mapOf("en_us" to "Blaze Staff", "zh_cn" to "烈焰法杖"))
    @JvmField val CHAOS_STAFF = configuredSummon("chaos_staff", 10.0f, 268, 2.0f, entityFactory = { GeneratedMobs.SON_OF_CHAOS.get().create(it)!! }, lang = mapOf("en_us" to "Chaos Staff", "zh_cn" to "混沌召唤杖"))
    @JvmField val CHICKEN_STAFF = configuredSummon("chicken_staff", 3.0f, 34, 0.9f, lifetimeTicks = 160, entityFactory = { GeneratedMobs.ANGRY_CHICKEN.get().create(it)!! }, lang = mapOf("en_us" to "Chicken Staff", "zh_cn" to "小鸡法杖"))
    @JvmField val DUST_STAFF = configuredSummon("dust_staff", 6.0f, 268, 1.0f, lifetimeTicks = 400, entityFactory = { GeneratedMobs.ELF_OF_DUST.get().create(it)!! }, lang = mapOf("en_us" to "Dust Staff", "zh_cn" to "尘埃召唤杖"))
    @JvmField val GOD_OF_SUN = configuredProjectileStaff("god_of_sun", 7.0f, 356, 1.5f, launchPowers = listOf(1.0f), projectile = specialProjectile(ModEntities.SUN_ENERGY), lang = mapOf("en_us" to "God Of Sun", "zh_cn" to "太阳神"))
    @JvmField val NATURAL_SPEAR = configuredSummon("natural_spear", 9.0f, 103, 1.1f, entityFactory = { GeneratedMobs.SON_OF_NATURE.get().create(it)!! }, lang = mapOf("en_us" to "Natural Spear", "zh_cn" to "自然之矛"))
    @JvmField val RADIATE_SPREADER = configuredProjectileStaff("radiate_spreader", 8.0f, 647, 1.5f, launchPowers = listOf(0.4f, 0.4f, 0.4f), projectile = specialProjectile(ModEntities.RADIATE_CLOUD), lang = mapOf("en_us" to "Radiate Spreader", "zh_cn" to "堕落之神"))
    @JvmField val SPIDER_STAFF = configuredSummon("spider_staff", 1.0f, 34, 0.4f, lifetimeTicks = 160, entityFactory = { GeneratedMobs.FRIENDLY_SPIDER.get().create(it)!! }, lang = mapOf("en_us" to "Spider Staff", "zh_cn" to "蜘蛛法杖"))
    @JvmField val WOODEN_ENCHANT_BOOK = configuredSummon("wooden_enchant_book", 5.0f, 189, 1.0f, tags = magicBookWeaponTags, entityFactory = { GeneratedMobs.GHOST_WOODEN_SWORD.get().create(it)!! }, lang = mapOf("en_us" to "Wooden Enchant Book", "zh_cn" to "木制附魔书"))

    @JvmField val BOMBER_BULLET: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("bomber_bullet", mapOf("en_us" to "Bomber Bullet", "zh_cn" to "轰炸弹"))
            .props { Item.Properties().stacksTo(64) }
            .modelTemplate(ModelTemplates.FLAT_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )
    @JvmField val BOMBER: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("bomber", mapOf("en_us" to "Bomber", "zh_cn" to "轰炸者"))
            .func { properties ->
                BedrockConfiguredProjectileItem(
                    properties,
                    shots = { _, _, _ -> List(3) { bedrockShot(ModEntities.FAKE_FIREBALL, 3.0f, 5.0f) } },
                    cooldownTicks = 40,
                    consumeSelf = false,
                    durabilityCost = 1,
                    findAmmo = { player ->
                        when {
                            player.offhandItem.`is`(BOMBER_BULLET.get()) -> player.offhandItem
                            else -> player.inventory.items.firstOrNull { it.`is`(BOMBER_BULLET.get()) }
                        }
                    },
                    consumeAmmo = true,
                    beforeLaunch = { level, player ->
                        Networking.sendBedrockEmitterToNearby(
                            level,
                            ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "flintlock_smoke_particle"),
                            player.eyePosition.add(player.getViewVector(0.0f)),
                            64.0,
                            2,
                        )
                    },
                    afterLaunch = { _, player ->
                        if (player is net.minecraft.server.level.ServerPlayer) {
                            Networking.sendRecoil(player, 2.0f, 0.0f)
                        }
                    },
                    launchSound = SoundEvents.GENERIC_EXPLODE.value(),
                )
            }
            .props { Item.Properties().stacksTo(1).durability(352).useCooldown(2.0f).enchantable(10) }
            .tags(gunWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField val GHOST_SUMMONER = configuredSummon(
        "ghost_summoner",
        10.0f,
        2144,
        0.2f,
        lifetimeTicks = 200,
        spawnVerticalOffset = 1.6,
        spawnForwardOffset = 1.3,
        launchPower = 1.0,
        spawnParticleId = ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "summon_staff_spawn"),
        despawnParticleId = ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "summon_staff_spawn_disappear"),
        enchantability = 27,
        entityFactory = { GeneratedMobs.FRIENDLY_LITTLE_SOUL.get().create(it)!! },
        spawnEffects = { mob ->
            mob.addEffect(MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 100, 5))
            mob.addEffect(MobEffectInstance(MobEffects.INVISIBILITY, 140, 0))
        },
        lang = mapOf("en_us" to "Ghost Summoner", "zh_cn" to "唤魂者"),
    )

    @JvmField
    val FLINTLOCK_BULLET: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("flintlock_bullet")
            .func(::FlintlockBullet)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val STICKY_ASH: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("sticky_ash")
            .func(::StickyAsh)
            .props { Item.Properties().stacksTo(64).useCooldown(0.05f) }
            .tags(sundriesThrownWeaponTags)
            .customProp(CustomItemProperties.Builder().burnTime(20).build())
            .modelTemplate(ModelTemplates.FLAT_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val FROZEN_BALL: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("frozen_ball")
            .func(::FrozenBall)
            .tags(sundriesThrownWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val DRAGON_FIREBALL_BY_PLAYER: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("dragon_fireball_by_player", mapOf("en_us" to "Dragon Fireball", "zh_cn" to "龙息弹"))
            .func { properties ->
                BedrockConfiguredProjectileItem(
                    properties,
                    shots = { _, _, _ -> listOf(bedrockShot(ModEntities.DRAGON_FIREBALL_BY_PLAYER, 1.3f, 10.0f)) },
                    cooldownTicks = 60,
                )
            }
            .props { Item.Properties().stacksTo(64).useCooldown(3.0f) }
            .tags(sundriesThrownWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val GRAPESHOT_FROZEN_BALL: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("grapeshot_frozen_ball", mapOf("en_us" to "Grapeshot Frozen Ball", "zh_cn" to "霰弹冰霜魔法球"))
            .func { properties ->
                BedrockConfiguredProjectileItem(
                    properties,
                    shots = { _, _, _ ->
                        listOf(
                            BedrockConfiguredProjectileItem.Shot(
                                factory = { level, player, stack ->
                                    FrozenBallProjectile(level, player, ItemStack(FROZEN_BALL.get())).also {
                                        val view = player.getViewVector(0.0f)
                                        val position = player.eyePosition.add(view.scale(1.5))
                                        it.setPos(position.x, position.y, position.z)
                                    }
                                },
                                power = 1.9f,
                                inaccuracy = 3.0f,
                            ),
                        ) + List(5) { bedrockShot(ModEntities.FROZEN_BALL_INACCURATED, 1.8f, 40.0f) }
                    },
                    cooldownTicks = 20,
                    beforeLaunch = { level, player ->
                        Networking.sendBedrockEmitterToNearby(
                            level,
                            ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "everlasting_winter_seep_particle"),
                            player.position(),
                            64.0,
                            6,
                        )
                    },
                    launchSound = SoundEvents.SNOW_GOLEM_SHOOT,
                )
            }
            .props { Item.Properties().stacksTo(64).useCooldown(1.0f) }
            .tags(sundriesThrownWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val LEAVES_KNIFE: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("leaves_knife", mapOf("en_us" to "Leaves Knife", "zh_cn" to "绿叶飞刀"))
            .func { properties ->
                BedrockConfiguredProjectileItem(
                    properties,
                    shots = { _, _, _ -> listOf(bedrockShot(ModEntities.LEAVES_KNIFE, 1.9f, 10.0f)) },
                    cooldownTicks = 10,
                )
            }
            .props { Item.Properties().stacksTo(64).useCooldown(0.5f) }
            .tags(sundriesThrownWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val LEVITATION_CLOUD: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("levitation_cloud", mapOf("en_us" to "Levitation Cloud", "zh_cn" to "悬浮云"))
            .func { properties ->
                BedrockConfiguredProjectileItem(
                    properties,
                    shots = { _, _, _ -> listOf(bedrockShot(ModEntities.LEVITATION_CLOUD, 0.75f, 15.0f)) },
                    cooldownTicks = 40,
                )
            }
            .props { Item.Properties().stacksTo(64).useCooldown(2.0f) }
            .tags(sundriesThrownWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val POISON_BAG: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("poison_bag", mapOf("en_us" to "Poison Bag", "zh_cn" to "毒囊"))
            .func { properties ->
                BedrockConfiguredProjectileItem(
                    properties,
                    shots = { _, _, _ -> List(20) { bedrockShot(ModEntities.POISON_POWDER, 0.9f, 20.0f) } },
                    cooldownTicks = 50,
                    beforeLaunch = { level, player ->
                        level.playSound(null, player.x, player.y, player.z, SoundEvents.SNOW_GOLEM_SHOOT, SoundSource.PLAYERS, 1.0f, 1.0f)
                    },
                    launchSound = null,
                )
            }
            .props { Item.Properties().stacksTo(64).useCooldown(2.5f) }
            .tags(sundriesThrownWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val SOUL_FIREBALL: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("soul_fireball", mapOf("en_us" to "Soul Fireball", "zh_cn" to "灵魂烈焰弹"))
            .func { properties ->
                BedrockConfiguredProjectileItem(
                    properties,
                    shots = { _, _, _ -> listOf(bedrockShot(ModEntities.SOUL_FIREBALL, 1.3f, 15.0f)) },
                    cooldownTicks = 30,
                )
            }
            .props { Item.Properties().stacksTo(64).useCooldown(1.5f) }
            .tags(sundriesThrownWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val MIND_CONTROLLER: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("mind_controller")
            .func(::MindController)
            .tags(sundriesThrownWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val MUDDY_BALL: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("muddy_ball")
            .func(::MuddyBall)
            .props { Item.Properties().stacksTo(64).useCooldown(1.0f) }
            .tags(thrownWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val FIREFLY_BOTTLE: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("firefly_bottle")
            .func(::FireflyBottle)
            .props { Item.Properties().stacksTo(64) }
            .tags(thrownWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val SMOKE_BOMB: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("smoke_bomb")
            .func(::SmokeBomb)
            .props { Item.Properties().stacksTo(64).useCooldown(3.0f) }
            .tags(thrownWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val GAS_BOMB: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("gas_bomb")
            .func(::GasBomb)
            .props { Item.Properties().stacksTo(64).useCooldown(4.0f) }
            .tags(sundriesThrownWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val THROWABLE_BOMB: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("throwable_bomb")
            .func(::ThrowableBomb)
            .props { Item.Properties().stacksTo(64).useCooldown(1.2f) }
            .tags(sundriesThrownWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val FLINTLOCK: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("flintlock")
            .func(::Flintlock)
            .props { Item.Properties().stacksTo(1).durability(230).enchantable(13) }
            .tags(gunWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val FLINTLOCK_PRO: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("flintlock_pro")
            .func(::FlintlockPro)
            .props { Item.Properties().stacksTo(1).durability(784).enchantable(14) }
            .tags(gunWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val SHORT_FLINTLOCK: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("short_flintlock")
            .func(::ShortFlintlock)
            .props { Item.Properties().stacksTo(1).durability(120).enchantable(10) }
            .tags(gunWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val EVERLASTING_WINTER_FLINTLOCK: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("everlasting_winter_flintlock")
            .func(::EverlastingWinterFlintlock)
            .props { Item.Properties().stacksTo(1).durability(1668).enchantable(24) }
            .tags(gunWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val GHOST_FLINTLOCK: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("ghost_flintlock")
            .func(::GhostFlintlock)
            .props { Item.Properties().stacksTo(1).durability(3759).enchantable(18) }
            .tags(gunWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val LAVA_FLINTLOCK: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("lava_flintlock")
            .func(::LavaFlintlock)
            .props { Item.Properties().stacksTo(1).durability(968).enchantable(11) }
            .tags(gunWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val STAR_FLINTLOCK: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("star_flintlock")
            .func(::StarFlintlock)
            .props { Item.Properties().stacksTo(1).durability(3855).enchantable(17) }
            .tags(gunWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val STORM_FLINTLOCK: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("storm_flintlock")
            .func(::StormFlintlock)
            .props { Item.Properties().stacksTo(1).durability(394).enchantable(26) }
            .tags(gunWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val ABSOLUTE_ZERO: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("absolute_zero")
            .func(::AbsoluteZero)
            .props { Item.Properties().sword(ModToolMaterial.ABSOLUTE_ZERO, 3.0f, -2.4f).useCooldown(3.0f).stacksTo(1) }
            .tags(swordWeaponTags + ModItemTags.KATANA)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val BAMBOO_KATANA: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("bamboo_katana")
            .func(::BambooKatana)
            .props { Item.Properties().sword(ModToolMaterial.BAMBOO, 2.0f, -2.4f).useCooldown(2.5f).stacksTo(1) }
            .tags(katanaWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val BLOOD_MARE: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("blood_mare")
            .func(::BloodMare)
            .props { Item.Properties().sword(ModToolMaterial.BLOOD_MARE, 2.0f, -2.4f).useCooldown(2.0f).stacksTo(1) }
            .tags(katanaWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val CANDY_CANE: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("candy_cane")
            .props {
                Item.Properties()
                    .food(FoodProperties.Builder().nutrition(2).saturationModifier(0.2f).alwaysEdible().build())
                    .sword(ModToolMaterial.CANDY_CANE, 2.0f, -2.0f)
                    .stacksTo(1)
            }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val HARD_BAMBOO_KATANA: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("hard_bamboo_katana")
            .func(::HardBambooKatana)
            .props { Item.Properties().sword(ModToolMaterial.HARD_BAMBOO, 2.0f, -2.4f).useCooldown(2.2f).stacksTo(1) }
            .tags(katanaWeaponTags)
            .customProp(CustomItemProperties.Builder().burnTime(8).build())
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val ILLAGER_SWORD: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("illager_sword")
            .func(::IllagerSword)
            .props { Item.Properties().sword(ModToolMaterial.ILLAGER_SWORD, 2.0f, -2.4f).useCooldown(2.3f).stacksTo(1) }
            .tags(katanaWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val NIGHT_SWORD: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("night_sword")
            .func(::NightSword)
            .props { Item.Properties().sword(ModToolMaterial.NIGHT_SWORD, 7.0f, -2.4f).useCooldown(2.0f).stacksTo(1) }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val DECREPIT_ATLANTIS: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("decrepit_atlantis")
            .props {
                Item.Properties()
                    .sword(ModToolMaterial.DECREPIT_ATLANTIS, 5.0f, -2.4f)
                    .stacksTo(1)
                    .component(DataComponents.UNBREAKABLE, Unbreakable(true))
            }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val SWORD_OF_GUARD: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("sword_of_guard")
            .func(::SwordOfGuardItem)
            .props {
                Item.Properties()
                    .sword(ModToolMaterial.SWORD_OF_GUARD, 3.0f, -2.4f)
                    .useCooldown(1.0f)
                    .stacksTo(1)
                    .repairable(Items.IRON_INGOT)
            }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val SWORD_OF_HALLOWEEN: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("sword_of_halloween")
            .func(::SwordOfHalloweenItem)
            .props {
                Item.Properties()
                    .sword(ModToolMaterial.SWORD_OF_HALLOWEEN, 3.0f, -2.4f)
                    .stacksTo(1)
                    .repairable(Items.IRON_INGOT)
            }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val GHOST_SWORD: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("ghost_sword")
            .func(::GhostSwordItem)
            .props {
                Item.Properties()
                    .sword(ModToolMaterial.GHOST_SWORD, 6.0f, -2.4f)
                    .stacksTo(1)
                    .repairable(Material.GHOST_INGOT.get())
            }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val DUST_DESTROYER: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("dust_destroyer")
            .func(::DustDestroyerItem)
            .props {
                Item.Properties()
                    .sword(ModToolMaterial.DUST_DESTROYER, 9.0f, -2.4f)
                    .useCooldown(0.5f)
                    .stacksTo(1)
                    .repairable(ModBlocks.ASH.get().asItem())
            }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val GROWTH: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("growth")
            .func(::GrowthItem)
            .props {
                Item.Properties()
                    .sword(ModToolMaterial.GROWTH_SWORD, 4.0f, -2.4f)
                    .useCooldown(1.0f)
                    .stacksTo(1)
                    .repairable(SimplePlant.DANDELION.get().asItem())
            }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    private fun registerBSword(name: String, material: ToolMaterial, damage: Float, cooldown: Float?, kind: BatchBSwordItem.Kind) = ModItems.registerItem(
        ItemConfig.Builder(name).func { p -> BatchBSwordItem(p, kind) }
            .props {
                Item.Properties().sword(material, damage, -2.4f).stacksTo(1).also {
                    if (cooldown != null) it.useCooldown(cooldown)
                }
            }
            .tags(swordWeaponTags).modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB).build())

    @JvmField val EVERLASTING_WINTER_SWORD = registerBSword("everlasting_winter_sword", ModToolMaterial.EVERLASTING_WINTER_SWORD, 7f, 1f, BatchBSwordItem.Kind.WINTER)
    @JvmField val SWORD_OF_DEEP = registerBSword("sword_of_deep", ModToolMaterial.SWORD_OF_DEEP, 12f, null, BatchBSwordItem.Kind.DEEP)
    @JvmField val VORTEX = registerBSword("vortex", ModToolMaterial.VORTEX, 7f, 0.5f, BatchBSwordItem.Kind.VORTEX)
    @JvmField val SCALE_SWORD = registerBSword("scale_sword", ModToolMaterial.SCALE_SWORD, 7f, 0.5f, BatchBSwordItem.Kind.SCALE)
    @JvmField val WARDEN_SWORD = registerBSword("warden_sword", ModToolMaterial.WARDEN_SWORD, 5f, 15f, BatchBSwordItem.Kind.WARDEN)
    @JvmField val WIND_OF_SHADOW = registerBSword("wind_of_shadow", ModToolMaterial.WIND_OF_SHADOW, 7f, 4f, BatchBSwordItem.Kind.SHADOW)
    @JvmField val THE_IMPERIAL_SWORD = registerBSword("the_imperial_sword", ModToolMaterial.THE_IMPERIAL_SWORD, 7f, null, BatchBSwordItem.Kind.IMPERIAL)

    @JvmField
    val NIGHTMARE: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("nightmare")
            .func(::Nightmare)
            .props { Item.Properties().stacksTo(1).durability(3442).useCooldown(0.5f).enchantable(27) }
            .tags(staffWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val THE_BLADE: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("the_blade")
            .func(::TheBlade)
            .props { Item.Properties().sword(ModToolMaterial.THE_BLADE, 2.0f, -2.4f).useCooldown(2.0f).stacksTo(1) }
            .tags(katanaWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val HARD_LOLLIPOP: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("hard_lollipop")
            .props {
                Item.Properties()
                    .food(
                        FoodProperties.Builder()
                            .nutrition(14)
                            .saturationModifier(0.8f)
                            .usingConvertsTo(STICK)
                            .build(),
                    )
                    .sword(ModToolMaterial.HARD_LOLLIPOP, 3.0f, -3.0f)
            }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val GINGERBREAD_SWORD: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("gingerbread_sword")
            .props {
                Item.Properties()
                    .food(FoodProperties.Builder().nutrition(5).saturationModifier(0.8f).alwaysEdible().build())
                    .sword(ModToolMaterial.GINGERBREAD_SWORD, 2.0f, -2.4f)
                    .repairable(Food.GINGERBREAD_MAN.get())
            }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val LOLLIPOP: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("lollipop")
            .props {
                Item.Properties()
                    .food(FoodProperties.Builder().nutrition(8).saturationModifier(0.8f).build())
                    .sword(ModToolMaterial.LOLLIPOP, 1.0f, -3.0f)
                    .repairable(ModItems.CANDY.get())
            }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val LONG_BREAD: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("long_bread")
            .props {
                Item.Properties()
                    .food(FoodProperties.Builder().nutrition(17).saturationModifier(0.8f).build())
                    .sword(ModToolMaterial.LONG_BREAD, 0.0f, -2.8f)
                    .repairable(Items.BREAD)
            }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val CACTUS_SWORD: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("cactus_sword")
            .props { Item.Properties().sword(ModToolMaterial.CACTUS, 2.0f, -2.7f) }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val CORRUPTED_SWORD: DeferredItem<Item> = ModItems.registerItem(
        ItemConfig.Builder("corrupted_sword")
            .props { Item.Properties().sword(ModToolMaterial.CORRUPTED, 2.0f, -2.4f) }
            .tags(swordWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    )

    @JvmField
    val AMETHYST_SWORD: DeferredItem<Item> = registerSimpleSword(
        "amethyst_sword",
        "Amethyst Sword",
        "紫水晶剑",
        ModToolMaterial.AMETHYST_SWORD,
        repairItem = Supplier { Items.AMETHYST_SHARD },
    )

    @JvmField
    val BONE_SWORD: DeferredItem<Item> = registerSimpleSword(
        "bone_sword",
        "Bone Sword",
        "骨刃",
        ModToolMaterial.BONE_SWORD,
        repairItem = Supplier { Items.BONE },
    )

    @JvmField
    val CORAL_SWORD: DeferredItem<Item> = registerSimpleSword(
        "coral_sword",
        "Coral Sword",
        "珊瑚剑",
        ModToolMaterial.CORAL_SWORD,
        repairItem = Supplier { Material.CORAL_INGOT.get() },
    )

    @JvmField
    val EMERALD_SWORD: DeferredItem<Item> = registerSimpleSword(
        "emerald_sword",
        "Emerald Sword",
        "绿宝石剑",
        ModToolMaterial.EMERALD_SWORD,
        repairItem = Supplier { Items.EMERALD },
    )

    @JvmField
    val LAVA_SWORD: DeferredItem<Item> = registerSimpleSword(
        "lava_sword",
        "Lava Sword",
        "岩浆之剑",
        ModToolMaterial.LAVA_SWORD,
        repairItem = Supplier { Material.LAVA_INGOT.get() },
    )

    @JvmField
    val STEEL_SWORD: DeferredItem<Item> = registerSimpleSword(
        "steel_sword",
        "Steel Sword",
        "钢剑",
        ModToolMaterial.STEEL_SWORD,
        repairItem = Supplier { Material.STEEL_INGOT.get() },
    )

    @JvmField
    val TURTLE_SWORD: DeferredItem<Item> = registerSimpleSword(
        "turtle_sword",
        "Turtle Sword",
        "龟刃剑",
        ModToolMaterial.TURTLE_SWORD,
        repairItem = Supplier { Items.TURTLE_SCUTE },
    )

    @JvmField
    val SCIMITAR: DeferredItem<Item> = registerSimpleSword(
        "scimitar",
        "Scimitar",
        "弯刀",
        ModToolMaterial.SCIMITAR,
        attackSpeed = -2.2f,
        repairItem = Supplier { Items.IRON_INGOT },
    )

    @JvmField
    val CUDGEL: DeferredItem<Item> = registerSimpleSword(
        "cudgel",
        "Cudgel",
        "木棒",
        ModToolMaterial.CUDGEL,
        attackSpeed = -2.8f,
    )

    @JvmField
    val FANG_MACE: DeferredItem<Item> = registerSimpleSword(
        "fang_mace",
        "Fang Mace",
        "狼牙棒",
        ModToolMaterial.FANG_MACE,
        attackSpeed = -2.8f,
    )

    @JvmField
    val SHARP_CORAL: DeferredItem<Item> = registerSimpleSword(
        "sharp_coral",
        "Sharp Coral",
        "尖锐珊瑚",
        ModToolMaterial.SHARP_CORAL,
        attackSpeed = -2.1f,
        repairItem = Supplier { Material.CORAL_INGOT.get() },
    )

    @JvmField
    val BLIZZARD_SWORD: DeferredItem<Item> = registerSimpleSword(
        "blizzard_sword",
        "Blizzard Sword",
        "暴雪之剑",
        ModToolMaterial.BLIZZARD_SWORD,
        repairItem = Supplier { Material.ICE_INGOT.get() },
    )

    @JvmField
    val ICE_SWORD: DeferredItem<Item> = registerSimpleSword(
        "ice_sword",
        "Ice Sword",
        "冰棱",
        ModToolMaterial.ICE_SWORD,
        repairItem = Supplier { Material.ICE_INGOT.get() },
    )

    @JvmField
    val LAPIS_SWORD: DeferredItem<Item> = registerSimpleSword(
        "lapis_sword",
        "Lapis Sword",
        "青金石剑",
        ModToolMaterial.LAPIS_SWORD,
        repairItem = Supplier { Items.LAPIS_LAZULI },
    )

    @JvmField
    val BLOOD_SICKLE: DeferredItem<Item> = registerSickle(
        "blood_sickle",
        ModToolMaterial.BLOOD_SICKLE,
        config = SickleItem.SickleConfig.Builder("blood_sickle")
            .passiveSkill(
                SickleItem.PassiveSkillConfig.Builder()
                    .baseExtraDamage(1.0f)
                    .proc(
                        sickleProc(
                            9,
                            1.0f,
                            id("blood_sickle_particle"),
                            id("blood_spore_parasitic_particle"),
                            sickleEffect(MobEffects.MOVEMENT_SLOWDOWN, 5, 0),
                        ),
                    )
                    .proc(
                        sickleProc(
                            8,
                            0.0f,
                            id("blood_sickle_particle"),
                            id("blood_spore_parasitic_particle"),
                            sickleEffect(MobEffects.WEAKNESS, 5, 0),
                        ),
                    )
                    .build(),
            )
            .movementSpeedAddition(-0.01)
            .build(),
        itemFactory = { properties, sickleConfig -> BloodSickleItem(properties, sickleConfig) },
        repairItem = Supplier { Material.HEALTH_STONE.get() },
    )

    @JvmField
    val COPPER_SICKLE: DeferredItem<Item> = registerSickle(
        "copper_sickle",
        ModToolMaterial.COPPER_SICKLE,
        config = SickleItem.SickleConfig.Builder("copper_sickle")
            .passiveSkill(
                SickleItem.PassiveSkillConfig.Builder()
                    .baseExtraDamage(1.0f)
                    .proc(sickleProc(9, 0.0f, id("copper_sickle_particle"), null, sickleEffect(MobEffects.MOVEMENT_SLOWDOWN, 5, 0)))
                    .proc(sickleProc(8, 0.0f, id("copper_sickle_particle"), null, sickleEffect(MobEffects.WEAKNESS, 5, 0)))
                    .build(),
            )
            .movementSpeedAddition(-0.01)
            .build(),
        repairItem = Supplier { Items.COPPER_INGOT },
    )

    @JvmField
    val DIAMOND_SICKLE: DeferredItem<Item> = registerSickle(
        "diamond_sickle",
        ToolMaterial.DIAMOND,
        config = SickleItem.SickleConfig.Builder("diamond_sickle")
            .passiveSkill(
                SickleItem.PassiveSkillConfig.Builder()
                    .baseExtraDamage(1.0f)
                    .proc(sickleProc(7, 0.0f, id("diamond_sickle_particle"), null, sickleEffect(MobEffects.MOVEMENT_SLOWDOWN, 8, 0)))
                    .proc(sickleProc(5, 0.0f, id("diamond_sickle_particle"), null, sickleEffect(MobEffects.WEAKNESS, 8, 1)))
                    .build(),
            )
            .movementSpeedAddition(-0.01)
            .build(),
        repairItem = Supplier { Items.DIAMOND },
    )

    @JvmField
    val EVERLASTING_WINTER_SICKLE: DeferredItem<Item> = registerSickle(
        "everlasting_winter_sickle",
        ModToolMaterial.EVERLASTING_WINTER_SICKLE,
        config = SickleItem.SickleConfig.Builder("everlasting_winter_sickle")
            .passiveSkill(
                SickleItem.PassiveSkillConfig.Builder()
                    .baseExtraDamage(1.0f)
                    .proc(
                        sickleProc(
                            6,
                            0.0f,
                            id("everlasting_winter_sickle_particle"),
                            id("frozen_attack_particle"),
                            sickleEffect(MobEffects.MOVEMENT_SLOWDOWN, 2, 6),
                        ),
                    )
                    .proc(
                        sickleProc(
                            5,
                            0.0f,
                            id("everlasting_winter_sickle_particle"),
                            null,
                            sickleEffect(MobEffects.WEAKNESS, 5, 2),
                        ),
                    )
                    .build(),
            )
            .activeSkill(
                SickleItem.ActiveSkillConfig.Builder()
                    .manaCost(1.0f)
                    .minRadius(2.0)
                    .maxRadius(4.0)
                    .targetEffect(sickleEffect(MobEffects.MOVEMENT_SLOWDOWN, 3, 1))
                    .casterParticleId(id("everlasting_winter_seep_particle"))
                    .targetParticleId(id("everlasting_winter_seep_particle"))
                    .particleDurationTicks(6)
                    .build(),
            )
            .movementSpeedAddition(-0.01)
            .build(),
        cooldown = 1.0f,
        repairItem = Supplier { Material.ICE_INGOT.get() },
    )

    @JvmField
    val GHOST_SICKLE: DeferredItem<Item> = registerSickle(
        "ghost_sickle",
        ModToolMaterial.GHOST_SICKLE,
        config = SickleItem.SickleConfig.Builder("ghost_sickle")
            .passiveSkill(
                SickleItem.PassiveSkillConfig.Builder()
                    .baseExtraDamage(1.0f)
                    .proc(
                        sickleProc(
                            9,
                            0.0f,
                            id("ghost_sickle_particle"),
                            null,
                            sickleEffect(MobEffects.MOVEMENT_SLOWDOWN, 5, 1),
                        ),
                    )
                    .proc(
                        sickleProc(
                            6,
                            0.0f,
                            id("ghost_sickle_particle"),
                            id("ghost_spurt_particle"),
                            sickleEffect(MobEffects.INVISIBILITY, 3, 0),
                            sickleEffect(MobEffects.WEAKNESS, 3, 255),
                        ),
                    )
                    .build(),
            )
            .movementSpeedAddition(-0.01)
            .build(),
        repairItem = Supplier { Material.GHOST_INGOT.get() },
    )

    @JvmField
    val GOLD_SICKLE: DeferredItem<Item> = registerSickle(
        "gold_sickle",
        ToolMaterial.GOLD,
        config = SickleItem.SickleConfig.Builder("gold_sickle")
            .passiveSkill(
                SickleItem.PassiveSkillConfig.Builder()
                    .baseExtraDamage(1.0f)
                    .proc(sickleProc(5, 0.0f, id("gold_sickle_particle"), null, sickleEffect(MobEffects.MOVEMENT_SLOWDOWN, 3, 2)))
                    .proc(sickleProc(4, 0.0f, id("gold_sickle_particle"), null, sickleEffect(MobEffects.WEAKNESS, 3, 2)))
                    .build(),
            )
            .movementSpeedAddition(-0.01)
            .build(),
        attackSpeed = -3.0f,
        repairItem = Supplier { Items.GOLD_INGOT },
    )

    @JvmField
    val IRON_SICKLE: DeferredItem<Item> = registerSickle(
        "iron_sickle",
        ToolMaterial.IRON,
        config = SickleItem.SickleConfig.Builder("iron_sickle")
            .passiveSkill(
                SickleItem.PassiveSkillConfig.Builder()
                    .baseExtraDamage(1.0f)
                    .proc(sickleProc(8, 0.0f, id("iron_sickle_particle"), null, sickleEffect(MobEffects.MOVEMENT_SLOWDOWN, 6, 0)))
                    .proc(sickleProc(7, 0.0f, id("iron_sickle_particle"), null, sickleEffect(MobEffects.WEAKNESS, 6, 0)))
                    .build(),
            )
            .movementSpeedAddition(-0.01)
            .build(),
        repairItem = Supplier { Items.IRON_INGOT },
    )

    @JvmField
    val NETHERITE_SICKLE: DeferredItem<Item> = registerSickle(
        "netherite_sickle",
        ToolMaterial.NETHERITE,
        config = SickleItem.SickleConfig.Builder("netherite_sickle")
            .passiveSkill(
                SickleItem.PassiveSkillConfig.Builder()
                    .baseExtraDamage(1.0f)
                    .proc(sickleProc(7, 0.0f, id("netherite_sickle_particle"), null, sickleEffect(MobEffects.MOVEMENT_SLOWDOWN, 9, 0)))
                    .proc(sickleProc(5, 0.0f, id("netherite_sickle_particle"), null, sickleEffect(MobEffects.WEAKNESS, 9, 1)))
                    .build(),
            )
            .movementSpeedAddition(-0.015)
            .build(),
        repairItem = Supplier { Items.NETHERITE_INGOT },
    )

    @JvmField
    val STEEL_SICKLE: DeferredItem<Item> = registerSickle(
        "steel_sickle",
        ModToolMaterial.STEEL_SICKLE,
        config = SickleItem.SickleConfig.Builder("steel_sickle")
            .passiveSkill(
                SickleItem.PassiveSkillConfig.Builder()
                    .baseExtraDamage(1.0f)
                    .proc(sickleProc(8, 0.0f, id("steel_sickle_particle"), null, sickleEffect(MobEffects.MOVEMENT_SLOWDOWN, 6, 0)))
                    .proc(sickleProc(7, 0.0f, id("steel_sickle_particle"), null, sickleEffect(MobEffects.WEAKNESS, 7, 1)))
                    .build(),
            )
            .movementSpeedAddition(-0.015)
            .build(),
        repairItem = Supplier { Material.STEEL_INGOT.get() },
    )

    @JvmField
    val WOODEN_DAGGER: DeferredItem<Item> = registerDagger(
        "wooden_dagger",
        ToolMaterial.WOOD,
        config = DaggerItem.DaggerConfig.Builder("wooden_dagger", 12.0f)
            .movementSpeedAddition(0.01)
            .build(),
        attackDamage = 2.0f,
        cooldownSeconds = 3.0f,
        repairTag = ItemTags.PLANKS,
        burnTime = 10,
    )

    @JvmField
    val STONE_DAGGER: DeferredItem<Item> = registerDagger(
        "stone_dagger",
        ToolMaterial.STONE,
        config = DaggerItem.DaggerConfig.Builder("stone_dagger", 13.0f)
            .movementSpeedAddition(0.01)
            .build(),
        attackDamage = 2.0f,
        cooldownSeconds = 3.0f,
        repairTag = ItemTags.STONE_CRAFTING_MATERIALS,
    )

    @JvmField
    val COPPER_DAGGER: DeferredItem<Item> = registerDagger(
        "copper_dagger",
        ToolMaterial.COPPER,
        config = DaggerItem.DaggerConfig.Builder("copper_dagger", 15.0f)
            .movementSpeedAddition(0.01)
            .build(),
        attackDamage = 2.0f,
        cooldownSeconds = 4.0f,
        repairItem = Supplier { Items.COPPER_INGOT },
    )

    @JvmField
    val IRON_DAGGER: DeferredItem<Item> = registerDagger(
        "iron_dagger",
        ToolMaterial.IRON,
        config = DaggerItem.DaggerConfig.Builder("iron_dagger", 16.0f)
            .movementSpeedAddition(0.01)
            .build(),
        attackDamage = 2.0f,
        cooldownSeconds = 3.0f,
        repairItem = Supplier { Items.IRON_INGOT },
    )

    @JvmField
    val GOLDEN_DAGGER: DeferredItem<Item> = registerDagger(
        "golden_dagger",
        ToolMaterial.GOLD,
        config = DaggerItem.DaggerConfig.Builder("golden_dagger", 11.0f)
            .movementSpeedAddition(0.017)
            .build(),
        attackDamage = 3.0f,
        cooldownSeconds = 3.0f,
        repairItem = Supplier { Items.GOLD_INGOT },
    )

    @JvmField
    val DIAMOND_DAGGER: DeferredItem<Item> = registerDagger(
        "diamond_dagger",
        ToolMaterial.DIAMOND,
        config = DaggerItem.DaggerConfig.Builder("diamond_dagger", 18.0f)
            .movementSpeedAddition(0.01)
            .build(),
        attackDamage = 2.0f,
        cooldownSeconds = 3.0f,
        repairItem = Supplier { Items.DIAMOND },
    )

    @JvmField
    val NETHERITE_DAGGER: DeferredItem<Item> = registerDagger(
        "netherite_dagger",
        ToolMaterial.NETHERITE,
        config = DaggerItem.DaggerConfig.Builder("netherite_dagger", 22.0f)
            .movementSpeedAddition(0.01)
            .build(),
        attackDamage = 2.0f,
        cooldownSeconds = 3.0f,
        repairItem = Supplier { Items.NETHERITE_INGOT },
    )

    @JvmField
    val EMERALD_DAGGER: DeferredItem<Item> = registerDagger(
        "emerald_dagger",
        ModToolMaterial.EMERALD_SWORD,
        config = DaggerItem.DaggerConfig.Builder("emerald_dagger", 16.0f)
            .movementSpeedAddition(0.015)
            .build(),
        attackDamage = 1.0f,
        cooldownSeconds = 2.0f,
        repairItem = Supplier { Items.EMERALD },
    )

    @JvmField
    val LAPIS_DAGGER: DeferredItem<Item> = registerDagger(
        "lapis_dagger",
        ModToolMaterial.LAPIS_SWORD,
        config = DaggerItem.DaggerConfig.Builder("lapis_dagger", 13.0f)
            .movementSpeedAddition(0.019)
            .build(),
        attackDamage = 0.0f,
        cooldownSeconds = 3.0f,
        repairItem = Supplier { Items.LAPIS_LAZULI },
    )

    @JvmField
    val AMETHYST_DAGGER: DeferredItem<Item> = registerDagger(
        "amethyst_dagger",
        ModToolMaterial.AMETHYST_SWORD,
        config = DaggerItem.DaggerConfig.Builder("amethyst_dagger", 12.0f)
            .movementSpeedAddition(0.013)
            .build(),
        attackDamage = 0.0f,
        cooldownSeconds = 3.0f,
        repairItem = Supplier { Items.AMETHYST_SHARD },
    )

    @JvmField
    val STEEL_DAGGER: DeferredItem<Item> = registerDagger(
        "steel_dagger",
        ModToolMaterial.STEEL_SWORD,
        config = DaggerItem.DaggerConfig.Builder("steel_dagger", 18.0f)
            .movementSpeedAddition(0.01)
            .build(),
        attackDamage = 0.0f,
        cooldownSeconds = 3.0f,
        repairItem = Supplier { Material.STEEL_INGOT.get() },
    )

    @JvmField
    val DEAD_WOOD_DAGGER: DeferredItem<Item> = registerDagger(
        "dead_wood_dagger",
        ModToolMaterial.DEAD_WOOD_DAGGER,
        config = DaggerItem.DaggerConfig.Builder("dead_wood_dagger", 14.0f)
            .movementSpeedAddition(0.01)
            .targetEffect(sickleEffect(MobEffects.POISON, 14, 1))
            .targetEffect(sickleEffect(MobEffects.WITHER, 5, 0))
            .build(),
        attackDamage = 5.0f,
        cooldownSeconds = 3.0f,
    )

    @JvmField
    val LEAVES_DAGGER: DeferredItem<Item> = registerDagger(
        "leaves_dagger",
        ModToolMaterial.LEAVES_DAGGER,
        config = DaggerItem.DaggerConfig.Builder("leaves_dagger", 7.0f)
            .movementSpeedAddition(0.01)
            .build(),
        attackDamage = 5.0f,
        cooldownSeconds = 0.5f,
        repairTag = ItemTags.LEAVES,
    )

    @JvmField
    val GHOST_DAGGER: DeferredItem<Item> = registerDagger(
        "ghost_dagger",
        ModToolMaterial.GHOST_DAGGER,
        config = DaggerItem.DaggerConfig.Builder("ghost_dagger", 22.0f)
            .movementSpeedAddition(0.01)
            .targetEffect(sickleEffect(MobEffects.INVISIBILITY, 3, 0))
            .targetParticleId(id("ghost_sickle_particle"))
            .build(),
        attackDamage = 10.0f,
        cooldownSeconds = 3.0f,
        repairItem = Supplier { Material.GHOST_INGOT.get() },
    )

    @JvmField
    val WIND_DAGGER: DeferredItem<Item> = registerDagger(
        "wind_dagger",
        ModToolMaterial.WIND_DAGGER,
        config = DaggerItem.DaggerConfig.Builder("wind_dagger", 15.0f)
            .movementSpeedAddition(0.015)
            .build(),
        attackDamage = 4.0f,
        cooldownSeconds = 1.0f,
        repairItem = Supplier { Material.STREAM_STONE.get() },
    )

    @JvmField
    val EVERLASTING_WINTER_DAGGER: DeferredItem<Item> = registerDagger(
        "everlasting_winter_dagger",
        ModToolMaterial.EVERLASTING_WINTER_DAGGER,
        config = DaggerItem.DaggerConfig.Builder("everlasting_winter_dagger", 21.0f)
            .movementSpeedAddition(0.01)
            .aura(4.0, sickleEffect(MobEffects.MOVEMENT_SLOWDOWN, 3, 1))
            .casterParticleId(id("everlasting_winter_seep_particle"))
            .targetEffect(sickleEffect(MobEffects.MOVEMENT_SLOWDOWN, 3, 6))
            .targetParticleId(id("everlasting_winter_seep_particle"))
            .build(),
        attackDamage = 6.0f,
        cooldownSeconds = 4.0f,
        repairItem = Supplier { Material.ICE_INGOT.get() },
    )

    @JvmField
    val VOID_WHISPERING_DAGGER: DeferredItem<Item> = registerDagger(
        "void_whispering_dagger",
        ModToolMaterial.VOID_WHISPERING_DAGGER,
        config = DaggerItem.DaggerConfig.Builder("void_whispering_dagger", 15.0f)
            .movementSpeedAddition(0.01)
            .build(),
        attackDamage = 4.0f,
        cooldownSeconds = 2.0f,
        itemFactory = { properties, daggerConfig -> VoidWhisperingDaggerItem(properties, daggerConfig) },
        repairItem = Supplier { Material.WITHER_SUBSTANCE.get() },
    ).also(ModDarts.VOID_WHISPERING_DAGGER::bindItemSupplier)

    @JvmField
    val COPPER_BATTLEAXE: DeferredItem<Item> = registerBattleaxe(
        "copper_battleaxe",
        ToolMaterial.COPPER,
        config = BattleaxeItem.BattleaxeConfig.Builder(6.0f, 3.0f, id("copper_battleaxe_ring_particle"))
            .comboThreshold(4)
            .build(),
        attackDamage = 4.0f,
        cooldownSeconds = 8.0f,
        repairItem = Supplier { Items.COPPER_INGOT },
    )

    @JvmField
    val STEEL_BATTLEAXE: DeferredItem<Item> = registerBattleaxe(
        "steel_battleaxe",
        ModToolMaterial.STEEL_SWORD,
        config = BattleaxeItem.BattleaxeConfig.Builder(8.0f, 5.0f, id("steel_battleaxe_ring_particle"))
            .comboThreshold(3)
            .build(),
        attackDamage = 2.0f,
        cooldownSeconds = 7.0f,
        repairItem = Supplier { Material.STEEL_INGOT.get() },
    )

    @JvmField
    val STORM_BATTLEAXE: DeferredItem<Item> = registerBattleaxe(
        "storm_battleaxe",
        ModToolMaterial.STORM_BATTLEAXE,
        config = BattleaxeItem.BattleaxeConfig.Builder(10.0f, 4.0f, id("bubble_ring_particle"))
            .aoe(BattleaxeItem.GRID_OFFSETS, 2.0)
            .particleBursts(skill = 6, combo = 2)
            .comboThreshold(2)
            .build(),
        attackDamage = 4.0f,
        cooldownSeconds = 6.0f,
        repairItem = Supplier { Material.STREAM_STONE.get() },
    )

    @JvmField
    val RAPIER: DeferredItem<Item> = registerRapier(
        "rapier",
        ToolMaterial.IRON,
        config = RapierItem.RapierConfig.Builder(3.0f, 3.0f)
            .pulse(skill = 3.0f, combo = 6.0f, magic = false)
            .comboThreshold(4)
            .build(),
        attackDamage = 3.0f,
        cooldownSeconds = 3.3f,
        repairItem = Supplier { Items.IRON_INGOT },
    )

    @JvmField
    val DEAD_WOOD_RAPIER: DeferredItem<Item> = registerRapier(
        "dead_wood_rapier",
        ModToolMaterial.DEAD_WOOD_RAPIER,
        config = RapierItem.RapierConfig.Builder(3.2f, 3.0f)
            .pulse(skill = 4.0f, combo = 7.0f, magic = true)
            .trailParticle(id("dead_wood_wake_particle"), 17)
            .auraEffect(sickleEffect(MobEffects.WITHER, 2, 0))
            .auraEffect(sickleEffect(MobEffects.POISON, 3, 0))
            .comboAuraEffect(sickleEffect(MobEffects.WITHER, 4, 0))
            .comboAuraEffect(sickleEffect(MobEffects.POISON, 6, 0))
            .comboThreshold(5)
            .build(),
        attackDamage = 3.0f,
        cooldownSeconds = 4.0f,
    )

    @JvmField
    val THUNDER_RAPIER: DeferredItem<Item> = registerRapier(
        "thunder_rapier",
        ModToolMaterial.THUNDER_RAPIER,
        config = RapierItem.RapierConfig.Builder(3.4f, 3.0f)
            .pulse(skill = 7.0f, combo = 15.0f, magic = false)
            .trailParticle(id("thunder_wake_particle"), 20)
            .comboThreshold(4)
            .build(),
        attackDamage = 4.0f,
        cooldownSeconds = 4.4f,
        repairItem = Supplier { Material.LIGHTNING_STONE.get() },
    )

    @JvmStatic
    fun load() {
    }

    private fun registerSimpleSword(
        name: String,
        enUs: String,
        zhCn: String,
        material: ToolMaterial,
        attackDamage: Float = 2.0f,
        attackSpeed: Float = -2.4f,
        repairItem: Supplier<Item>? = null,
        tags: List<TagKey<Item>> = swordWeaponTags,
    ): DeferredItem<Item> =
        ModItems.registerItem(
            ItemConfig.Builder(name, mapOf("en_us" to enUs, "zh_cn" to zhCn))
                .props {
                    var properties = Item.Properties().sword(material, attackDamage, attackSpeed).stacksTo(1)
                    if (repairItem != null) {
                        properties = properties.repairable(repairItem.get())
                    }
                    properties
                }
                .tags(tags)
                .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
                .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
                .build(),
        )

    private fun registerSickle(
        name: String,
        material: ToolMaterial,
        config: SickleItem.SickleConfig,
        attackDamage: Float = 2.0f,
        attackSpeed: Float = -3.2f,
        cooldown: Float? = null,
        itemFactory: ((Item.Properties, SickleItem.SickleConfig) -> Item)? = null,
        repairItem: Supplier<Item>? = null,
    ): DeferredItem<Item> =
        ModItems.registerItem(
            ItemConfig.Builder(name)
                .func { properties -> itemFactory?.invoke(properties, config) ?: SickleItem(properties, config) }
                .props {
                    var properties = Item.Properties().sword(material, attackDamage, attackSpeed).stacksTo(1)
                    if (cooldown != null) {
                        properties = properties.useCooldown(cooldown)
                    }
                    if (repairItem != null) {
                        properties = properties.repairable(repairItem.get())
                    }
                    properties
                }
                .tags(sickleWeaponTags)
                .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
                .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
                .build(),
        )

    private const val DAGGER_ATTACK_SPEED: Float = -2.2f
    private const val BATTLEAXE_ATTACK_SPEED: Float = -3.4f
    private const val RAPIER_ATTACK_SPEED: Float = -1.8f

    private fun registerDagger(
        name: String,
        material: ToolMaterial,
        config: DaggerItem.DaggerConfig,
        attackDamage: Float,
        cooldownSeconds: Float,
        itemFactory: ((Item.Properties, DaggerItem.DaggerConfig) -> Item)? = null,
        repairItem: Supplier<Item>? = null,
        repairTag: TagKey<Item>? = null,
        burnTime: Int? = null,
    ): DeferredItem<Item> =
        ModItems.registerItem(
            ItemConfig.Builder(name)
                .func { properties -> itemFactory?.invoke(properties, config) ?: DaggerItem(properties, config) }
                .props {
                    var properties = Item.Properties()
                        .sword(material, attackDamage, DAGGER_ATTACK_SPEED)
                        .stacksTo(1)
                        .useCooldown(cooldownSeconds)
                    when {
                        repairItem != null -> properties = properties.repairable(repairItem.get())
                        repairTag != null -> properties = properties.repairable(repairTag)
                    }
                    properties
                }
                .tags(daggerWeaponTags)
                .customProp(
                    CustomItemProperties.Builder().apply {
                        if (burnTime != null) {
                            burnTime(burnTime)
                        }
                    }.build(),
                )
                .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
                .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
                .build(),
        )

    private fun registerBattleaxe(
        name: String,
        material: ToolMaterial,
        config: BattleaxeItem.BattleaxeConfig,
        attackDamage: Float,
        attackSpeed: Float = BATTLEAXE_ATTACK_SPEED,
        cooldownSeconds: Float,
        repairItem: Supplier<Item>,
    ): DeferredItem<Item> =
        ModItems.registerItem(
            ItemConfig.Builder(name)
                .func { properties -> BattleaxeItem(properties, config) }
                .props {
                    Item.Properties()
                        .axe(material, attackDamage, attackSpeed)
                        .stacksTo(1)
                        .useCooldown(cooldownSeconds)
                        .repairable(repairItem.get())
                }
                .tags(battleaxeWeaponTags + ItemTags.AXES)
                .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
                .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
                .build(),
        )

    private fun registerRapier(
        name: String,
        material: ToolMaterial,
        config: RapierItem.RapierConfig,
        attackDamage: Float,
        attackSpeed: Float = RAPIER_ATTACK_SPEED,
        cooldownSeconds: Float,
        repairItem: Supplier<Item>? = null,
    ): DeferredItem<Item> =
        ModItems.registerItem(
            ItemConfig.Builder(name)
                .func { properties -> RapierItem(properties, config) }
                .props {
                    var properties = Item.Properties()
                        .sword(material, attackDamage, attackSpeed)
                        .stacksTo(1)
                        .useCooldown(cooldownSeconds)
                    if (repairItem != null) {
                        properties = properties.repairable(repairItem.get())
                    }
                    properties
                }
                .tags(rapierWeaponTags)
                .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
                .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
                .build(),
        )

    private fun sickleProc(
        chanceDenominator: Int,
        extraDamage: Float = 0.0f,
        holderParticleId: ResourceLocation? = null,
        targetParticleId: ResourceLocation? = null,
        vararg effects: SickleItem.EffectConfig,
    ): SickleItem.PassiveProcConfig {
        val builder = SickleItem.PassiveProcConfig.Builder(chanceDenominator)
        if (extraDamage > 0.0f) {
            builder.extraDamage(extraDamage)
        }
        builder.holderParticleId(holderParticleId)
        builder.targetParticleId(targetParticleId)
        effects.forEach(builder::effect)
        return builder.build()
    }

    private fun sickleEffect(effect: Holder<MobEffect>, durationSeconds: Int, amplifier: Int): SickleItem.EffectConfig =
        SickleItem.EffectConfig.Builder(effect)
            .durationSeconds(durationSeconds)
            .amplifier(amplifier)
            .build()

    private fun id(path: String): ResourceLocation = ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, path)

    private fun registerStaff(
        name: String,
        func: Function<Item.Properties, out Item>,
        durability: Int,
        cooldown: Float? = null,
        enchantability: Int? = null,
        repairItem: Supplier<Item>? = null,
        repairTag: TagKey<Item>? = null,
        burnTime: Int? = null,
    ): DeferredItem<Item> =
        registerMagicWeapon(
            name = name,
            func = func,
            durability = durability,
            cooldown = cooldown,
            enchantability = enchantability,
            repairItem = repairItem,
            repairTag = repairTag,
            burnTime = burnTime,
            tags = staffWeaponTags,
            modelTemplate = ModelTemplates.FLAT_HANDHELD_ITEM,
        )

    private fun registerMagicBook(
        name: String,
        func: Function<Item.Properties, out Item>,
        durability: Int,
        cooldown: Float? = null,
        enchantability: Int? = null,
        repairItem: Supplier<Item>? = null,
        repairTag: TagKey<Item>? = null,
        burnTime: Int? = null,
        tags: List<TagKey<Item>> = magicBookWeaponTags,
    ): DeferredItem<Item> =
        registerMagicWeapon(
            name = name,
            func = func,
            durability = durability,
            cooldown = cooldown,
            enchantability = enchantability,
            repairItem = repairItem,
            repairTag = repairTag,
            burnTime = burnTime,
            tags = tags,
            modelTemplate = ModelTemplates.FLAT_ITEM,
        )

    private fun registerMagicWeapon(
        name: String,
        func: Function<Item.Properties, out Item>,
        durability: Int,
        cooldown: Float?,
        enchantability: Int?,
        repairItem: Supplier<Item>?,
        repairTag: TagKey<Item>?,
        burnTime: Int?,
        tags: List<TagKey<Item>>,
        modelTemplate: ModelTemplate,
    ): DeferredItem<Item> =
        ModItems.registerItem(
            ItemConfig.Builder(name)
                .func(func)
                .props {
                    var properties = Item.Properties().stacksTo(1).durability(durability)
                    if (cooldown != null) {
                        properties = properties.useCooldown(cooldown)
                    }
                    if (enchantability != null) {
                        properties = properties.enchantable(enchantability)
                    }
                    when {
                        repairItem != null -> properties = properties.repairable(repairItem.get())
                        repairTag != null -> properties = properties.repairable(repairTag)
                    }
                    properties
                }
                .tags(tags)
                .customProp(
                    CustomItemProperties.Builder().apply {
                        if (burnTime != null) {
                            burnTime(burnTime)
                        }
                    }.build(),
                )
                .modelTemplate(modelTemplate)
                .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
                .build(),
        )

    private fun registerDart(definition: DartDefinition): DeferredItem<Item> =
        ModItems.registerItem(
            ItemConfig.Builder(definition.path)
                .func(Dart.factory(definition))
                .props { Item.Properties().useCooldown(definition.itemSettings.cooldownTicks / 20.0f) }
                .tags(dartWeaponTags)
                .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
                .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
                .build(),
        ).also(definition::bindItemSupplier)
}
