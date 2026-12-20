"""Build a manual in-game checklist from the Bedrock worldgen snapshot."""
import json
from pathlib import Path


def main():
    root = Path(__file__).resolve().parents[1]
    rules = json.loads((root / "src/main/resources/assets/decisland/natural_feature_rules.json").read_text(encoding="utf-8"))
    registered = set((root / "list/blocks.txt").read_text(encoding="utf-8").splitlines())
    lines = [
        "# 自然生成实机测试清单", "",
        "请用**全新世界**逐项检查。建议先用 `/locate biome` 找到目标群系，再统计多个新区块。单个区块没有低概率植物不能判失败。勾选表示已在游戏中验证；`runData` 成功不等于已实测。", "",
        "## 矿石（19）", "",
    ]
    for item in rules["ore"]:
        targets = "、".join(t["block"].replace("dec:", "decisland:") for t in item["targets"])
        low, high = item["height"]
        tags = "、".join(item["biome_tags"])
        lines.append(f"- [ ] `{item['id']}`：在 `{tags}` 对应群系的新区块中，于 Y={low}～{high} 查找 {targets}；核对矿脉大小约 {item['size']}、替换方块和每区块尝试次数 {item['iterations']}。")
    lines.extend(["", "## 装饰植物（36）", ""])
    for item in rules["plant"]:
        bedrock = item["block"].split(":", 1)[1]
        java = bedrock if bedrock in registered else bedrock.removesuffix("_crop")
        tags = "、".join(item["biome_tags"])
        height = f"地下或下界 Y={item['height'][0]}～{item['height'][1]}" if item["height"] and isinstance(item["height"][0], int) else "地表"
        lines.append(f"- [ ] `{java}`（基岩 `{bedrock}`）：在 `{tags}` 对应群系的新区块检查{height}生成；核对支撑方块、空气替换和生存状态。")
    lines.extend(["", "## 地表装饰与箱子（4）", ""])
    for item in rules["decoration"]:
        bedrock = item["block"].split(":", 1)[1]
        tags = "、".join(item["biome_tags"]) if item["biome_tags"] else "非海滩、海洋、河流的主世界陆地"
        if "crate" in bedrock:
            lines.append(f"- [ ] `{bedrock}`：在 `{tags}` 的新区块按 8×8 区块区域检查；每区域最多一个候选区块，核对实际生成、地面支撑与外观。箱子应保持锁定，使用铁钥匙解锁后核对奖励。")
        else:
            lines.append(f"- [ ] `{bedrock}`：在 `{tags}` 的新区块检查生成；每区块应至多 1 个，核对地面支撑、生成概率及外观。")
    lines.extend(["", "## 特殊对照", "",
        "- [ ] 下界钻石与绿宝石矿：每区块仅约一半概率尝试生成。",
        "- [ ] 主世界铀矿：只替换石头，不替换深板岩。",
        "- [ ] `fan_flower`、`leaves_flower`：检查繁茂洞穴高度与地面支撑。",
        "- [ ] `gold_flower`、`nether_dandelion`、`nether_stick_flower`：检查绯红森林生长环境。",
        "- [ ] `houttuynia_crop`：比较稀有度及小片聚集外观；当前 Java 折算概率，聚集形状可能不同。", ""])
    path = root / "docs/test/natural_features.md"
    path.write_text("\n".join(lines), encoding="utf-8")
    print(path, len(rules["ore"]) + len(rules["plant"]) + len(rules["decoration"]))


if __name__ == "__main__":
    main()
