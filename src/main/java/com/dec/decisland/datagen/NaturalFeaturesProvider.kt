package com.dec.decisland.datagen

import com.dec.decisland.DecIsland
import com.dec.decisland.block.ModBlocks
import com.google.gson.Gson
import com.google.gson.JsonParser
import net.minecraft.data.CachedOutput
import net.minecraft.data.DataProvider
import net.minecraft.data.PackOutput
import java.util.concurrent.CompletableFuture
import kotlin.math.roundToInt

/** Generates vanilla worldgen JSON from the checked-in Bedrock rule snapshot. */
class NaturalFeaturesProvider(private val output: PackOutput) : DataProvider {
    private val gson = Gson()
    private val root = output.getOutputFolder(PackOutput.Target.DATA_PACK)
    private val blockIds by lazy { ModBlocks.getBlockConfigs().map { it.name }.toSet() }

    override fun getName(): String = "DecIsland Natural Features"

    override fun run(cache: CachedOutput): CompletableFuture<*> {
        val stream = javaClass.classLoader.getResourceAsStream("assets/decisland/natural_feature_rules.json")
            ?: error("Missing natural feature rule snapshot")
        val source = stream.bufferedReader(Charsets.UTF_8).use { JsonParser.parseReader(it).asJsonObject }
        val jobs = mutableListOf<CompletableFuture<*>>()
        jobs += save(cache, "tags/worldgen/biome/surface_land.json", mapOf("values" to SURFACE_LAND_BIOMES.map { "minecraft:$it" }))
        for (ore in source.getAsJsonArray("ore")) {
            val rule = ore.asJsonObject
            val name = rule.get("id").asString
            val targets = rule.getAsJsonArray("targets").flatMap { target ->
                val t = target.asJsonObject
                val state = mapOf("Name" to javaBlock(t.get("block").asString))
                t.getAsJsonArray("replace").map { replacement ->
                    mapOf("target" to mapOf("predicate_type" to "minecraft:block_match", "block" to normalizeVanilla(replacement.asString)), "state" to state)
                }
            }
            jobs += save(cache, "worldgen/configured_feature/$name.json", mapOf(
                "type" to "minecraft:ore",
                "config" to mapOf("size" to rule.get("size").asInt, "discard_chance_on_air_exposure" to 0.0, "targets" to targets),
            ))
            val height = rule.getAsJsonArray("height")
            jobs += save(cache, "worldgen/placed_feature/$name.json", mapOf(
                "feature" to "${DecIsland.MOD_ID}:$name",
                "placement" to listOf(
                    countModifier(rule.get("iterations").asDouble),
                    mapOf("type" to "minecraft:in_square"),
                    heightRange(height[0].asInt, height[1].asInt),
                    mapOf("type" to "minecraft:biome"),
                ),
            ))
            jobs += biomeModifier(cache, name, biome(rule.getAsJsonArray("biome_tags")[0].asString), "underground_ores")
        }
        val surfaceRules = source.getAsJsonArray("plant").map { it.asJsonObject to false } +
            source.getAsJsonArray("decoration").map { it.asJsonObject to true }
        for ((rule, isDecoration) in surfaceRules) {
            val name = rule.get("id").asString
            val state = mapOf("Name" to javaBlock(rule.get("block").asString))
            jobs += save(cache, "worldgen/configured_feature/$name.json", mapOf(
                "type" to "minecraft:simple_block",
                "config" to mapOf("to_place" to mapOf("type" to "minecraft:simple_state_provider", "state" to state)),
            ))
            val iterations = rule.get("iterations").asDouble
            val scatterChance = rule.get("scatter_chance").asDouble / 100.0
            val innerIterations = rule.get("inner_iterations")?.asDouble
            val innerChance = rule.get("inner_scatter_chance")?.asDouble?.div(100.0)
            // Bedrock's nested scatter feature places the same block at dispersed points.
            val count = if (isDecoration && name.endsWith("crate_feature"))
                mapOf("type" to "minecraft:count", "count" to 1)
            else if (isDecoration)
                // These four Bedrock rules retry the same x/z=0 location and can only replace air.
                // Preserve the chance of at least one successful trial, but place at most one block.
                countModifier(1.0, 1.0 - Math.pow(1.0 - scatterChance, iterations))
            else if (innerIterations != null && innerChance != null)
                countModifier((iterations * innerIterations), scatterChance * innerChance)
            else countModifier(iterations, scatterChance)
            val height = rule.getAsJsonArray("height")
            val isUnderground = height.size() == 2 && height[0].isJsonPrimitive && height[0].asJsonPrimitive.isNumber
            val placement = mutableListOf<Any>(count)
            if (isDecoration && name.endsWith("crate_feature")) {
                placement += mapOf("type" to "${DecIsland.MOD_ID}:grid_cell", "salt" to if (name == "crate_feature") 0x43524154 else 0x46524F5A)
                placement += mapOf("type" to "minecraft:in_square")
            } else if (isUnderground || innerIterations != null) placement += mapOf("type" to "minecraft:in_square")
            placement += if (isUnderground) heightRange(height[0].asInt, height[1].asInt)
                         else mapOf("type" to "minecraft:heightmap", "heightmap" to "MOTION_BLOCKING_NO_LEAVES")
            val replaces = rule.getAsJsonArray("replace").map { normalizeVanilla(it.asString) }
            placement += mapOf("type" to "minecraft:block_predicate_filter", "predicate" to mapOf(
                "type" to "minecraft:matching_blocks", "blocks" to replaces,
            ))
            val attach = rule.getAsJsonArray("attach").map { normalizeVanilla(it.asString) }
            if (attach.isNotEmpty()) placement += mapOf("type" to "minecraft:block_predicate_filter", "predicate" to mapOf(
                "type" to "minecraft:matching_blocks", "blocks" to attach, "offset" to listOf(0, -1, 0),
            ))
            placement += mapOf("type" to "minecraft:block_predicate_filter", "predicate" to mapOf(
                "type" to "minecraft:would_survive", "state" to state,
            ))
            placement += mapOf("type" to "minecraft:biome")
            jobs += save(cache, "worldgen/placed_feature/$name.json", mapOf("feature" to "${DecIsland.MOD_ID}:$name", "placement" to placement))
            val tags = rule.getAsJsonArray("biome_tags")
            val targetBiome = if (tags.size() == 0) "#${DecIsland.MOD_ID}:surface_land" else biome(tags[0].asString)
            jobs += biomeModifier(cache, name, targetBiome, "vegetal_decoration")
        }
        return CompletableFuture.allOf(*jobs.toTypedArray())
    }

