package com.dec.decisland.network

import com.dec.decisland.DecIsland
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.network.protocol.common.custom.CustomPacketPayload
import net.minecraft.resources.ResourceLocation

class BookScreenPayload(
    val kind: String,
    val taskIds: String,
    val x: Int,
    val z: Int,
    val status: String,
) : CustomPacketPayload {
    override fun type(): CustomPacketPayload.Type<out CustomPacketPayload> = TYPE

    companion object {
        val TYPE = CustomPacketPayload.Type<BookScreenPayload>(
            ResourceLocation.fromNamespaceAndPath(DecIsland.MOD_ID, "book_screen"),
        )
        val STREAM_CODEC: StreamCodec<FriendlyByteBuf, BookScreenPayload> = StreamCodec.of(
            { buf, value ->
                buf.writeUtf(value.kind)
                buf.writeUtf(value.taskIds)
                buf.writeVarInt(value.x)
                buf.writeVarInt(value.z)
                buf.writeUtf(value.status)
            },
            { buf -> BookScreenPayload(buf.readUtf(), buf.readUtf(), buf.readVarInt(), buf.readVarInt(), buf.readUtf()) },
        )
    }
}
