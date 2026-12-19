# 粒子与特效系统

## 基岩粒子链路

资源入口是 `src/main/resources/assets/decisland/particles/bedrock_manifest.txt`。`ModParticles` 从清单加载基岩 particle JSON，解析定义并建立 ID 与贴图列表；`particles/bedrock/` 中的定义和 Molang 解析代码支持发射器、生命周期、速率、形状、速度、动态运动、碰撞、贴图 UV 与颜色等字段。

客户端的 `BedrockEmitterManager.spawnAt` 根据 ID 找到定义和 sprite，维护发射器实例；每 tick 创建 `BedrockBillboardParticle`。粒子使用 Minecraft 的粒子图集。服务器端需要向客户端发送 `SpawnBedrockEmitterPayload`，可调用 `Networking.sendBedrockEmitter`、`sendBedrockEmitterToTracking` 或 `sendBedrockEmitterToNearby`。客户端 `ClientPayloadHandler` 收包后才真正创建发射器。

部分效果用原生 NeoForge 粒子实现，见 `particles/custom/` 和 `ModParticles` 中的工厂注册；这类粒子同样需要对应资源与客户端工厂。`blood_mare` 等特效同时使用多个粒子，不应只核对一张贴图或单个发射器。

## 新特效接入检查

1. 放入基岩 particle JSON 和所需纹理，将粒子文件列入 `bedrock_manifest.txt`，核对粒子 `identifier`。
2. 在实际技能触发处确定服务器或客户端发射，以及需要同步给谁。
3. 核对首次发射、持续 tick、Molang 变量、碰撞和消失时机；粒子 JSON 存在不代表游戏中已触发。
4. 使用游戏内技能验证。若只有首次不显示，优先查发射器生命周期与第一帧发射顺序。

参见[血魔粒子修复记录](../notes/blood_mare_particles.md)。
