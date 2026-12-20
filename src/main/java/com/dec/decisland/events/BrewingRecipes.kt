package com.dec.decisland.events

import com.dec.decisland.DecIsland
import com.dec.decisland.item.category.Food
import com.dec.decisland.item.category.Fish
import com.dec.decisland.item.category.Material
import net.minecraft.core.component.DataComponents
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.item.alchemy.PotionContents
import net.minecraft.world.item.alchemy.Potions
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.common.EventBusSubscriber
import net.neoforged.neoforge.common.brewing.IBrewingRecipe
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent

/** Bedrock's potion:4 is an awkward potion, used by all four custom brewing recipes. */
@EventBusSubscriber(modid = DecIsland.MOD_ID)
object BrewingRecipes {
    @SubscribeEvent
    @JvmStatic
    fun register(event: RegisterBrewingRecipesEvent) {
        fun add(reagent: Item, output: () -> ItemStack) {
            event.builder.addRecipe(object : IBrewingRecipe {
                override fun isInput(input: ItemStack): Boolean =
                    input.`is`(Items.POTION) && input.get(DataComponents.POTION_CONTENTS)?.`is`(Potions.AWKWARD) == true

                override fun isIngredient(ingredient: ItemStack): Boolean = ingredient.`is`(reagent)

                override fun getOutput(input: ItemStack, ingredient: ItemStack): ItemStack =
                    if (isInput(input) && isIngredient(ingredient)) output() else ItemStack.EMPTY
            })
        }
        add(Material.SHELL.get()) { ItemStack(Food.RESISTANCE_POTION.get()) }
        add(Material.SPIRAL_SHELL.get()) { ItemStack(Food.RESISTANCE_POTION.get()) }
        add(Material.STEEL_INGOT.get()) { ItemStack(Food.HASTE_POTION.get()) }
        add(Fish.SNAILFISH.get()) { PotionContents.createItemStack(Items.POTION, Potions.POISON) }
    }
}
