# 血魔太刀粒子核对

基岩版 `functions/item/blood_mare.mcfunction` 和
`blood_mare_low_health.mcfunction` 在技能触发时都执行两条粒子命令：

- `dec:blood_mare_particle`：刀光，10 帧、16×160 贴图。
- `dec:blood_spore_sweep_particle`：半径 2 的圆盘上瞬发 20 个血孢子，
  每个粒子初速度 5 格/秒、寿命 1 秒。

Java `BloodMare` 的右键技能、四次攻击触发和低血量触发统一调用
`useSpawnParticle`；该方法现在同时发送这两种基岩版发射器，并提供
使用原贴图的客户端粒子路径。此前只发送刀光，因此血孢子效果缺失。

已通过 `compileKotlin` 与 `runData --offline`；实际显示效果仍需游戏内核对。
