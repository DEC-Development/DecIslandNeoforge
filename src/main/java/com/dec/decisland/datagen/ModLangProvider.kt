package com.dec.decisland.datagen

import com.dec.decisland.DecIsland
import com.dec.decisland.block.ModBlocks
import com.dec.decisland.effect.ModEffects
import com.dec.decisland.entity.GeneratedMobs
import com.dec.decisland.item.ModCreativeModeTabs
import com.dec.decisland.item.ModItems
import com.dec.decisland.datagen.Lang.BedrockLangResources
import com.google.gson.JsonParser
import net.minecraft.data.PackOutput
import net.neoforged.neoforge.common.data.LanguageProvider

abstract class ModLangProvider protected constructor(
    output: PackOutput,
    protected val locale: String,
) : LanguageProvider(output, DecIsland.MOD_ID, locale) {
    override fun addTranslations() {
        val translations = linkedMapOf<String, String>()

        // Layer 2: Bedrock entries are imported first and act as the global fallback.
        translations.putAll(BedrockLangResources.javaTranslations(locale))
        ModLangProvider::class.java.getResourceAsStream("/scroll_lang/$locale.json")?.reader(Charsets.UTF_8)?.use { reader ->
            JsonParser.parseReader(reader).asJsonObject.entrySet().forEach { (key, value) ->
                translations[key] = value.asString
            }
        }
        val screenText = if (locale == "zh_cn") mapOf(
            "screen.decisland.hunter.title" to "猎人之书",
            "screen.decisland.scroll.title" to "蓝魔法卷轴",
            "screen.decisland.hunter.check" to "检查地点",
            "screen.decisland.scroll.back" to "返回任务列表",
            "screen.decisland.scroll.complete" to "完成任务",
            "screen.decisland.close" to "完成",
            "screen.decisland.hunter.location" to "任务地点",
            "screen.decisland.hunter.hint" to "到达目标坐标附近 3 格内后检查地点。",
            "screen.decisland.scroll.choose" to "选择一个任务并查看详情",
            "screen.decisland.close_hint" to "按 E 关闭",
        ) else mapOf(
            "screen.decisland.hunter.title" to "Hunter's Book",
            "screen.decisland.scroll.title" to "Blue Magic Scroll",
            "screen.decisland.hunter.check" to "Check Location",
            "screen.decisland.scroll.back" to "Back to Tasks",
            "screen.decisland.scroll.complete" to "Complete Task",
            "screen.decisland.close" to "Done",
            "screen.decisland.hunter.location" to "Task Location",
            "screen.decisland.hunter.hint" to "Reach within 3 blocks of the target, then check the location.",
            "screen.decisland.scroll.choose" to "Select a task to view its details",
            "screen.decisland.close_hint" to "Press E to close",
        )
        translations.putAll(screenText)
        translations["block.decisland.summoner.missing_entity"] = if (locale == "zh_cn")
            "尚未移植实体：%s" else "Entity not yet ported: %s"

        // Bedrock is the source of truth for migrated content. Java-side text is only
        // a fallback for entries that are not present in the Bedrock language files.
        ModItems.getItemConfigs().forEach { config ->
            val translation = BedrockLangResources.itemName(locale, config.name) ?: config.langMap[locale]
            if (translation != null) {
                translations["item.${DecIsland.MOD_ID}.${config.name}"] = translation
            }
        }

        ModBlocks.getBlockConfigs().forEach { config ->
            val translation = BedrockLangResources.blockName(locale, config.name) ?: config.langMap[locale]
            if (translation != null) {
                translations["block.${DecIsland.MOD_ID}.${config.name}"] = translation
            }
        }

        ModCreativeModeTabs.getTabConfigs().forEach { config ->
            val translation = config.langMap[locale] ?: return@forEach
            translations["itemGroup.${config.name}"] = translation
        }

        // 生成生物刷怪蛋：基岩版 spawn_egg 条目优先，缺失时用实体名生成（生成 哥布林法师 / Spawn Goblin Wizard）
        GeneratedMobs.SPAWN_EGGS.entries.forEach { entry ->
            val entityName = entry.id.path.removeSuffix("_spawn_egg")
            val eggName = BedrockLangResources.spawnEggName(locale, entityName)
                ?: translations["entity.${DecIsland.MOD_ID}.$entityName"]?.let { base ->
                    if (locale == "zh_cn") "生成$base" else "Spawn $base"
                }
            if (eggName != null) {
                translations["item.${DecIsland.MOD_ID}.${entry.id.path}"] = eggName
            }
        }

        when (locale) {
            "en_us" -> translations[ModEffects.DIZZINESS.get().descriptionId] = "Dizziness"
            "zh_cn" -> translations[ModEffects.DIZZINESS.get().descriptionId] = "眩晕"
        }

        translations.forEach(::add)
    }
}
