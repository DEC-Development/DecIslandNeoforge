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

// Shared helpers; Weapon retains public fields and registration order.
internal val thrownWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.THROWN_WEAPON)
internal val dartWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.THROWN_WEAPON, ModItemTags.DART)
internal val sundriesThrownWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.THROWN_WEAPON, ModItemTags.SUNDRIES)
internal val gunWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.RANGE_WEAPON, ModItemTags.GUN)
internal val catapultWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.RANGE_WEAPON, ModItemTags.CATAPULT)
internal val staffWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MAGIC_WEAPON, ModItemTags.STAFF)
internal val magicBookWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MAGIC_WEAPON, ModItemTags.MAGIC_BOOK)
internal val swordWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MELEE_WEAPON, ModItemTags.SWORD)
internal val sickleWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MELEE_WEAPON, ModItemTags.SICKLE)
internal val katanaWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MELEE_WEAPON, ModItemTags.KATANA)
internal val daggerWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MELEE_WEAPON, ModItemTags.DAGGER)
internal val battleaxeWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MELEE_WEAPON, ModItemTags.AXE)
internal val rapierWeaponTags: List<TagKey<Item>> = listOf(ModItemTags.MELEE_WEAPON, ModItemTags.RAPIER)

internal fun configuredStaff(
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

internal fun configuredSword(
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

internal fun configuredProjectileStaff(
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

internal fun configuredProjectileSword(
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

internal fun configuredProjectileRanged(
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

internal fun configuredSummon(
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

internal fun specialProjectile(
    entityType: java.util.function.Supplier<net.minecraft.world.entity.EntityType<BedrockSpecialProjectile>>,
    variant: String? = null,
): (net.minecraft.world.level.Level, net.minecraft.world.entity.LivingEntity, net.minecraft.world.item.ItemStack) -> net.minecraft.world.entity.projectile.Projectile =
    { level, owner, stack -> BedrockSpecialProjectile.create(level, owner, stack, entityType.get(), variant) }

internal fun bedrockShot(
    entityType: Supplier<net.minecraft.world.entity.EntityType<BedrockSpecialProjectile>>,
    power: Float,
    inaccuracy: Float,
): BedrockConfiguredProjectileItem.Shot =
    BedrockConfiguredProjectileItem.Shot(
        factory = { level, owner, stack -> BedrockSpecialProjectile.create(level, owner, stack, entityType.get()) },
        power = power,
        inaccuracy = inaccuracy,
    )

internal fun registerSimpleSword(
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

internal fun registerSickle(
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

internal fun registerDagger(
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

internal fun registerBattleaxe(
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

internal fun registerRapier(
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

internal fun sickleProc(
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

internal fun sickleEffect(effect: Holder<MobEffect>, durationSeconds: Int, amplifier: Int): SickleItem.EffectConfig =
    SickleItem.EffectConfig.Builder(effect)
        .durationSeconds(durationSeconds)
        .amplifier(amplifier)
        .build()

internal fun id(path: String): ResourceLocation = ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, path)

internal fun registerStaff(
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

internal fun registerMagicBook(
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

internal fun registerMagicWeapon(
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

internal fun registerDart(definition: DartDefinition): DeferredItem<Item> =
    ModItems.registerItem(
        ItemConfig.Builder(definition.path)
            .func(Dart.factory(definition))
            .props { Item.Properties().useCooldown(definition.itemSettings.cooldownTicks / 20.0f) }
            .tags(dartWeaponTags)
            .modelTemplate(ModelTemplates.FLAT_HANDHELD_ITEM)
            .creativeTab(ModCreativeModeTabs.DECISLAND_WEAPONS_TAB)
            .build(),
    ).also(definition::bindItemSupplier)
