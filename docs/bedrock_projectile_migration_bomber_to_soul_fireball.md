# 基岩版投射物迁移核对：bomber 至 soul_fireball

## 后续修正：poison_bag 与 soul_fireball

- `poison_bag` 的 `poison_powder` 客户端动画每 tick 触发一次 `poison_spit_particle`。原粒子文件中的 `emitter_lifetime_once` 为空；Java 解析器此前将空值当作 0 tick，导致首帧发射被跳过。现在为空时给予首帧发射机会，同时支持该粒子使用的 Molang 三维初速度数组。
- `soul_fireball` 按玩家反馈恢复穿墙和沿途引火：碰撞方块时保持飞行，每 tick 对路径采样，在有合法火焰落点的空气格放置火焰，并遵循 `mobGriefing`。原有命中实体伤害、着火和 60 tick 引信爆炸保留。此处穿墙及沿途引火是目标游戏行为；基岩实体 JSON 的 `catch_fire` 仅描述碰撞引火，不能单凭该字段证明穿墙能力。
- 后续调整：灵魂烈焰弹生成时开启无方块物理阻挡，不再受伤反弹或命中实体后停住；累计飞行 15 格即移除（若先到 60 tick 引信则先爆炸）。
- 距离上限再次修正：最后一段飞行在碰撞和引信逻辑前完成，到达累计 15 格的位置立即 `discard()`，不再因浮点余量停住等待爆炸。

本文记录本批 9 个物品/投射物迁移前后，对基岩版行为包和资源包的逐项核对结果。核对源为：

- `_tmp_bedrock_source/DecIslandB`：物品、实体、配方、函数和脚本
- `_tmp_bedrock_source/DecIslandR`：客户端实体、模型、贴图和粒子

实现目标是复用项目现有的统一系统：投射物使用 `BedrockConfiguredProjectileItem` 和 `BedrockSpecialProjectile`，基岩版粒子通过现有 `BedrockEmitterManager` 解析和播放，客户端实体贴图/模型按基岩版客户端实体定义选择。

## 迁移清单

| 标识符 | 基岩版核对到的行为 | NeoForge 实现 |
|---|---|---|
| `bomber` | 检查 `bomber_bullet`；一次发射 3 个 `fake_fireball`；速度 3，不确定性 5；播放爆炸声、射击动作、烟雾粒子和摄像机震动；冷却 2 秒；耐久 352 | 统一投射物物品；副手弹药优先；一次消耗 1 枚弹药；发射 3 个火球；成功使用损耗 1 点耐久，并发送现有镜头震动包 |
| `bomber_bullet` | 可放副手；`fire_charge + blaze_powder` 无序配方，产出 3 | 普通弹药物品，补齐副手使用和基岩版配方 |
| `dragon_fireball_by_player` | 速度 1.3，不确定性 10，无重力；命中生成半径 4、持续 10 秒、重应用间隔 20 tick、紫色 `[220,0,239]` 的龙息区域云；不影响拥有者；受伤反弹；3 秒 fuse 到期后移除 | 统一投射物；AreaEffectCloud 使用饱和效果、龙息粒子、固定颜色和 20 tick 重应用间隔；60 tick fuse |
| `ghost_summoner` | 魔法值必须大于 10；播放紫水晶音效和召唤粒子；在玩家前方上方生成 `friendly_little_soul`，发射力 1；消耗 10 魔法值和 1 点耐久；冷却 0.2 秒；召唤物 10 秒后消失 | 复用 `BedrockSummonWeapon`；保留友军归属、跟随、攻击怪物、生命周期和消失粒子 |
| `grapeshot_frozen_ball` | 冷却 1 秒；一次消耗 1 个；发射 1 个精准冰霜球和 5 个不精准冰霜球；播放冬季粒子和雪傀儡射击声 | 统一多发投射物系统；精准与不精准投射物分开配置 |
| `leaves_knife` | 速度 1.9，不确定性 10，重力 0.03，惯性 1.1；伤害 6、击退；命中实体/方块播放树叶声音；客户端使用 `geometry.dart`、`animation.facing.direct`、`animation.dart.spin` | 使用统一 `BedrockProjectileRenderer`，读取项目已有 `dart.geometry.json` 的 `texture_mesh`，材质绑定 `leaves_knife` 贴图；不使用雪雪球模型替代 |
| `levitation_cloud` | 速度 0.75，不确定性 15，无重力；伤害 4、击退；施加 100 tick、等级 1 漂浮；命中声 `bullet.hit`；受伤反弹；3 秒 fuse 到期移除 | 统一投射物；漂浮效果、击退、音效、反弹和 60 tick fuse |
| `poison_bag` | 冷却 2.5 秒；一次消耗 1 个；发射 20 个 `poison_powder`；播放雪傀儡射击声；投射物不显示几何模型，只播放 `poison_spit_particle` 轨迹 | 统一多发投射物；碰撞箱 `0.1 × 0.1`；空渲染器 + 基岩版毒液粒子轨迹；伤害 3、击退、中毒 100 tick |
| `soul_fireball` | 速度 1.3，不确定性 15，无重力；伤害 6、命中着火；命中实体后停留；3 秒 fuse 到期爆炸，威力 2；不主动引燃爆炸方块；受伤反弹；落地移除 | 统一投射物；区分命中实体效果与 fuse 爆炸；60 tick fuse；爆炸交互遵循 mob-griefing 路径 |

