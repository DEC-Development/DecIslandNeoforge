# 实体与世界生成

## 实体注册与行为

`ModEntities` 注册手工实现的实体、投射物和部分特殊生物。`GeneratedMobs` 是 `tools/entity_port/generate.mjs` 的批量生成注册表，负责许多基岩生物的类型、属性和生成蛋。通用属性与基础 AI 在 `entity/custom/BedrockMob.kt`；特有机制则放在专用类，例如 `LeavesGolem.kt`、`ZombieWarrior.kt`。召唤物的归属、目标过滤和生命周期可查 `SummonedMobSupport.kt`。

实体注册、属性、生成规则和客户端渲染是独立步骤：只在 `GeneratedMobs` 注册 ID 不代表特殊 AI、掉落或基岩动画已完整还原。渲染器见[模型与动画](models.md)，投射实体见[投射物与物理](projectiles.md)。批量调整生成实体前先核对生成脚本和输入数据，避免手改生成文件后被覆盖。

## 世界生成

`ModWorldgen` 注册 `VoidBiomeSource` 与 `FractalSurfaceChunkGenerator` 的 codec。相关地形参数在 `worldgen/` 的设置与 Perlin 实现中；维度配置见 `ModDimensions.kt`，传送门实现见 `world/portal/`。世界生成规则与方块/物品迁移分开核对，数据生成成功不等于新世界地形符合预期。

更改生成器 codec 或维度数据时，应使用新世界验证地形和传送；旧存档可能保留既有区块，不能用它判断新地形是否生效。

19 条矿石、36 条装饰植物及 4 条地表装饰/箱子自然生成规则已由 `NaturalFeaturesProvider` 接入现有 `runData`，配置特征、放置特征和群系注入都从基岩规则快照生成。来源、映射与限制见[迁移记录](../migration/worldgen_ore_plants_plan.md)。这些规则独立于自定义区块生成器。
