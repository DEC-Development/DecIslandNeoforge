package com.dec.decisland.client.bedrock.model

import com.google.gson.JsonArray
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import com.google.gson.JsonPrimitive
import net.minecraft.client.Minecraft
import net.minecraft.resources.ResourceLocation
import java.io.InputStream
import java.io.InputStreamReader
import java.util.concurrent.ConcurrentHashMap

object BedrockEntityAssets {
    private val geometryCache = ConcurrentHashMap<ResourceLocation, BedrockGeometry>()
    private val namedGeometryCache = ConcurrentHashMap<Pair<ResourceLocation, String>, BedrockGeometry>()
    private val animationCache = ConcurrentHashMap<ResourceLocation, Map<String, BedrockAnimationClip>>()

    fun clearCaches() {
        geometryCache.clear()
        namedGeometryCache.clear()
        animationCache.clear()
    }

    fun geometry(resourceId: ResourceLocation): BedrockGeometry =
        geometryCache.computeIfAbsent(resourceId) { loadGeometry(it) }

    fun geometry(resourceId: ResourceLocation, identifier: String): BedrockGeometry =
        namedGeometryCache.computeIfAbsent(resourceId to identifier) { loadGeometry(resourceId, identifier) }

    fun animation(resourceId: ResourceLocation, animationName: String): BedrockAnimationClip =
        animationCache.computeIfAbsent(resourceId) { loadAnimations(it) }[animationName]
            ?: error("Missing Bedrock animation '$animationName' in $resourceId")

    private fun loadGeometry(resourceId: ResourceLocation, identifier: String? = null): BedrockGeometry {
        val root = parseJson(resourceId)
        val geometryObject = root.getAsJsonArrayOrNull("minecraft:geometry")
            ?.firstOrNull { candidate -> identifier == null ||
                candidate.isJsonObject && candidate.asJsonObject.getAsJsonObjectOrNull("description")
                    ?.getAsJsonPrimitiveOrNull("identifier")?.asString == identifier }
            ?.takeIf(JsonElement::isJsonObject)
            ?.asJsonObject

        if (geometryObject != null) {
            val description = geometryObject.getAsJsonObjectOrNull("description")
                ?: error("Bedrock geometry description missing in $resourceId")
            val bones = geometryObject.getAsJsonArrayOrNull("bones")
                ?.mapNotNull { element -> element.takeIf(JsonElement::isJsonObject)?.asJsonObject }
                ?.map(::parseBone)
                ?: emptyList()

            return BedrockGeometry(
                identifier = description.getAsJsonPrimitiveOrNull("identifier")?.asString ?: resourceId.toString(),
                textureWidth = description.getAsJsonPrimitiveOrNull("texture_width")?.asInt ?: 64,
                textureHeight = description.getAsJsonPrimitiveOrNull("texture_height")?.asInt ?: 64,
                bones = bones,
            )
        }

        val legacyEntry = root.entrySet()
            .firstOrNull { (name, value) -> name.startsWith("geometry.") && value.isJsonObject }
            ?: error("Invalid Bedrock geometry file: $resourceId")
        val legacyGeometryObject = legacyEntry.value.asJsonObject
        val bones = legacyGeometryObject.getAsJsonArrayOrNull("bones")
            ?.mapNotNull { element -> element.takeIf(JsonElement::isJsonObject)?.asJsonObject }
            ?.map(::parseBone)
            ?: emptyList()

        return BedrockGeometry(
            identifier = legacyEntry.key,
            textureWidth = legacyGeometryObject.getAsJsonPrimitiveOrNull("texturewidth")?.asInt ?: 64,
            textureHeight = legacyGeometryObject.getAsJsonPrimitiveOrNull("textureheight")?.asInt ?: 64,
            bones = bones,
        )
    }

    private fun loadAnimations(resourceId: ResourceLocation): Map<String, BedrockAnimationClip> {
        val root = parseJson(resourceId)
        val animationsObject = root.getAsJsonObjectOrNull("animations")
            ?: error("Invalid Bedrock animation file: $resourceId")

        return buildMap {
            animationsObject.entrySet().forEach { (name, value) ->
                val animationObject = value.takeIf(JsonElement::isJsonObject)?.asJsonObject ?: return@forEach
                val bonesObject = animationObject.getAsJsonObjectOrNull("bones") ?: JsonObject()
                val boneAnimations = buildMap {
                    bonesObject.entrySet().forEach { (boneName, boneValue) ->
                        val boneObject = boneValue.takeIf(JsonElement::isJsonObject)?.asJsonObject ?: return@forEach
                        put(
                            boneName,
                            BedrockBoneAnimation(
                                rotationFrames = parseAnimationTrack(boneObject.get("rotation")),
                                scaleFrames = parseAnimationTrack(boneObject.get("scale")),
                            ),
                        )
                    }
                }

                put(
                    name,
                    BedrockAnimationClip(
                        name = name,
                        loop = when (val loop = animationObject.get("loop")) {
                            null -> false
                            else -> if (loop.isJsonPrimitive && loop.asJsonPrimitive.isBoolean) {
                                loop.asBoolean
                            } else {
                                loop.asString.equals("loop", ignoreCase = true)
                            }
                        },
                        lengthSeconds = animationObject.getAsJsonPrimitiveOrNull("animation_length")?.asFloat ?: 0.0f,
                        boneAnimations = boneAnimations,
                    ),
                )
            }
        }
    }

