# 方块逐项测试清单

测试方法：在生存模式中逐项勾选；每项检查外观、光照、碰撞、音效、正确工具、掉落及存档重进后的状态。需要实体的条目先检查方块侧，等对应实体完成后再检查召唤结果。

实现说明：清单列的是**待实机验证的预期**，复选框不代表已通过。笼子的限制和粒子已接入 Java 侧，但触发范围和白名单仍需与基岩实机比对，见 [方块核对](../migration/block_audit.md)。

基岩定义 164 个；Java 对应 ID 164 个（其中 39 个装饰植物采用无 `_crop` 后缀的 Java ID）。

## 交互、踩踏与定时行为（49）

- [ ] `abyssal_summoner`：在 Y=41/47/53 的 12 个位置没有 `scale_block` 时，铁钥匙解锁；`dark_stone` 激活或等待 600–1200 秒；铁钥匙召唤并复位（实体依赖）
- [ ] `ash_cage`：约每 10 秒给半径 40 格内玩家区域效果；携带 `dust_ring` 豁免；观察灰烬粒子与火抗清除
- [ ] `ash_summoner`：`ash_key` 解锁，`challenge_of_ash` 激活或等待 600–1200 秒；铁钥匙召唤并复位（实体依赖）
- [ ] `bat_summoner`：`bat_bait` 激活或等待 600–1200 秒；铁钥匙在上方 15 格召唤并复位（实体依赖）
- [ ] `bizarre_chilli_crop`：骨粉催熟；成熟后右键收获、复位生长阶段，核对掉落
- [ ] `broken_dirt`：踩踏后破坏并按原掉落规则掉落
- [ ] `cave_crate`：锁定时破坏无奖励；用 `iron_key` 解锁、外观变化；解锁后破坏按洞穴箱子奖池掉落
- [ ] `corn_crop`：骨粉催熟；成熟后右键分阶段收获并核对掉落
- [ ] `crate`：锁定时破坏无奖励；用 `iron_key` 解锁、外观变化；解锁后破坏按普通箱子奖池掉落
- [ ] `deep_summoner`：`book_of_deep` 激活；铁钥匙召唤后清理周围方块、地面补绯红菌岩并复位（实体依赖）
- [ ] `dirt_ghost_block`：放置后按基岩时长消失；检查消失后的方块及掉落
- [ ] `enchanted_summoner`：`dark_pearl` 激活；铁钥匙召唤后清理上方方块并复位（实体依赖）
- [ ] `everlasting_winter_summoner`：`frozen_power` 解锁、`ice_ingot` 激活；铁钥匙召唤后在周围铺雪并复位（实体依赖）
- [ ] `experience_flower_crop`：骨粉催熟；成熟后破坏或交互时检查经验、掉落和复位
- [ ] `eye_of_nature_log`：6 格内没有木甲部件的玩家受到挖掘疲劳；核对粒子和掉落
- [ ] `flesh_block`：随机刻增长年龄；催熟交互与蔓延规则
- [ ] `flower_ghost_block`：定时消失；检查消失后的替换方块和掉落
- [ ] `flowing_block`：用 `magic_article` 逐级充能到 4；观察侧面纹理和亮度 0/2/4/6/8；满级不消耗材料
- [ ] `forest_summoner`：`nature_essence` 激活；铁钥匙召唤后清理周围方块并复位（实体依赖）
- [ ] `fritillary_crop`：骨粉催熟；成熟后右键收获、复位并核对掉落
- [ ] `frozen_cage`：约每秒作用于水平 35 格范围；穿任意一件永冬套装可豁免；观察雪粒子和区域限制
- [ ] `frozen_crate`：锁定时破坏无奖励；用 `iron_key` 解锁、外观变化；解锁后破坏按冰冻箱子奖池掉落
- [ ] `ghost_ice`：放置后约 2–4 秒消失，破坏不掉落
- [ ] `houttuynia_crop`：自然生长和骨粉催熟；成熟后核对破坏掉落
- [ ] `ice_rope_block`：定时改变状态与亮度，最终消失；检查掉落
- [ ] `item_picker`：持 `pulse_stone` 使用后将 64 格内掉落物传送到方块位置
- [ ] `lava_flower_crop`：骨粉催熟；成熟后右键收获、复位并核对掉落
- [ ] `leek_crop`：骨粉催熟；成熟后右键收获并核对复位方块和掉落
- [ ] `lightning_summoner`：主手持 `pulse_stone` 使用，消耗 1 个并切换雷雨
- [ ] `lurk_mushroom_lit`：普通蘑菇在玩家接近时点亮、离开后熄灭，点亮阶段有光，破坏掉落普通蘑菇
- [ ] `magic_letter_box`：放置后正面朝向正确；空信箱随机收到蓝卷轴；交互取出 1 张后恢复空状态
- [ ] `mine`：踩踏后生成地雷实体并移除方块（依赖实体迁移）
- [ ] `mining_machine`：持 `pulse_stone` 使用后移除指定范围内的可挖方块
- [ ] `monitor_activated`：附近玩家持续受到挖掘疲劳；破坏掉落普通监视器
- [ ] `mooli_crop`：自然生长和骨粉催熟；成熟后核对破坏掉落
- [ ] `nightmare_block`：定时消失；检查替换方块和掉落
- [ ] `nuke_block`：持打火石使用后移除方块并生成核弹实体（依赖实体迁移）
- [ ] `plain_tower_summoner`：青金石激活；`mysterious_key` 召唤后清理高 9 格空间并复位（实体依赖）
- [ ] `radiate_dirt`：踩踏后中毒 II 5 秒；玩家扣 1 魔法并重置回魔等待
- [ ] `radiate_stone`：踩踏后中毒 II 5 秒；玩家扣 1 魔法并重置回魔等待
- [ ] `radiate_stonebrick`：踩踏后中毒 II 5 秒；玩家扣 1 魔法并重置回魔等待
- [ ] `raining_summoner`：主手持 `pulse_stone` 使用，消耗 1 个并切换下雨
- [ ] `rice_crop`：自然生长和骨粉催熟；成熟后核对破坏掉落
- [ ] `soul_summoner`：`entity_soul` 激活；`soul_key` 召唤后清理八个外围柱并复位（实体依赖）
- [ ] `soybean_crop`：骨粉催熟；成熟后右键收获并核对复位方块和掉落
- [ ] `summoner`：持 `magic_chest_debris` 召唤 Chester；持辐射水晶检查另一分支（实体依赖）
- [ ] `sunny_summoner`：主手持 `pulse_stone` 使用，消耗 1 个并切换晴天
- [ ] `trellis`：种植藤蔓、自然生长、右键交互收获；检查模型与掉落
- [ ] `trellis_cover`：覆盖藤架的生长、右键交互和枯萎传播；检查模型与掉落

