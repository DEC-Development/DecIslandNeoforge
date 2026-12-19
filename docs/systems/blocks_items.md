# 方块与物品系统

## 注册与配置

`DecIsland.kt` 加载 `item/category/` 下的分类对象以及 `ModBlocks`。物品通过 `ModItems.registerItem(ItemConfig)` 注册；`ItemConfig.Builder` 保存名称、自定义 Item 构造、原版 `Item.Properties`、创造模式页、模型模板、扩展属性和标签。普通材料可使用分类中的注册帮助函数；有主动行为的物品应提供专用 `Item` 类或项目已有的通用适配器。

`ModBlocks.kt` 使用 `BlockConfig` 和若干简化注册函数注册方块。`BlockConfig` 保存方块实现、属性、是否生成 BlockItem、模型、掉落和标签。方块注册与物品注册是两件事：基岩物品 ID 与 Java 方块物品 ID 可能不同，迁移清单要按真实 ID 判断。`christmas_gift` 按项目约定直接由 `christmas_gift_block` 的 BlockItem 代替。

## 方块交互

`block/custom/` 放复杂方块行为。`TallDecorationBlock` 基于原版 `DoublePlantBlock` 实现上下两格及朝向；`TrellisBlock`、`IceRopeBlock`、`DirtGhostBlock` 等负责各自的状态和生命周期。`ModBlocks.registerSimpleBedrockBlock` 注册的方块只有配置指定的基础行为；基岩 JSON 中的 `on_interact`、计时、状态切换或召唤不会自动迁移。迁移祭坛一类方块时须另写交互逻辑，并核对其配套物品。

## 多格方块接入

1. 先查原版已有的方块基类和状态，如 `DoublePlantBlock`、`HALF`、`HORIZONTAL_FACING`。
2. 明确占用的方块位置、放置失败条件、邻块破坏、掉落和碰撞形状。
3. 在 blockstate 为每个半部、朝向或阶段指定模型。外观可以复用[基岩方块模型 loader](models.md)。
4. 检查 BlockItem 的物品模型和掉落表，避免上下半部重复掉落。

## 物品迁移核对

先从基岩 `ex_items/**/*.json` 的 `minecraft:item.description.identifier` 确定 ID，再看 `on_use`、`throwable`、`projectile`、`block_placer`、冷却、耐久和脚本引用。`list/items.txt` 只能证明 Java 已注册同名物品，不能证明功能已还原。当前 ID 比对及已知占位功能见[物品迁移状态](../migration/item_status.md)。
