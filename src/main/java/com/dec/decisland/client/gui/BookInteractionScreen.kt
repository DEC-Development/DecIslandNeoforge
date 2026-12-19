package com.dec.decisland.client.gui

import com.dec.decisland.network.BookScreenPayload
import com.google.gson.JsonParser
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component

/** Vanilla widget styling for the two Bedrock book interactions. */
class BookInteractionScreen(private val payload: BookScreenPayload) : Screen(
    Component.literal(if (payload.kind == "hunter") "猎人之书" else "蓝魔法卷轴"),
) {
    private data class TaskText(val title: String, val body: String)
    private val tasks by lazy {
        BookInteractionScreen::class.java.getResourceAsStream("/assets/decisland/scroll_tasks.json")!!.reader(Charsets.UTF_8).use { reader ->
            JsonParser.parseReader(reader).asJsonArray.associate { entry ->
                val task=entry.asJsonObject
                task.get("id").asString to TaskText(task.get("title").asString, task.get("body").asString)
            }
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
            addRenderableWidget(Button.builder(Component.literal("检查地点")) {
                minecraft?.player?.connection?.sendCommand("dechunter check")
            }.bounds(left+72,top+174,136,20).build())
        } else if (selected == null) {
            val ids=payload.taskIds.split(',').filter { it in tasks }
            ids.forEachIndexed { index, id ->
                addRenderableWidget(Button.builder(Component.literal(tasks[id]!!.title)) {
                    selected=id
                    bodyOffset=0
                    rebuildWidgets()
                }.bounds(left+24,top+46+index*32,panelWidth-48,20).build())
            }
        } else {
            addRenderableWidget(Button.builder(Component.literal("返回任务列表")) {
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
            addRenderableWidget(Button.builder(Component.literal("完成任务")) {
                minecraft?.player?.connection?.sendCommand("decscroll $selected complete")
                onClose()
            }.bounds(left+148,top+174,110,20).build())
        }
        addRenderableWidget(Button.builder(Component.literal("完成")) { onClose() }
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
        if (payload.kind == "hunter") {
            graphics.drawCenteredString(font,"任务地点",left+panelWidth/2,top+57,0x404040)
            graphics.drawCenteredString(font,"X: ${payload.x}    Z: ${payload.z}",left+panelWidth/2,top+78,0x202020)
            drawWrapped(graphics,payload.status,top+113)
            drawWrapped(graphics,"到达目标坐标附近 3 格内后检查地点。",top+137)
        } else if (selected == null) {
            graphics.drawCenteredString(font,"选择一个任务并查看详情",left+panelWidth/2,top+33,0x404040)
        } else {
            val task=tasks[selected] ?: return
            graphics.drawCenteredString(font,task.title,left+panelWidth/2,top+38,0x303030)
            drawWrapped(graphics,task.body,top+60,bodyOffset)
        }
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
