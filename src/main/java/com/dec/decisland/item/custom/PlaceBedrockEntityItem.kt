package com.dec.decisland.item.custom

import com.dec.decisland.entity.GeneratedMobs
import net.minecraft.world.InteractionResult
import net.minecraft.world.item.Item
import net.minecraft.world.item.context.UseOnContext

class PlaceBedrockEntityItem(properties: Properties, private val kind: Kind) : Item(properties) {
    enum class Kind { CAR, SCARECROW }

    override fun useOn(context: UseOnContext): InteractionResult {
        val level = context.level
        val pos = context.clickedPos.relative(context.clickedFace)
        if (!level.getBlockState(pos).canBeReplaced()) return InteractionResult.FAIL
        if (level.isClientSide) return InteractionResult.SUCCESS
        val entity = when (kind) {
            Kind.CAR -> GeneratedMobs.SIMPLE_CAR.get().create(level)
            Kind.SCARECROW -> GeneratedMobs.SCARECROW.get().create(level)
        } ?: return InteractionResult.FAIL
        entity.moveTo(pos.x + 0.5, pos.y.toDouble(), pos.z + 0.5, context.player?.yRot ?: 0f, 0f)
        if (!level.addFreshEntity(entity)) return InteractionResult.FAIL
        context.itemInHand.consume(1, context.player)
        return InteractionResult.CONSUME
    }
}