    private fun parseBone(obj: JsonObject): BedrockBone = BedrockBone(
        name = obj.getAsJsonPrimitiveOrNull("name")?.asString ?: error("Bedrock bone missing name"),
        parent = obj.getAsJsonPrimitiveOrNull("parent")?.asString,
        pivot = parseVec3(obj.get("pivot")),
        rotation = parseVec3(obj.get("rotation")),
        cubes = obj.getAsJsonArrayOrNull("cubes")
            ?.mapNotNull { it.takeIf(JsonElement::isJsonObject)?.asJsonObject }
            ?.map { cubeObject ->
                BedrockCube(
                    origin = parseVec3(cubeObject.get("origin")),
                    size = parseVec3(cubeObject.get("size")),
                    // GeckoLib treats an omitted cube pivot as the model
                    // origin. It does not inherit the bone pivot.
                    pivot = parseVec3(cubeObject.get("pivot")),
                    rotation = parseVec3(cubeObject.get("rotation")),
                    uv = parseUv(cubeObject.get("uv")),
                    faceUvs = parseFaceUvs(cubeObject.get("uv")),
                    inflate = cubeObject.getAsJsonPrimitiveOrNull("inflate")?.asFloat ?: 0.0f,
                    mirror = cubeObject.getAsJsonPrimitiveOrNull("mirror")?.asBoolean ?: false,
                    hasPivot = cubeObject.has("pivot"),
                    hasRotation = cubeObject.has("rotation"),
                )
            }
            ?: emptyList(),
        textureMeshes = obj.getAsJsonArrayOrNull("texture_meshes")
            ?.mapNotNull { it.takeIf(JsonElement::isJsonObject)?.asJsonObject }
            ?.map { meshObject ->
                BedrockTextureMesh(
                    texture = meshObject.getAsJsonPrimitiveOrNull("texture")?.asString ?: "default",
                    position = parseVec3(meshObject.get("position")),
                    rotation = parseVec3(meshObject.get("rotation")),
                    localPivot = parseVec3(meshObject.get("local_pivot")),
                    scale = parseVec3(meshObject.get("scale"), BedrockVec3(1.0f, 1.0f, 1.0f)),
                )
            }
            ?: emptyList(),
        locators = obj.getAsJsonObjectOrNull("locators")
            ?.entrySet()
            ?.mapNotNull { (name, value) ->
                parseVec3OrNull(value)?.let { name to BedrockLocator(name, it) }
            }
            ?.toMap()
            ?: emptyMap(),
    )

    private fun parseAnimationTrack(element: JsonElement?): List<BedrockKeyframe> {
        if (element == null || element.isJsonNull) {
            return emptyList()
        }
        if (element.isJsonArray) {
            val vector = parseAnimationVectorWithExpressions(element) ?: return emptyList()
            return listOf(BedrockKeyframe(0.0f, vector.value, vector.expressions))
        }
        if (!element.isJsonObject) {
            return emptyList()
        }

        return element.asJsonObject.entrySet()
            .mapNotNull { (timeKey, value) ->
                val time = timeKey.toFloatOrNull() ?: return@mapNotNull null
                val vector = parseAnimationVectorWithExpressions(value) ?: return@mapNotNull null
                BedrockKeyframe(time, vector.value, vector.expressions)
            }
            .sortedBy(BedrockKeyframe::timeSeconds)
    }

    private data class ParsedAnimationVector(
        val value: BedrockVec3,
        val expressions: List<String?>,
    )

