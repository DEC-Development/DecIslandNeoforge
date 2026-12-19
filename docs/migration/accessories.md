# 基岩版饰品迁移记录

本次按基岩版 `DecClient.ts` 的冷却逻辑恢复饰品效果。基岩版每 4 tick
减少一次指定冷却类别的剩余时间；Java 版继续使用同等的每 4 tick 固定
tick 减少量，并扩展了装备位置和多分类配置。

## 已恢复的副手饰品

| 饰品 | 类别 | 每 4 tick 减少 |
|---|---|---:|
| diamond_ring | 投掷物 | 3 |
| emerald_ring | 投掷物 | 4 |
| gold_ring | 投掷物 | 4 |
| heart_ring | 投掷物 | 5 |
| natural_ring | 投掷物 | 3 |
| dust_ring | 投掷物 | 7 |
| fire_ring | 投掷物 | 6 |
| ender_ring | 投掷物 | 7 |
| herb_bag | 魔法书 | 4 |
| shadow_feather | 魔法书 | 7 |
| stones_bag | 弹弓 | 5 |
| archer_stones_bag | 弹弓 | 13 |
| bullet_bag | 枪械 | 2 |
| archer_bullet_bag | 枪械 | 9 |
| hunter_bullet_bag | 枪械 | 3 |
| pirate_bullet_bag | 枪械 | 3 |
| lava_bullet_bag | 枪械 | 7 |
| blood_bullet_bag | 枪械 | 4 |
| magic_surge_core | 法杖 | 4 |
| alchemic_stone | 法杖 | 3 |
| tear_from_dream | 法杖 | 8 |
| time_compass | 法杖 | 6 |
| fire_heart | 竹刀类 | 6 |

## 已恢复的头部饰品

- `blue_gem_hat`：法杖 1、魔法书 2
- `red_gem_hat`：法杖 2、魔法书 2
- `archer_hat`：枪械 2

头部效果只检查头部装备栏；副手饰品只检查副手，不会因放在主手而生效。
同一类别仍取当前可用的最大加速效果，不叠加多个饰品。

## 戒指触发效果

四种戒指原有的概率触发效果继续保留，并统一限制为副手戒指：金戒指、
钻石戒指、绿宝石戒指和生命之戒分别对应基岩版的概率、触发冷却、投射物
数量和耐久消耗逻辑。