## 已确认的实体参数

- `fake_fireball`：碰撞箱 `0.31 × 0.31`，速度由轰炸者脚本传入 3；实体自身默认速度字段为 1.6，不能误用于轰炸者的发射速度。
- `dragon_fireball_by_player`、`frozen_ball`、`frozen_ball_inaccurated`、`levitation_cloud`、`soul_fireball`：碰撞箱 `0.31 × 0.31`。
- `leaves_knife`：碰撞箱 `0.25 × 0.25`。
- `poison_powder`：碰撞箱 `0.1 × 0.1`。
- `frozen_ball` 的行为包控制器每个实体 tick 发射一次 `everlasting_winter_wake_particle`；`frozen_ball_inaccurated` 的 timer 是 `0.3` 秒，即 6 tick。两者不能共用同一个轨迹间隔。
- 所有源文件中 `fuseLength: 3` 按基岩版秒数解释，迁移为 60 tick，而不是 3 tick。

## 客户端资源核对

- `fake_fireball`、龙息弹、冰霜球、不精准冰霜球、悬浮云、灵魂烈焰弹使用基岩版 `geometry.item_sprite`，在 Java 客户端由统一 billboard 渲染器绘制。
- `leaves_knife` 的客户端实体明确写的是 `geometry.dart`，不是同目录下独立的 `leaves_knife.geo.json`。因此渲染器调用项目已有 `dart.geometry.json`，并通过 `texture_mesh` 渲染物品模型；贴图为 `textures/item/leaves_knife.png`。
- `poison_powder` 的基岩版客户端实体使用空贴图和空可见模型，视觉表现来自 `poison_spit_particle`；Java 端使用空渲染器并保留粒子轨迹。
- 召唤物 `friendly_little_soul` 继续使用项目已有的基岩版生物模型、动画和材质系统。

## 配方核对

已按行为包补齐以下配方：

- `bomber_bullet`：`fire_charge + blaze_powder -> 3`
- `dragon_fireball_by_player`：`ender_breath + fire_charge -> 2`
- `ghost_summoner`：形状 `" AB" / " XA" / "X  "`，材料为冰霜魔杖、幽灵锭、冰之心
- `leaves_knife`：原木标签 + 自然之眼，产出 16
- `levitation_cloud`：潜影壳 + 药水，产出 3
- `poison_bag`：毒腺 + 皮革，产出 2

配方生成位置为 `src/main/java/com/dec/decisland/datagen/RecipeProvider/recipe/WeaponRecipes.kt`，修改后需要运行 `runData` 更新生成资源。

## 验证重点

1. 轰炸者没有弹药时不能发射；副手有轰炸弹时优先使用副手；一次发射 3 枚火球且只消耗 1 枚弹药。
2. 龙息弹命中后生成紫色龙息云，云持续 10 秒且每 20 tick 对实体重新施加效果，拥有者不受影响。
3. 唤魂者只有魔法值大于 10 时可以使用，召唤物 10 秒后播放消失粒子并移除。
4. 霰弹冰霜球发射 1+5 枚，精准弹每 tick 产生冬季轨迹，不精准弹每 6 tick 产生一次。
5. 绿叶飞刀使用 `dart` 的 `texture_mesh` 模型和自身贴图，不能退化为雪球或紫黑材质。
6. 毒囊发射 20 枚不可见几何实体，只显示正确的毒液粒子。
7. 灵魂烈焰弹保持 60 tick fuse，命中实体后停留并在 fuse 到期时爆炸，落地则移除。

## 最终核对与验证

- 已重新读取并对照行为包中的 `ex_items`、`entities`、`functions/item`、配方和服务器脚本，以及资源包中的客户端实体、几何模型、贴图和粒子定义。
- 已确认 `bomber` 的三发速度为 3、不确定性为 5，弹药清除一次；`grapeshot_frozen_ball` 为 1 个精准冰霜球加 5 个不精准冰霜球；`poison_bag` 为 20 个毒粉投射物。
- 已将基岩版 `snowballpoof` 映射为 Java 原版 `ITEM_SNOWBALL` 命中粒子，避免误用普通物品碎片粒子。
- 已保留唤魂者的基岩版附魔等级 27、魔法值条件 `> 10`、10 秒生命周期、召唤/消失粒子以及抗性和隐身效果。
- 已通过 `compileKotlin`、`compileJava` 和 `runData`；生成资源位于 `src/generated/resources`。
- `runClient` 已完成模组、模型、粒子和资源重载初始化，未出现本批新增内容导致的崩溃；日志中仍有项目原有的 `flintlock_bullet` 配方、`chest_monster` 和 `leaves_golem` 战利品表解析错误，这些不属于本批迁移范围。
- 当前仍建议在客户端逐项进行实际交互测试，尤其是龙息云、绿叶飞刀模型、毒囊粒子和灵魂烈焰弹的 fuse 行为。