    private fun parseAnimationVectorWithExpressions(element: JsonElement): ParsedAnimationVector? {
        val vectorElement = when {
            element.isJsonArray -> element
            element.isJsonObject -> {
                val obj = element.asJsonObject
                obj.get("post") ?: obj.get("vector") ?: obj.get("pre")
            }
            else -> null
        } ?: return null

        if (!vectorElement.isJsonArray) {
            return null
        }
        val array = vectorElement.asJsonArray
        if (array.size() < 3) {
            return null
        }

        val values = FloatArray(3)
        val expressions = arrayListOf<String?>()
        for (index in 0 until 3) {
            val primitive = array[index].takeIf(JsonElement::isJsonPrimitive)?.asJsonPrimitive
            when {
                primitive?.isNumber == true -> {
                    values[index] = primitive.asFloat
                    expressions += null
                }
                primitive?.isString == true -> {
                    val text = primitive.asString
                    val staticValue = text.toFloatOrNull()
                    values[index] = staticValue ?: 0.0f
                    expressions += if (staticValue == null) text else null
                }
                else -> {
                    values[index] = 0.0f
                    expressions += null
                }
            }
        }

        return ParsedAnimationVector(
            value = BedrockVec3(values[0], values[1], values[2]),
            expressions = expressions,
        )
    }

    private fun parseUv(element: JsonElement?): Pair<Int, Int>? {
        val array = element?.takeIf(JsonElement::isJsonArray)?.asJsonArray ?: return null
        if (array.size() < 2) {
            return null
        }
        return array[0].asInt to array[1].asInt
    }

    private fun parseFaceUvs(element: JsonElement?): Map<String, BedrockFaceUv> {
        if (element == null || !element.isJsonObject) return emptyMap()
        return buildMap {
            element.asJsonObject.entrySet().forEach { (face, value) ->
                if (!value.isJsonObject) return@forEach
                val obj = value.asJsonObject
                val uv = obj.getAsJsonArrayOrNull("uv") ?: return@forEach
                val size = obj.getAsJsonArrayOrNull("uv_size")
                if (uv.size() < 2 || size == null || size.size() < 2) return@forEach
                put(
                    face.lowercase(),
                    BedrockFaceUv(
                        uv[0].asFloat,
                        uv[1].asFloat,
                        size[0].asFloat,
                        size[1].asFloat,
                    ),
                )
            }
        }
    }

    private fun parseVec3(element: JsonElement?, fallback: BedrockVec3 = BedrockVec3.ZERO): BedrockVec3 =
        parseVec3OrNull(element) ?: fallback

    private fun parseVec3OrNull(element: JsonElement?): BedrockVec3? {
        val array = element?.takeIf(JsonElement::isJsonArray)?.asJsonArray ?: return null
        if (array.size() < 3) {
            return null
        }

        // 基岩动画可能含 Molang 表达式（如 "query.target_x_rotation"），无法静态求值 → 跳过该关键帧
        return BedrockVec3(
            array[0].asFloatOrNull() ?: return null,
            array[1].asFloatOrNull() ?: return null,
            array[2].asFloatOrNull() ?: return null,
        )
    }

    private fun JsonElement.asFloatOrNull(): Float? {
        val primitive = this as? JsonPrimitive ?: return null
        return when {
            primitive.isNumber -> primitive.asFloat
            primitive.isString -> primitive.asString.toFloatOrNull()
            else -> null
        }
    }

    private fun parseJson(resourceId: ResourceLocation): JsonObject {
        openResource(resourceId).use { stream ->
            if (stream == null) {
                error("Missing Bedrock asset: $resourceId")
            }

            return InputStreamReader(stream).use { reader ->
                JsonParser.parseReader(reader).asJsonObject
            }
        }
    }

    private fun openResource(resourceId: ResourceLocation): InputStream? {
        val resourceManager = runCatching { Minecraft.getInstance().resourceManager }.getOrNull()
        val resource = resourceManager?.getResource(resourceId)?.orElse(null)
        if (resource != null) {
            return resource.open()
        }

        val classLoader = Thread.currentThread().contextClassLoader ?: javaClass.classLoader
        val fallbackPath = "assets/${resourceId.namespace}/${resourceId.path}"
        return classLoader.getResourceAsStream(fallbackPath)
    }

    private fun JsonObject.getAsJsonArrayOrNull(name: String): JsonArray? =
        get(name)?.takeIf(JsonElement::isJsonArray)?.asJsonArray

    private fun JsonObject.getAsJsonObjectOrNull(name: String): JsonObject? =
        get(name)?.takeIf(JsonElement::isJsonObject)?.asJsonObject

    private fun JsonObject.getAsJsonPrimitiveOrNull(name: String) =
        get(name)?.takeIf(JsonElement::isJsonPrimitive)?.asJsonPrimitive

    private fun JsonArray.firstOrNull(): JsonElement? = if (size() > 0) get(0) else null
}
