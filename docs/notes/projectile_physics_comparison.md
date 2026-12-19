# 基岩版与 Java 版投射物参数对照

本文记录当前已迁移投射物的运行参数核对方式。基岩版来源为
`E:/MCPEAddons/Dec/DecIslandB/entities`、`ex_items` 和物品事件脚本；Java
版来源为 `src/main/java/com/dec/decisland`。

## 参数如何对应

Bedrock 的 `shootProj({ speed })` 直接使用 `speed` 作为发射速度模长。
物品事件 `shoot` 的目标速度为：

```text
bedrockSpeed = launch_power × minecraft:projectile.power
```

Java 的 `shootFromRotation(..., power, inaccuracy)` 先按 `power` 生成方向，
再将随机偏移加入方向向量；带随机偏移时，结果向量模长不一定仍为 `power`。
项目现在通过 `shootFromRotationAtBedrockSpeed` 保留随机方向，再把向量归一
到目标模长，所以 Java 实体刚生成时的速度模长与 Bedrock 相同。

两边的随机偏移参数都采用投射物组件的 `uncertainty_base`（以及事件计算后
的 uncertainty）数值；Java 仅将其传给 `inaccuracy`，不把它当作速度。
随机偏移改变方向分布，不改变校准后的速度模长。

重力直接对应 `gravity`。空气和水中每 tick 的速度乘数分别对应
`inertia` 与 `liquid_inertia`，包括大于 1 的值：Bedrock 的 `1.1` 表示每
tick 乘以 1.1，不能转换成 Java 默认的 0.99 摩擦系数。Java 的
`CustomInertiaProjectile` 已按此规则补偿原版投射物循环。

## 当前已迁移投射物

| 投射物 | Bedrock 实际速度 | Java 发射参数 | 重力 | 空气/水惯性 | 随机偏移 |
|---|---:|---:|---:|---:|---:|
| bomber / fake_fireball | 3.0 | 3.0 | 0.00 | 1.0 / 1.0 | 5 |
| dragon_fireball_by_player | 1.3 | 1.3 | 0.00 | 1.0 / 1.0 | 10 |
| ghost_summoner / friendly_little_soul | 1.0 | 1.0 | 由召唤物生成，不是投射物 | — | — |
| grapeshot 精准弹 | 1.9 | 1.9 | 0.00 | 1.0 / 1.0 | 3 |
| grapeshot 不精准弹 | 1.8 | 1.8 | 0.00 | 1.0 / 1.0 | 40 |
| leaves_knife | 1.9 | 1.9 | 0.03 | 1.1 / 1.1 | 10 |
| levitation_cloud | 0.75 | 0.75 | 0.00 | 1.0 / 1.0 | 15 |
| poison_bag / poison_powder | 0.9 | 0.9 | 0.10 | 1.01 / 1.01 | 20 |
| soul_fireball | 1.3 | 1.3 | 0.00 | 1.0 / 1.0 | 15 |
| catapult 普通石子/爆炸弹 | 0.9 | 0.9 | 0.02 | 1.1 / 0.95 | 2.6 |
| blizzard_energy（绝对零度、暴雪法杖） | 0.05 | 0.05 | 0.00 | 1.3 / 1.0 | 30 |

`catapult` 的 `power = 2.1` 不参与其脚本 `shootProj({ speed: 0.9 })` 的发射
速度计算；`fake_fireball` 同理，脚本速度 3.0 优先于实体定义中的
`power = 1.6`。

`blizzard_energy` 的物品事件 `launch_power = 1`、实体 `power = 0.05`，
所以实际初速度是 `0.05`。此前 Java 将 `30` 当作速度、`0.02` 当作
随机偏移，导致投射物一 tick 飞出视野；现使用 `30` 作为随机偏移并将
最终速度模长校准到 `0.05`。
