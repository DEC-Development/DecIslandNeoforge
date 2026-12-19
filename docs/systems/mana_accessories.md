# 魔力与饰品系统

## 魔力数据与恢复

`ModAttachments` 保存玩家当前/最大魔力、恢复等级、`MANA_RECKON`、`MAGIC_GAP` 和前一 tick 魔力。`ManaSystem` 在登录、重生时初始化同步，在服务端 `PlayerTickEvent.Post` 中恢复魔力，并通过 `ManaSyncPayload` 更新客户端显示。基础恢复等待 `WAIT_TICK = 60`；后续间隔还取决于恢复等级和连续恢复计数。

主动技能消耗魔力应调用 `ManaManager.reduceMana`。该方法扣除魔力、同步客户端，并在确实扣除时把 `MANA_RECKON` 清零、`MAGIC_GAP` 重置为 `WAIT_TICK`。不要绕过管理器只写附件，否则可能出现扣魔力后立刻恢复的问题。补魔力可用 `addMana`；只有明确允许越过上限时才用 `addManaIgnoringMax`。

## 饰品冷却

`Accessory.kt` 注册饰品；`CustomItemProperties.CooldownBonus` 描述作用的武器类别、每 4 tick 额外减少的冷却 tick 数和佩戴槽位。`AccessoryCombatEffects` 按物品标签判定枪、弹弓、魔法书、法杖、太刀和投掷武器类别，按 tick 缩短当前冷却。它还处理某些饰品在武器成功使用后的概率触发、独立冷却与耐久消耗。`HeldTotemEffects` 实现手持图腾的周期效果。

迁移饰品时按基岩版的佩戴位置、触发频率、类别、耐久和魔力门槛核对。若新增武器类别标签或主动技能，检查 `AccessoryCombatEffects.getCooldownCategory` 和成功使用回调，否则饰品可能看似已注册却不作用于新武器。

具体饰品的基岩行为与当前映射见[饰品迁移记录](../migration/accessories.md)。
