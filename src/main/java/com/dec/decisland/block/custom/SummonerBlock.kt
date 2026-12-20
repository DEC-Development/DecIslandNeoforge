package com.dec.decisland.block.custom

import com.dec.decisland.DecIsland
import com.dec.decisland.item.category.Material
import com.dec.decisland.item.category.SummonItem
import net.minecraft.core.BlockPos
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerLevel
import net.minecraft.sounds.SoundEvents
import net.minecraft.sounds.SoundSource
import net.minecraft.world.InteractionHand
import net.minecraft.world.ItemInteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.BlockHitResult

/** Generic Bedrock summoner: the held reagent selects the summoned entity. */
class SummonerBlock(properties: BlockBehaviour.Properties) : Block(properties) {
    override fun useItemOn(
        stack: ItemStack,
        state: BlockState,
        level: Level,
        pos: BlockPos,
        player: Player,
        hand: InteractionHand,
        hitResult: BlockHitResult,
    ): ItemInteractionResult {
        if (hand != InteractionHand.MAIN_HAND) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION
        val target = when {
            stack.`is`(SummonItem.MAGIC_CHEST_DEBRIS.get()) -> "chester"
            stack.`is`(Material.RADIATE_CRYSTAL.get()) -> "radiate_crystal"
            else -> return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION
        }
        if (level is ServerLevel) {
            val id = ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, target)
            val type = BuiltInRegistries.ENTITY_TYPE.getOptional(id).orElse(null)
            val entity = type?.create(level)
            if (entity == null) {
                player.displayClientMessage(net.minecraft.network.chat.Component.translatable("block.decisland.summoner.missing_entity", target), true)
                return ItemInteractionResult.FAIL
            }
            entity.moveTo(pos.x + 0.5, pos.y + 1.0, pos.z + 0.5, level.random.nextFloat() * 360.0f, 0.0f)
            if (!level.addFreshEntity(entity)) return ItemInteractionResult.FAIL
            level.playSound(null, pos, SoundEvents.CONDUIT_ACTIVATE, SoundSource.BLOCKS, 1.0f, 1.0f)
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide)
    }
}
