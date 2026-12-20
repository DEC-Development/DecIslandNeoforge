package com.dec.decisland.client.gui

import com.dec.decisland.network.BookScreenPayload
import com.google.gson.JsonParser
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component
import org.lwjgl.glfw.GLFW

/** Vanilla widget styling for the two Bedrock book interactions. */
class BookInteractionScreen(private val payload: BookScreenPayload) : Screen(
    Component.translatable(if (payload.kind == "hunter") "screen.decisland.hunter.title" else "screen.decisland.scroll.title"),
) {
    private val taskIds by lazy {
        BookInteractionScreen::class.java.getResourceAsStream("/assets/decisland/scroll_tasks.json")!!.reader(Charsets.UTF_8).use { reader ->
            JsonParser.parseReader(reader).asJsonArray.map { it.asJsonObject.get("id").asString }.toSet()
        }
    }
    private var selected: String? = null
    private var bodyOffset = 0
    private val panelWidth=280
    private val panelHeight=220
    private val left get() = (width-panelWidth)/2
    private val top get() = (height-panelHeight)/2

    override fun init() {
        super.init()
        clearWidgets()
        if (payload.kind == "hunter") {
            addRenderableWidget(Button.builder(Component.translatable("screen.decisland.hunter.check")) {
                minecraft?.player?.connection?.sendCommand("dechunter check")
            }.bounds(left+72,top+174,136,20).build())
        } else if (selected == null) {
            val ids=payload.taskIds.split(',').filter { it in taskIds }
            ids.forEachIndexed { index, id ->
                addRenderableWidget(Button.builder(Component.translatable("task.decisland.$id.title")) {
                    selected=id
                    bodyOffset=0
                    rebuildWidgets()
                }.bounds(left+24,top+46+index*32,panelWidth-48,20).build())
            }
        } else {
            addRenderableWidget(Button.builder(Component.translatable("screen.decisland.scroll.back")) {
                selected=null
                bodyOffset=0
                rebuildWidgets()
            }.bounds(left+22,top+174,110,20).build())
            addRenderableWidget(Button.builder(Component.literal("▲")) {
                bodyOffset=(bodyOffset-1).coerceAtLeast(0)
            }.bounds(left+panelWidth-25,top+61,18,18).build())
            addRenderableWidget(Button.builder(Component.literal("▼")) {
                bodyOffset++
            }.bounds(left+panelWidth-25,top+143,18,18).build())
            addRenderableWidget(Button.builder(Component.translatable("screen.decisland.scroll.complete")) {
                minecraft?.player?.connection?.sendCommand("decscroll $selected complete")
                onClose()
            }.bounds(left+148,top+174,110,20).build())
        }
        addRenderableWidget(Button.builder(Component.translatable("screen.decisland.close")) { onClose() }
            .bounds(left+panelWidth-70,top+6,58,18).build())
    }

    override fun renderBackground(graphics: GuiGraphics, mouseX: Int, mouseY: Int, partialTick: Float) {
        renderTransparentBackground(graphics)
        graphics.fill(left-2,top-2,left+panelWidth+2,top+panelHeight+2,0xff333333.toInt())
        graphics.fill(left,top,left+panelWidth,top+panelHeight,0xffc6c6c6.toInt())
        graphics.fill(left+5,top+30,left+panelWidth-5,top+panelHeight-9,0xffeeeeee.toInt())
    }

    override fun render(graphics: GuiGraphics, mouseX: Int, mouseY: Int, partialTick: Float) {
        renderBackground(graphics,mouseX,mouseY,partialTick)
        super.render(graphics,mouseX,mouseY,partialTick)
        graphics.drawString(font,title,left+12,top+11,0x404040,false)
        graphics.drawCenteredString(font,Component.translatable("screen.decisland.close_hint"),left+panelWidth/2,top+202,0x404040)
        if (payload.kind == "hunter") {
            graphics.drawCenteredString(font,Component.translatable("screen.decisland.hunter.location"),left+panelWidth/2,top+57,0x404040)
            graphics.drawCenteredString(font,"X: ${payload.x}    Z: ${payload.z}",left+panelWidth/2,top+78,0x202020)
            drawWrapped(graphics,payload.status,top+113)
            drawWrapped(graphics,Component.translatable("screen.decisland.hunter.hint").string,top+137)
        } else if (selected == null) {
            graphics.drawCenteredString(font,Component.translatable("screen.decisland.scroll.choose"),left+panelWidth/2,top+33,0x404040)
        } else {
            val id = selected ?: return
            graphics.drawCenteredString(font,Component.translatable("task.decisland.$id.title"),left+panelWidth/2,top+38,0x303030)
            drawWrapped(graphics,Component.translatable("task.decisland.$id.body").string,top+60,bodyOffset)
        }
    }

    override fun keyPressed(keyCode: Int, scanCode: Int, modifiers: Int): Boolean {
        if (keyCode == GLFW.GLFW_KEY_E) {
            onClose()
            return true
        }
        return super.keyPressed(keyCode, scanCode, modifiers)
    }

    private fun drawWrapped(graphics: GuiGraphics, value: String, startY: Int, offset: Int = 0) {
        var y=startY
        for (line in font.split(Component.literal(value),panelWidth-53).drop(offset)) {
            if (y >= top+167) break
            graphics.drawString(font,line,left+19,y,0x303030,false)
            y+=font.lineHeight+3
        }
    }

    override fun isPauseScreen() = false
}
