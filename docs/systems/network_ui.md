# 网络、界面与任务系统

## Payload 路径

`Networking.registerPayloads` 注册各 `CustomPacketPayload` 的 `TYPE`、`STREAM_CODEC` 和客户端处理函数。`ClientPayloadHandler` 在客户端线程处理魔力同步、后坐力、粒子发射器以及书本界面等消息。新增客户端效果时先定义 Payload 和编码，再注册处理器；实际世界修改和奖励判断仍应在服务端完成。

## 书本界面

`BookScreenPayload` 传送界面种类、任务 ID 列表或目标坐标和状态。`BookInteractionScreen` 使用原版 `Screen` 与 `Button` 绘制蓝魔法卷轴任务列表、详情页和猎人之书坐标页。按钮发送命令；命令处理器会再次检查玩家持有的物品和任务条件。不要只在客户端判断完成，以免伪造界面操作获得奖励。

`BlueMagicScrollItem` 首次使用时给单张卷轴写入 1–3 个随机任务编码，`ScrollTasks` 从 `assets/decisland/scroll_tasks.json` 读取规则，检查装备、库存或等级，消耗提交材料并发放经验和奖励。标题、正文、完成提示由 `scroll_lang/{zh_cn,en_us}.json` 经语言 provider 生成，以 `task.decisland.<ID>.<title|body|complete>` 引用。任务数据由 `python tools/generate_scroll_tasks.py --behavior-pack <基岩行为包目录>` 从基岩脚本、战利品表和 `bedrock_lang` 提取；基岩源有重复 ID 074，实际只采用第一次定义。新增任务时核对可用物品、奖励表及两种语言说明。

猎人之书和蓝魔法卷轴共用 `BookInteractionScreen`，按 E 可关闭界面，界面底部显示快捷键提示。

`HunterBookItem` 的目标数据存于主世界 `SavedData`，玩家共享且随存档持久化。猎人书 UI 展示 X/Z；玩家到目标附近使用书或点击检查按钮后，由 `HunterBookTasks` 在服务器判断范围、发奖励并生成下一坐标。目标方向 X/Z 独立随机正负，距离各约 5000 格并附加 ±1000 格偏移，这是对基岩脚本几乎恒为正方向的修正。

## 注意

- 客户端界面仅显示和发请求；背包变动、经验、目标切换均在服务器完成。
- 界面文案目前直接使用中文字符串；若需完整多语言 UI，应迁入语言资源并使用 `Component.translatable`。
- 红魔法卷轴在当前基岩行为包、资源包及本地副本中未找到对应 ID、贴图或脚本；不要将蓝卷轴任务数据误认成红卷轴。
