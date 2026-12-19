package com.dec.decisland.item

import net.minecraft.world.entity.EquipmentSlot

class CustomItemProperties private constructor(builder: Builder) {
    data class CooldownBonus(
        val category: ItemConfig.WeaponCooldownCategory,
        val ticksPerFourTicks: Float,
        val slot: EquipmentSlot = EquipmentSlot.OFFHAND,
    )

    @JvmField
    val burnTime: Int = builder.burnTime

    @JvmField
    val compostableChance: Float = builder.compostableChance

    @JvmField
    val accessoryCooldownBonuses: List<CooldownBonus> = builder.accessoryCooldownBonuses
    val accessoryCooldownBonus: CooldownBonus? = accessoryCooldownBonuses.firstOrNull()

    class Builder {
        internal var burnTime: Int = 0
        internal var compostableChance: Float = 0.0f
        internal var accessoryCooldownBonuses: List<CooldownBonus> = emptyList()

        fun burnTime(burnTime: Int): Builder = apply {
            this.burnTime = burnTime
        }

        fun compostableChance(compostableChance: Float): Builder = apply {
            this.compostableChance = compostableChance
        }

        fun accessoryCooldownBonus(accessoryCooldownBonus: CooldownBonus?): Builder = apply {
            this.accessoryCooldownBonuses = accessoryCooldownBonus?.let(::listOf) ?: emptyList()
        }

        fun accessoryCooldownBonuses(accessoryCooldownBonuses: List<CooldownBonus>): Builder = apply {
            this.accessoryCooldownBonuses = accessoryCooldownBonuses
        }

        fun build(): CustomItemProperties = CustomItemProperties(this)
    }
}
