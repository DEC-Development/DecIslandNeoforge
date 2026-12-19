# 物品迁移状态

本页只记录当前可核对的结论。旧批次的过程与过期名单存于[历史快照](archive/item_status_history.md)。

## ID 注册覆盖

以 `E:/MCPEAddons/Dec/DecIslandB/ex_items/**/*.json` 的 `minecraft:item.description.identifier` 去重后，与 Java 数据生成的 `list/items.txt` 比对：基岩版有 **651** 个 `dec:` 物品 ID；唯一没有同名 Java 注册 ID 的是 `christmas_gift`。项目此前决定直接使用 `christmas_gift_block` 的 BlockItem，因此**尚未注册的独立物品为 0 件**。

这项统计只证明物品 ID 存在，不证明 `on_use`、弹体、粒子、方块交互、配方或奖励已经完整迁移。每次修改注册后应重新运行 `runData` 并重新计算差集。

## 明确未完成的功能

| 物品 | 当前 Java 状态 | 基岩版需要的系统 |
| --- | --- | --- |
| `blood_meat` | 已注册，有贴图和配方；使用时显示待实现提示 | 夜晚僵尸潮事件和怪物波次 |
| `everlasting_winter_heart` | 已注册，有贴图；使用时显示待实现提示 | 夜晚寒潮事件和怪物波次 |

蓝魔法卷轴和猎人之书已有界面与服务端任务流程，见[网络、界面与任务](../systems/network_ui.md)。其他物品若要判断功能完成度，需要逐件对照基岩行为包；不要从本页推断它们已全部还原。红魔法卷轴在当前基岩包中未找到对应 ID、贴图或脚本，暂不计入迁移清单。
