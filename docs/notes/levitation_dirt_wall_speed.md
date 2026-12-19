# 漂浮土墙速度核对

基岩版 `DecIslandB/entities/levitation_dirt_wall.json`：`minecraft:projectile.power = 0.07`，`gravity = 0`，`inertia = 1`，`liquid_inertia = 1`，`uncertainty_base = 1`，`anchor = 2`。物品 `ex_items/levitation_dirt_wall.json` 仅配置 `minecraft:throwable.do_swing_animation`，没有额外的发射倍率。微软基岩组件文档将 `power` 定义为投出时的初速度（格/tick），`anchor = 2` 定义为发射者碰撞箱中部。`minecraft:throwable` 的 `launch_power_scale` 和 `max_launch_power` 默认均为 1。

所以静止玩家投掷时，目标初速度仍是 **0.07 格/tick，即 1.4 格/秒**。Java 的 `Gift.LEVITATION_DIRT_WALL` 已以 0.07 调用 `shootFromRotationAtBedrockSpeed`，`UtilityProjectile` 的重力和两种惯性也与基岩一致。这里没有把 0.07 当成每秒速度，或擅自提高数值。

此前 Java 在玩家眼睛附近生成投掷物，并在每 tick 移动前生成 5×5 幽灵土墙。基岩版的锚点是碰撞箱中部，脚本根据已存在投掷物的位置生成墙。现已改为从碰撞箱中部发射，并在该 tick 投掷物移动后生成墙，以避免刚生成的墙先占据投掷物前方。幽灵土的实体寿命仍是 10 秒，无重力。

参考文档：

- `https://learn.microsoft.com/en-us/minecraft/creator/reference/content/entityreference/examples/entitycomponents/minecraftcomponent_projectile?view=minecraft-bedrock-stable`
- `https://learn.microsoft.com/en-us/minecraft/creator/reference/content/itemreference/examples/itemcomponents/minecraft_throwable?view=minecraft-bedrock-stable`
