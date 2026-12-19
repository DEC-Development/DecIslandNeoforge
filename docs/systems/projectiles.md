# 投射物与物理系统

## 发射入口

`BedrockConfiguredProjectileItem` 是多个投射物物品的通用入口。每次使用时求值 `Shot` 列表，因此能按弹药或状态决定多发数量、实体工厂、`power` 和 `inaccuracy`；它也处理冷却、消耗物品或弹药、耐久、音效和饰品成功使用回调。专用武器仍可有自己的 Item 类，不应为了套通用入口丢失基岩事件顺序。

发射调用 `shootFromRotationAtBedrockSpeed`：先按原版 `shootFromRotation` 得到方向和随机偏移，再把速度向量长度归一到基岩配置的 `speed`。Java 原版发射通常还叠加射手速度，二者的实际初速度计算不同；这里统一以基岩发射速度长度为准。详细核对与惯性、水中惯性见[历史物理对照](../notes/projectile_physics_comparison.md)。

## 飞行与命中

`entity/projectile/` 保存投射物行为。`CustomInertiaProjectile` 提供空气和水中的惯性接口；`BedrockSpecialProjectile` 用 Profile 表处理多种基岩弹体，包含重力、惯性、反弹、引信、命中特效和渲染物品等。特例仍有专用类，例如 `UtilityProjectile`、`FrozenBallProjectile`，并由 `ModEntities` 注册实体类型。

迁移一个新弹体时，依次核对基岩物品的发射参数、实体 JSON 中的 `minecraft:projectile` / `physics`、component group、计时、命中事件和资源包客户端实体定义。`power`、不确定性、重力、空气/水中惯性、命中方块/实体、最大距离和移除条件都应单独记录。原版碰撞和基岩碰撞不总一致，遇到穿墙、粘地或伤害反弹要明确专门实现。

## 快速定位

- 物品发射：`item/custom/BedrockConfiguredProjectileItem.kt`
- 速度换算：`entity/projectile/BedrockProjectileLaunch.kt`
- 飞行基类与 Profile：`entity/projectile/CustomInertiaProjectile.kt`、`BedrockSpecialProjectile.kt`
- 弹体注册：`entity/ModEntities.kt`
- 渲染：`client/renderer/BedrockProjectileRenderer.kt`、`BedrockSpriteProjectileRenderer.kt`

批次行为记录在[投射物迁移记录](../migration/projectiles_bomber_to_soul_fireball.md)。这些记录描述具体物品，不代替当前代码。
