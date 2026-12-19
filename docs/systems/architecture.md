# 项目结构与入口

## 版本与源数据

- 当前模组 ID 是 `decisland`；Minecraft 1.21.1，NeoForge 21.1.247，版本配置见 `gradle.properties`。
- Java/Kotlin 代码实际放在 `src/main/java/com/dec/decisland/`，不要因目录名误判为纯 Java 项目。
- 基岩行为包在 `E:/MCPEAddons/Dec/DecIslandB`，资源包在 `E:/MCPEAddons/Dec/DecIslandR`。迁移时按物品或实体 JSON 中的 `identifier` 核对，不只看文件名。
- 基岩命名空间 `dec:` 在本项目对应 `decisland:`；配置、配方、战利品和任务数据中的 ID 也要转换。

## 运行时入口

`DecIsland.kt` 的构造函数加载物品分类、方块、实体、粒子、效果、附件、世界生成，并将注册表接入 mod event bus。`DecIslandClient.kt` 负责客户端模型加载器、渲染器、粒子工厂等注册。各 `@EventBusSubscriber` 对象负责运行时事件，例如魔力恢复、饰品冷却和网络 Payload 注册。

| 目录 | 内容 |
| --- | --- |
| `item/`, `block/`, `entity/` | 注册与玩法实现 |
| `client/bedrock/model/`, `client/renderer/` | 基岩模型解析与实体渲染 |
| `particles/`, `client/bedrock/` | 粒子定义与客户端发射 |
| `mana/`, `attachment/`, `events/` | 玩家状态和周期效果 |
| `network/`, `client/gui/` | 服务端到客户端的特效、状态和界面消息 |
| `datagen/` | 模型、语言、配方、标签、战利品和注册清单生成 |
| `worldgen/`, `world/` | 世界生成、维度与传送门 |

## 资源边界

手工维护的资源在 `src/main/resources/`，例如 `assets/decisland/bedrock/` 下的 geometry、animation JSON，以及 `assets/decisland/particles/` 下的基岩粒子 JSON。`src/generated/resources/` 是 `runData` 的输出；模型或语言可以由配置生成，也可以在 `src/main/resources/` 放手工模型。修改生成规则应改对应 `datagen/` 或配置源，再重跑生成。

旧迁移记录在 `docs/migration/` 和 `docs/notes/`。其中的计划、数值和路径可能是当时快照；需要确认现状时先看代码和资源。
