# 数据生成与验证

`DecIslandModDataGenerator.gatherData` 注册模型、数据映射、配方、注册清单、英中语言、方块掉落和方块/物品标签的 provider。`ModModelsProvider` 根据 `ItemConfig` 和 `BlockConfig` 生成模型和 blockstate；非 BlockItem 物品由物品模型模板生成，方块使用其配置的模型生成器。

| 输入或代码 | 输出或核对位置 |
| --- | --- |
| `ItemConfig`、`BlockConfig`、`ModModelsProvider` | `src/generated/resources/assets/decisland/models/`、`blockstates/` |
| `ModLangProvider` 与基岩语言资源 | `src/generated/resources/assets/decisland/lang/` |
| `ModRecipeProvider` | `src/generated/resources/data/decisland/recipe/`；部分配方在 `src/main/resources/data/` 手工维护 |
| `ModRegistryListProvider` | `list/items.txt`、`list/blocks.txt`、`list/entities.txt` 等 |
| 方块掉落和标签 provider | `src/generated/resources/data/` |

## 常用命令

在项目根目录运行：

```powershell
.\gradlew.bat compileKotlin --offline --console=plain
.\gradlew.bat runData --offline --console=plain
```

此工作区的 `gradle.properties` 默认 Gradle 堆为 896 MB。若完整 Kotlin 编译出现 `Java heap space`，可仅对本次运行提高额度：

```powershell
.\gradlew.bat compileKotlin --offline --console=plain '-Dorg.gradle.jvmargs=-Xmx2048m -XX:+UseSerialGC -Xss512k'
```

`runData` 成功证明注册与数据生成能启动，不证明模型朝向、粒子或界面在游戏内正确显示。资源行为改动还需要在游戏内验证。生成资源不是基岩行为包的自动翻译：`on_use`、方块交互、实体 AI 等仍需人工实现。

物品 ID 迁移清单应从基岩 `ex_items/**/*.json` 的 `minecraft:item.description.identifier` 提取，并与重新生成的 `list/items.txt` 比较，不能用过期文档列表替代。
