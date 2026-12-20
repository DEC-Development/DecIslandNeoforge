# 模型与动画系统

## 两条基岩 geometry 路径

| 对象 | 入口 | JSON 位置 | 最终使用处 |
| --- | --- | --- | --- |
| 实体 | `BedrockEntityAssets` | `assets/decisland/bedrock/models/entity/*.geo.json` | `BedrockAnimatedEntityModel`、`BedrockMobRenderer` 等 |
| 方块 | `decisland:bedrock_block` loader | `assets/decisland/bedrock/models/blocks/*.geo.json` | 方块 model JSON，经 `BedrockBlockGeometry` 烘焙 |

`DecIslandClient.registerGeometryLoaders` 注册方块 loader。实体 geometry 和动画由 `BedrockEntityAssets` 读取、解析并缓存；它支持 `minecraft:geometry` 数组，也兼容旧 `geometry.*` 格式。若同一文件有多个 geometry，可指定 `geometry_identifier`。动画从 `animations` 对象读取，`BedrockAnimationClip` 在关键帧之间插值；`BedrockAnimatedEntityModel` 应用骨骼旋转和缩放。静态实体可以没有动画。

实体的贴图及渲染器选择在 `client/renderer/`，例如 `BedrockMobRenderer`。`BedrockEntityAssets` 缓存解析后的 geometry 和 animation；客户端资源重载事件会清空三个缓存，使资源包更改生效。`GeneratedMobClient.kt` 是 `tools/entity_port/generate.mjs` 的生成结果；批量实体应先核对该生成链，再修改生成文件。生成器运行示例：`node tools/entity_port/generate.mjs --behavior-pack <行为包目录> --resource-pack <资源包目录> [--categories <分类文件>]`。

## 方块模型写法

方块 model JSON 可以直接指向复制进资源包的基岩模型。以 `src/main/resources/assets/decisland/models/block/trellis.json` 为例：

```json
{
  "loader": "decisland:bedrock_block",
  "geometry": "decisland:bedrock/models/blocks/trellis.geo.json",
  "textures": {
    "texture": "decisland:block/trellis",
    "particle": "decisland:block/trellis"
  },
  "bones": ["main", "trellis", "top", "vertical"]
}
```

`geometry` 是资源位置；`textures.texture` 提供方块图集贴图。loader 可选读 `geometry_identifier`、`bones` 和 `cube_indices`，分别用于选择 geometry、筛选骨骼和筛选 cube。`BedrockBlockGeometry` 把 cube 烘焙为方块面，应用骨骼和 cube 的旋转；同时生成反向面，处理双面可见的模型。

方块状态到模型的映射在 `assets/decisland/blockstates/`。多格装饰方块的上下半部应分别映射模型，例如 `TallDecorationBlock` 使用原版 `DoublePlantBlock` 的 `HALF` 和水平方向状态。方块碰撞和放置逻辑属于方块类，不会从 geometry JSON 自动得到。

## 新模型接入步骤

1. 将基岩 geometry JSON 放到上述 `bedrock/models/` 资源目录，贴图放到对应 `textures/` 目录。
2. 实体：在渲染器注册中指定 geometry、动画名称和贴图；静态实体可使用无动画路径。
3. 方块：写 `models/block/*.json` 引用 loader，并配置 blockstate；若有物品形式，还需检查 `models/item/*.json`。
4. 运行 `runData` 后检查生成资源；进入游戏核对朝向、贴图 UV、骨骼变换和碰撞。

模型仅负责外观。实体 AI、方块状态变化、交互、碰撞与掉落必须在对应玩法代码中实现。
