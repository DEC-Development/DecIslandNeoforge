# 数据生成与验证

基岩配方逐条定义在 `src/main/java/com/dec/decisland/datagen/RecipeProvider/recipe/` 的类别文件中。食物、武器、材料、烧炼、召唤物配方与原有同名文件合并；其他类别使用 `ArmorRecipes`、`BlockRecipes`、`AccessoryRecipes` 等文件。它们使用 `ShapedRecipeConfig`、`CookingRecipeConfig` 等配置类和 `RecipeDsl`，由 `ModRecipeProvider` 在 `runData` 时生成 `src/generated/resources/data/decisland/recipe/bedrock/` 的 466 条配方。铜粒和铜剑的兼容配方分别在 `MaterialRecipes` 和 `WeaponRecipes`。修改配方代码后运行 `runData`，并提交生成结果。酿造台的 4 条配方仍由 NeoForge 的注册事件处理。

`DecIslandModDataGenerator.gatherData` 注册模型、数据映射、配方、自然生成、注册清单、英中语言、方块掉落和方块/物品标签的 provider。`ModModelsProvider` 根据 `ItemConfig` 和 `BlockConfig` 生成模型和 blockstate；非 BlockItem 物品由物品模型模板生成，方块使用其配置的模型生成器。

| 输入或代码 | 输出或核对位置 |
| --- | --- |
| `ItemConfig`、`BlockConfig`、`ModModelsProvider` | `src/generated/resources/assets/decisland/models/`、`blockstates/` |
| `ModLangProvider` 与基岩语言资源 | `src/generated/resources/assets/decisland/lang/` |
| `ModRecipeProvider` | `src/generated/resources/data/decisland/recipe/`；部分配方在 `src/main/resources/data/` 手工维护 |
| `natural_feature_rules.json`、`NaturalFeaturesProvider` | `src/generated/resources/data/decisland/worldgen/{configured_feature,placed_feature}/` 和 `neoforge/biome_modifier/` 的 59 组非结构生成规则 |
| `ModRegistryListProvider` | `list/items.txt`、`list/blocks.txt`、`list/entities.txt` 等 |
| 方块掉落和标签 provider | `src/generated/resources/data/` |

## 常用命令

在项目根目录运行：

```powershell
.\gradlew.bat compileKotlin --offline --console=plain
.\gradlew.bat runData --offline --console=plain
python tools/audit_natural_features.py
```

此工作区的 `gradle.properties` 默认 Gradle 堆为 2048 MB。此前的 896 MB 配置会在完整 Kotlin 编译时出现 `Java heap space`，表面上也可能显示为无法连接 Gradle daemon。遇到这类错误时先查 `.gradle/kotlin/errors/` 和 Gradle daemon 日志。

`runData` 成功证明注册与数据生成能启动，不证明模型朝向、粒子或界面在游戏内正确显示。资源行为改动还需要在游戏内验证。生成资源不是基岩行为包的自动翻译：`on_use`、方块交互、实体 AI 等仍需人工实现。

自然生成规则的基岩来源可用 `python tools/snapshot_natural_features.py --behavior-pack <基岩行为包目录>` 重新提取为项目内快照。快照纳入仓库，CI 运行 `runData` 不依赖本机基岩包；修改规则后应同时提交快照和生成资源。实测分布需使用新世界，参见[自然生成测试清单](../test/natural_features.md)。

CI 会在 `build` 后运行 `runData`，并检查 `src/generated/resources` 与 `list` 没有未提交的差异。手写注册入口仍是 `ModBlocks` 和 `Weapon`；其配置、模型、掉落及辅助注册代码分别位于 `BlockRegistrationData.kt` 与 `WeaponRegistration.kt`，公共字段和注册顺序保留在原对象中。

物品 ID 迁移清单应从基岩 `ex_items/**/*.json` 的 `minecraft:item.description.identifier` 提取，并与重新生成的 `list/items.txt` 比较，不能用过期文档列表替代。
