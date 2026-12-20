package com.dec.decisland.block.custom

import com.dec.decisland.DecIsland
import com.dec.decisland.item.category.Material
import net.minecraft.core.BlockPos
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerLevel
import net.minecraft.sounds.SoundEvents
import net.minecraft.sounds.SoundSource
import net.minecraft.world.InteractionHand
import net.minecraft.world.ItemInteractionResult
import net.minecraft.world.entity.item.ItemEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.AABB
import net.minecraft.world.phys.BlockHitResult

class InteractiveMachineBlock(properties: BlockBehaviour.Properties, private val kind: Kind) : Block(properties) {
    enum class Kind { ITEM_PICKER, MINING_MACHINE, NUKE }

    override fun useItemOn(
        stack: ItemStack, state: BlockState, level: Level, pos: BlockPos,
        player: Player, hand: InteractionHand, hitResult: BlockHitResult,
    ): ItemInteractionResult {
        if (hand != InteractionHand.MAIN_HAND) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION
        val reagent = if (kind == Kind.NUKE) Items.FLINT_AND_STEEL else Material.PULSE_STONE.get()
        if (!stack.`is`(reagent)) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION
        if (level is ServerLevel) {
            when (kind) {
                Kind.ITEM_PICKER -> {
                    level.getEntitiesOfClass(ItemEntity::class.java, AABB(pos).inflate(64.0))
                        .filter { it.distanceToSqr(pos.x + 0.5, pos.y + 0.5, pos.z + 0.5) <= 64.0 * 64.0 }
                        .forEach { it.teleportTo(pos.x + 0.5, pos.y + 1.0, pos.z + 0.5) }
                }
                Kind.MINING_MACHINE -> {
                    val targets = setOf(Blocks.GRAVEL, Blocks.STONE, Blocks.DIRT, Blocks.SAND, Blocks.SANDSTONE,
                        Blocks.RED_SANDSTONE, Blocks.END_STONE, Blocks.GRASS_BLOCK, Blocks.NETHERRACK)
                    for (dx in -1..1) for (dy in -1..0) for (dz in -1..1) {
                        val target = pos.offset(dx, dy, dz)
                        if (target != pos && level.getBlockState(target).block in targets) {
                            level.setBlock(target, Blocks.AIR.defaultBlockState(), UPDATE_ALL)
                        }
                    }
                    if (!player.isCreative) stack.shrink(1)
                }
                Kind.NUKE -> {
                    val type = BuiltInRegistries.ENTITY_TYPE.getOptional(ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "nuke"))
                        .orElse(null) ?: return ItemInteractionResult.FAIL
                    val nuke = type.create(level) ?: return ItemInteractionResult.FAIL
                    nuke.moveTo(pos.x + 0.5, pos.y.toDouble(), pos.z + 0.5)
                    if (!level.addFreshEntity(nuke)) return ItemInteractionResult.FAIL
                    level.setBlock(pos, Blocks.AIR.defaultBlockState(), UPDATE_ALL)
                    level.playSound(null, pos, SoundEvents.TNT_PRIMED, SoundSource.BLOCKS, 1.0f, 1.0f)
                    if (!player.isCreative) stack.shrink(1)
                }
            }
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide)
    }
}