    private fun javaBlock(bedrockId: String): String {
        val path = bedrockId.substringAfter(':')
        val javaPath = when {
            path in blockIds -> path
            path.endsWith("_crop") && path.removeSuffix("_crop") in blockIds -> path.removeSuffix("_crop")
            else -> error("No Java block for $bedrockId")
        }
        return "${DecIsland.MOD_ID}:$javaPath"
    }

    private fun normalizeVanilla(id: String): String = when (id) {
        "minecraft:grass" -> "minecraft:grass_block"
        "minecraft:snow" -> "minecraft:snow_block"
        "minecraft:snow_layer" -> "minecraft:snow"
        else -> id
    }

    private fun biome(tag: String): String = when (tag) {
        "overworld", "overworld_generation" -> "#c:is_overworld"
        "nether" -> "#c:is_nether"
        "the_end" -> "#c:is_end"
        "soulsand_valley" -> "minecraft:soul_sand_valley"
        "plains" -> "#c:is_plains"
        "mountain" -> "#c:is_mountain"
        "forest" -> "#c:is_forest"
        "flower_forest" -> "minecraft:flower_forest"
        "savanna" -> "#c:is_savanna"
        "desert" -> "#c:is_desert"
        "frozen" -> "#c:is_snowy"
        "swamp" -> "#c:is_swamp"
        "cherry_grove" -> "minecraft:cherry_grove"
        "lush_caves" -> "minecraft:lush_caves"
        "crimson_forest" -> "minecraft:crimson_forest"
        else -> error("Unmapped Bedrock biome tag: $tag")
    }

    private fun countModifier(iterations: Double, chance: Double = 1.0): Map<String, Any> {
        val whole = iterations.toInt()
        val probability = if (iterations < 1.0) iterations * chance else chance
        val trials = if (iterations < 1.0) 1 else whole
        require(trials in 1..64 && probability in 0.0..1.0)
        if (probability == 1.0) return mapOf("type" to "minecraft:count", "count" to trials)
        val distribution = (0..trials).mapNotNull { successes ->
            var combinations = 1.0
            for (i in 1..successes) combinations *= (trials - i + 1).toDouble() / i
            val p = combinations * Math.pow(probability, successes.toDouble()) * Math.pow(1.0 - probability, (trials - successes).toDouble())
            val weight = (p * 1_000_000).roundToInt()
            if (weight <= 0) null else mapOf("data" to successes, "weight" to weight)
        }
        return mapOf("type" to "minecraft:count", "count" to mapOf("type" to "minecraft:weighted_list", "distribution" to distribution))
    }

    private fun heightRange(min: Int, max: Int): Map<String, Any> = mapOf(
        "type" to "minecraft:height_range",
        "height" to mapOf("type" to "minecraft:uniform", "min_inclusive" to mapOf("absolute" to min), "max_inclusive" to mapOf("absolute" to max)),
    )

    private fun biomeModifier(cache: CachedOutput, name: String, biomes: String, step: String): CompletableFuture<*> =
        save(cache, "neoforge/biome_modifier/${name}_generation.json", mapOf(
            "type" to "neoforge:add_features", "biomes" to biomes, "features" to "${DecIsland.MOD_ID}:$name", "step" to step,
        ))

    private fun save(cache: CachedOutput, path: String, data: Any): CompletableFuture<*> =
        DataProvider.saveStable(cache, gson.toJsonTree(data), root.resolve(DecIsland.MOD_ID).resolve(path))

    companion object {
        // Bedrock's two landscape decorations exclude beach, ocean, river, Nether and End.
        // A positive vanilla biome tag is used because vanilla biome tags cannot subtract entries.
        private val SURFACE_LAND_BIOMES = """
            badlands bamboo_jungle birch_forest cherry_grove dark_forest desert eroded_badlands
            flower_forest forest frozen_peaks grove ice_spikes jagged_peaks jungle mangrove_swamp
            meadow mushroom_fields old_growth_birch_forest old_growth_pine_taiga old_growth_spruce_taiga
            plains savanna savanna_plateau snowy_plains snowy_slopes snowy_taiga sparse_jungle
            stony_peaks sunflower_plains swamp taiga windswept_forest windswept_gravelly_hills
            windswept_hills windswept_savanna wooded_badlands
        """.trimIndent().split(Regex("\\s+"))
    }
}