## 方向与方块状态（9）

- [ ] `golden_bookshelf`：从四个方向放置，检查朝向、状态模型、碰撞和破坏掉落
- [ ] `golden_bookshelf_frame`：从四个方向放置，检查朝向、状态模型、碰撞和破坏掉落
- [ ] `golden_chain`：从四个方向放置，检查朝向、状态模型、碰撞和破坏掉落
- [ ] `golden_fence_block`：从四个方向放置，检查朝向、状态模型、碰撞和破坏掉落
- [ ] `lace_block_black`：从四个方向放置，检查朝向、状态模型、碰撞和破坏掉落
- [ ] `lace_block_light_red`：从四个方向放置，检查朝向、状态模型、碰撞和破坏掉落
- [ ] `lampshade`：从四个方向放置，检查朝向、状态模型、碰撞和破坏掉落
- [ ] `patterned_vase_red_block`：从四个方向放置，检查朝向、状态模型、碰撞和破坏掉落
- [ ] `red_patterned_stonebrick`：从四个方向放置，检查朝向、状态模型、碰撞和破坏掉落

## 植物与装饰（40）

- [ ] `baby_blue_eyes_flower`（基岩 `baby_blue_eyes_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `balloon_flower`（基岩 `balloon_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `bracken_crop`：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `breeze_flower`（基岩 `breeze_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `butter_flower`（基岩 `butter_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `butterfly_pea`（基岩 `butterfly_pea_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `cloud_flower`（基岩 `cloud_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `crinum`（基岩 `crinum_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `dandelion`（基岩 `dandelion_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `deep_dandelion`（基岩 `deep_dandelion_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `depart_grass`（基岩 `depart_grass_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `desert_fan_flower`（基岩 `desert_fan_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `fan_flower`（基岩 `fan_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `frozen_mirror_flower`（基岩 `frozen_mirror_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `gold_flower`（基岩 `gold_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `hammer_flower`（基岩 `hammer_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `lamp_flower`（基岩 `lamp_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `leaves_flower`（基岩 `leaves_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `lurk_bud`（基岩 `lurk_bud_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `lurk_fruit`（基岩 `lurk_fruit_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `lurk_orchid`（基岩 `lurk_orchid_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `maple_flower`（基岩 `maple_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `mock_strawberry`（基岩 `mock_strawberry_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `mouth_flower`（基岩 `mouth_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `nether_dandelion`（基岩 `nether_dandelion_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `nether_stick_flower`（基岩 `nether_stick_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `pink_dandelion`（基岩 `pink_dandelion_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `pink_fan_flower`（基岩 `pink_fan_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `red_spider_lily`（基岩 `red_spider_lily_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `rosemary`（基岩 `rosemary_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `russet_grass`（基岩 `russet_grass_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `snow_flower`（基岩 `snow_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `snow_lotus`（基岩 `snow_lotus_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `spark_flower`（基岩 `spark_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `spell_flower`（基岩 `spell_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `star_flower`（基岩 `star_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `stick_flower`（基岩 `stick_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `thyme`（基岩 `thyme_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `wither_cone`（基岩 `wither_cone_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落
- [ ] `yellow_butterfly_flower`（基岩 `yellow_butterfly_flower_crop`）：在基岩允许的方块上放置，检查模型、支撑方块移除后的行为和掉落

