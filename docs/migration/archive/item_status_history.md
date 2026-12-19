# 当前物品 ID 迁移状态

以基岩版 651 个不同物品 ID 和 Java 的 `list/items.txt` 重新核对，唯一没有同名 Java 注册 ID 的是 `christmas_gift`。它已按既定方案由 `christmas_gift_block` 方块物品替代，因此没有尚未注册的独立物品。此结论只针对物品 ID；`blood_meat` 与 `everlasting_winter_heart` 虽已注册，夜晚事件功能仍是占位提示。

本批迁移 `simple_car`、`scarecrow`、`drift_bottle`、`unknow_book`；补齐车辆、滑翔器及稻草人的配方。故事正文与阶段奖励从基岩 `story.mcfunction` 提取，阅读进度保存在玩家持久数据中。此处的 ID 清单不代表所有功能都已进游戏实测。

## 上一批快照

# Current migration status

## Latest batch: three remaining independent item IDs

### Book interfaces and hunter quest

The blue scroll now opens a vanilla-styled task selection and detail screen with a completion button. The server still validates the scroll and task before granting anything. Long descriptions can be scrolled in the detail view.

The existing `hunter_book` item now opens a vanilla-styled coordinate screen. Its shared target survives world saves. Using the book at the target checks the Bedrock ±3 block range, grants 5,000–8,999 XP and five weighted rewards, then publishes a new target. The source uses `Math.random() > 0` to pick the sign, which in practice always chooses +5,000 on both axes. Java deliberately fixes this likely bug: X and Z independently choose +5,000 or -5,000, each with a ±1,000 random offset. Existing saved targets remain valid until completed; subsequent targets use the new directions.

Search of `DecIslandB/ex_items`, its TypeScript/JavaScript behavior, `DecIslandR` textures and languages, and the other local addon copies found `magic_scroll_blue` only. No red scroll identifier, behavior, or texture was found, so its Bedrock behavior remains unverified.

Registered `blood_meat`, `everlasting_winter_heart`, and `magic_scroll_blue` with their Bedrock textures. `blood_meat` also has its Bedrock crafting recipe. Right-clicking the first two items prints a specific placeholder message in chat; they are not consumed and retain their 10-second cooldown.

`magic_scroll_blue` now assigns 1–3 random Bedrock task IDs on first use, shows a clickable task list and details in chat, checks equipment, items, or player level, consumes submitted materials, grants experience and item rewards, then consumes the scroll. The source has 114 entries but repeats ID 074; the effective first-match set of 113 task definitions is preserved in `assets/decisland/scroll_tasks.json`. Tasks requiring unavailable Java items are excluded from random assignment. The nested random potion reward for task 009 is represented by five random beneficial or harmful potions with random bottle forms; its exact Bedrock potion weights are not reproduced.

Gameplay still pending: `blood_meat` requires the zombie-wave night event; `everlasting_winter_heart` requires the cold-wave night event. The only intentionally unmatched Bedrock item ID is `christmas_gift`, represented by the existing `christmas_gift_block` BlockItem.

## Previous snapshot

Bedrock has 651 distinct dec: item IDs. Java lacks 8 matching IDs. christmas_gift intentionally uses the christmas_gift_block BlockItem, so 7 independent items remain.

```text
blood_meat
christmas_gift
drift_bottle
everlasting_winter_heart
magic_scroll_blue
scarecrow
simple_car
unknow_book
```

This batch registered hook_rope, ice_hook_rope, levitation_dirt_wall, simple_glider and its required fuel paraffin_bucket. Their projectiles place rope or temporary ghost blocks, and the glider is placeable, rideable and boostable. The Bedrock glider recipe requires simple_car, which remains unregistered, so that recipe cannot yet be restored.

The ice_rope_block created by ice_hook_rope now advances through its three Bedrock stages and vanishes after approximately 35–60 seconds. Hook rope, levitation dirt wall and paraffin bucket crafting recipes are included; Bedrock has no ice hook rope recipe in this pack.

## Earlier snapshot

# 基岩版物品迁移状态

## 核对范围与判定

递归读取 `E:/MCPEAddons/Dec/DecIslandB/ex_items/**/*.json` 中
`minecraft:item.description.identifier`，按真实 ID 而非文件名比对
Java 数据生成的 `list/items.txt`。当前基岩版共有 651 个互不重复的物品 ID；
其中 18 个 `dec:` 物品 ID 不在 Java 物品注册清单中。
其中 `christmas_gift` 已决定由 `christmas_gift_block` 的方块物品替代，
所以实际待迁移的独立物品为 17 个。

这里的“未迁移”严格指 **相同 ID 的物品未注册**。已注册的物品是否完整还原
基岩版功能，需要逐项检查行为，不能由这份清单证明。

## 尚未注册的 18 个物品 ID

```text
blood_meat
christmas_gift
christmas_sock
drift_bottle
everlasting_winter_heart
ghost_dirt_wall
gingerbread_totem
golden_fence
hook_rope
ice_hook_rope
levitation_dirt_wall
magic_scroll_blue
paraffin_bucket
patterned_vase_red
scarecrow
simple_car
simple_glider
unknow_book
```

## 相关内容已存在，但物品仍缺失

- `christmas_gift` 的基岩版文件名是 `christmas_gift_block.json`，物品放置
  `christmas_gift_block`。Java 已注册 `christmas_gift_block` 方块及同名方块物品，
  但没有 `christmas_gift` 这个物品 ID。按本次迁移决定，继续直接使用
  `christmas_gift_block` 对应的 `BlockItem`，不再新增独立物品。
- `golden_fence` 是独立物品；基岩版脚本用它放置
  `golden_fence_block`。Java 已有 `golden_fence_block` 方块及同名方块物品，
  但没有 `golden_fence` 物品 ID。
- `simple_glider` 在 Java 中已有同名实体及生成蛋，尚无同名放置物品。
- `patterned_vase_red` 在基岩版脚本中对应 `patterned_vase_red_block`，
  Java 的物品、方块清单中均无对应 ID。
- `scarecrow` 和 `simple_car` 的基岩版物品通过 `entity_placer` 放置实体；
  Java 清单中无这两个物品 ID。

`fire_heart` 和 `tear_from_dream` 已注册于 Java `Accessory.kt`，
不应继续列为未迁移。`bamboo_yataghan` 也已在 Java 物品清单中。

本批迁移新增 `energy_totem`、`fire_totem`、`ocean_totem`、
`red_bag`、`magic_mask_bag`。前三者按基岩版的持有位置、触发周期与
魔力条件实现；后两者按原奖励表抽取物品。
