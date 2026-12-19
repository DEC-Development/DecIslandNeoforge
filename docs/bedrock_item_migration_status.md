# 基岩版物品迁移状态

## 生成规则

本清单读取 `E:/MCPEAddons/Dec/DecIslandB/ex_items/*.json` 的基岩版物品
ID，并与当前 Java 数据生成结果 `list/items.txt` 比较。出现在 Java 注册
清单中的 ID 视为已有 Java 物品；不在其中的才列为未注册候选。因此
`bamboo_yataghan`、`catapult` 以及最近迁移的 9 个物品不会再被旧临时清单
误列。

## 当前未注册候选（24 项）

```text
blood_meat
christmas_sock
drift_bottle
energy_totem
everlasting_winter_heart
fire_heart
fire_totem
ghost_dirt_wall
gingerbread_totem
golden_fence
hook_rope
ice_hook_rope
levitation_dirt_wall
magic_mask_bag
magic_scroll_blue
ocean_totem
paraffin_bucket
patterned_vase_red
red_bag
scarecrow
simple_car
simple_glider
tear_from_dream
unknow_book
```

这是“Java 注册缺失”清单，不等同于每项都应直接实现为普通物品；其中
`ghost_dirt_wall`、`levitation_dirt_wall`、`golden_fence` 等还需要根据
基岩版定义确认实际类型（投射物、方块、载具或装饰物）。

## 已确认不应列入未迁移

`bamboo_yataghan`、`catapult`、`bomber`、`bomber_bullet`、
`dragon_fireball_by_player`、`ghost_summoner`、`grapeshot_frozen_ball`、
`leaves_knife`、`levitation_cloud`、`poison_bag`、`soul_fireball` 已存在于
当前 Java 注册/实现中。