## 静态方块（66）

- [ ] `amethyst_lantern`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `ancient_ice`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `ash`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `black_flower_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `blue_flower_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `blue_gem_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `blue_ice_brick_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `candy_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `chiseled_ice_brick`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `christmas_gift_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `compress_flower_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `compressed_ice`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `crimson_lamp`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `end_altar`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `end_coal_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `end_diamond_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `end_emerald_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `end_gold_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `end_iron_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `end_lapis_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `end_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `end_redstone_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `fuse`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `golden_lamp`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `ice_bookshelf`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `ice_brick_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `ice_lantern`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `ice_mixed_brick`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `lava_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `light_obsidian`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `lurk_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `lurk_end_stone`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `lurk_grass`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `lurk_log`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `lurk_mushroom`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `lurk_spring`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `monitor`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `nether_coal_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `nether_diamond_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `nether_emerald_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `nether_iron_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `nether_lapis_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `nether_redstone_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `pink_flower_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `purpur_summoner`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `red_flower_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `red_gem_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `red_lantern`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `red_stonebrick`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `rotten_flesh_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `scale_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `small_stone_block_entity`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `smooth_amethyst_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `snow_brick_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `solidified_lava_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `soul_soil_diamond_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `steel_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `stone_heap`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `stone_road`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `stream_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `sweet_berries_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `thin_rope_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `uranium_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `uranium_ore`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `white_flower_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
- [ ] `yellow_flower_block`：放置后检查外观、亮度、碰撞、合适工具与破坏掉落
