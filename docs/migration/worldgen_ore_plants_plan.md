# 非结构特征自然生成

基岩行为包共有 67 条生成规则。其中 **19 条矿石**、**36 条装饰植物**和 **4 条地表装饰/箱子**不依赖 `.mcstructure`，已接入 Java 数据生成，共 59 条。剩余 8 条直接或通过随机选择器引用结构模板；实体和结构生成不在本批范围内。

## 数据流

1. `tools/snapshot_natural_features.py --behavior-pack E:/MCPEAddons/Dec/DecIslandB` 从基岩 `features` 与 `feature_rules` 读取规则，处理源文件中的注释，将规则快照保存到 `src/main/resources/assets/decisland/natural_feature_rules.json`。快照已纳入项目，因此 CI 不需要本机基岩包。
2. `NaturalFeaturesProvider` 在 `runData` 时读取快照，生成每条规则的 `configured_feature`、`placed_feature` 和 NeoForge `biome_modifier`，共 **177 个特征 JSON**，另生成 1 个陆地群系标签。生成资源存放在 `src/generated/resources/data/decisland/`。
3. 基岩植物方块 ID 与 Java 注册 ID 不一致时，provider 先查精确 ID，再查去掉 `_crop` 的 ID；找不到就让数据生成失败。只为有自然生成规则的 36 种植物生成特征。

## 映射规则

| 基岩概念 | Java 实现 |
| --- | --- |
| `ore_feature.count` 和 `may_replace` | 原版 `minecraft:ore` 配置特征；按基岩目标方块精确替换石头、深板岩、下界岩或末地石 |
| 矿石 `iterations`、Y 区间 | `minecraft:count`、水平随机与 `minecraft:height_range`；0.5 次转换为每区块 50% 概率的一次尝试 |
| 植物 `scatter_chance` | 按百分数解释，和 `iterations` 形成二项分布计数；`100` 为每次尝试都执行 |
| 地表与地下植物 | 地表用高度图；洞穴、下界植物用绝对 Y 范围；方块替换、支撑方块和 `would_survive` 一起约束放置 |
| 基岩群系标签 | 映射为 NeoForge `c:` 标签或精确原版群系 ID；已覆盖主世界、下界、末地、平原、森林、山地、沙漠、沼泽、冰雪、繁花森林、樱花树林、繁茂洞穴、绯红森林和灵魂沙峡谷 |
| 基岩 `minecraft:multiface_feature` | 当前 Java 植物方块没有原版 multiface 状态，改用单方块特征并保持地面支撑、Y 区间及尝试次数 |
| 小石子、石堆的排除群系 | 通过 `decisland:surface_land` 群系标签列出原版主世界陆地群系，排除海滩、海洋、河流及其他维度；模组新增群系需手动加入该标签 |
| 箱子与地表装饰 | 四条基岩规则的 X/Z 都固定为 0，且放置后不再是空气；Java 将多次尝试合并成一次 0/1 放置，概率为 `1 - (1 - scatter_chance/100)^iterations`，不再给每次尝试独立随机 X/Z。仍检查可替换方块、支撑方块与存活条件；箱子保持默认锁定状态 |

`houttuynia_crop` 的内层 scatter 规则已折算为总尝试概率，生成总量相近，但小片聚集形状不能与基岩完全一致。基岩矿脉算法也与 Java `OreFeature` 不同：`count` 映射为矿脉大小，单个矿脉的实际形状仍需在新世界实测比较。

四条箱子与地表装饰规则现在每区块最多生成一个。这个概率换算假设基岩 `scatter_chance` 是**每次尝试**的百分比；基岩引擎的实际抽样作用域仍需通过新世界对照确认。固定 X/Z 与基岩源规则一致，但可能使生成位置呈区块网格；若实测基岩位置会在区块内变化，需再调整坐标映射。

普通和冰冻板条箱现在采用用户指定的 **8×8 区块区域**：`GridCellPlacement` 使用世界种子、区域坐标和箱子种类 salt，在每个区域确定一个候选区块；该区块再随机选区块内 X/Z 放置一次。候选区块仍须通过各自的群系、可替换方块与地面条件，所以一个区域可能没有实际生成的板条箱。该规则替代这两种箱子原先的 `iterations`/`scatter_chance` 概率；石子和石堆继续使用上面的 0/1 概率换算。

## 覆盖与验证

- 主世界：蓝宝石、红宝石、流矿、铀矿，共 4 条。铀矿源 JSON 中带注释的深板岩替换项未启用，因此只替换石头。
- 下界：煤、钻石、绿宝石、铁、青金石、红石矿，以及灵魂沙峡谷钻石矿，共 7 条。
- 末地：煤、钻石、绿宝石、金、铁、青金石、通用末地矿、红石矿，共 8 条。
- 植物：36 条源规则全部覆盖，包括繁茂洞穴和绯红森林植物。
- 地表装饰：`small_stone_block_entity`、`stone_heap`、`crate`、`frozen_crate`，共 4 条。石子与石堆用陆地标签；普通箱子在平原、冰冻箱子在冰雪群系。

运行 `python tools/audit_natural_features.py` 可检查每条规则的三份生成资源、目标方块与注册 ID。`gradlew runData` 验证生成；`runGameTestServer` 当前因为项目没有注册 GameTest，在加载世界之前报 `No test functions were given`，无法用它确认生成资源能在世界中加载。最终分布和碰撞规则请按[自然生成测试清单](../test/natural_features.md)在**新世界**验证，旧区块不会重新生成。
