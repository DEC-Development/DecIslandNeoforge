# DecIsland 开发文档

这里记录当前 Java 版的实现。代码和资源文件是最终依据；旧迁移记录保留为核对过程，不能单独作为现状证明。

## 系统说明

| 主题 | 用途 |
| --- | --- |
| [项目结构与入口](systems/architecture.md) | 模组注册、资源位置、基岩源目录 |
| [模型与动画](systems/models.md) | 基岩 geometry JSON 的实体和方块加载路径 |
| [方块与物品](systems/blocks_items.md) | 注册、配置、方块物品、多格方块 |
| [实体与世界生成](systems/entities_world.md) | 生物注册、AI、维度和地形生成 |
| [自然生成迁移记录](migration/worldgen_ore_plants_plan.md) | 全部非结构矿石、植物、地表装饰及箱子生成规则 |
| [投射物与物理](systems/projectiles.md) | 发射、速度、不确定性、碰撞、惯性 |
| [粒子与特效](systems/particles.md) | 基岩粒子清单、发射器、同步 |
| [魔力与饰品](systems/mana_accessories.md) | 数据附件、恢复倒计时、冷却加速 |
| [网络、界面与任务](systems/network_ui.md) | Payload、蓝卷轴、猎人之书 |
| [数据生成与验证](systems/datagen.md) | `runData`、生成资源、清单核对 |

## 迁移记录

- [物品 ID 状态](migration/item_status.md)：按基岩版物品 ID 比对 Java 注册表；功能完成情况需另外核对。
- [武器行为](migration/weapon_behavior.md)、[饰品](migration/accessories.md)、[投射物批次](migration/projectiles_bomber_to_soul_fireball.md)：当时的迁移分析和实现记录。
- [专题核对与修复](notes/README.md)：速度、粒子等问题的历史记录。

## 测试清单

- [方块逐项测试清单](test/block_test_checklist.md)：164 个方块的实机勾选表。
- [自然生成实机测试清单](test/natural_features.md)：59 条非结构特征生成规则。

新增系统时先更新对应的 `systems/` 文档，再在迁移记录中写本次具体差异。不要把过去的“待迁移名单”当作当前清单；当前 ID 清单由 `list/items.txt` 和基岩物品 JSON 重新计算。
