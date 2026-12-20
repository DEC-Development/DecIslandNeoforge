"""Check generated natural features against the checked-in Bedrock snapshot."""
import json
import math
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "src/main/resources/assets/decisland/natural_feature_rules.json"
DATA = ROOT / "src/generated/resources/data/decisland"


def main():
    rules = json.loads(SOURCE.read_text(encoding="utf-8"))
    assert (len(rules["ore"]), len(rules["plant"]), len(rules["decoration"])) == (19, 36, 4)
    for category in ("ore", "plant", "decoration"):
        for rule in rules[category]:
            name = rule["id"]
            configured = json.loads((DATA / f"worldgen/configured_feature/{name}.json").read_text(encoding="utf-8"))
            placed = json.loads((DATA / f"worldgen/placed_feature/{name}.json").read_text(encoding="utf-8"))
            modifier = json.loads((DATA / f"neoforge/biome_modifier/{name}_generation.json").read_text(encoding="utf-8"))
            assert placed["feature"] == modifier["features"] == f"decisland:{name}"
            assert configured["type"] == ("minecraft:ore" if category == "ore" else "minecraft:simple_block")
            if category == "decoration":
                expected_biomes = {
                    "crate_feature": "#c:is_plains",
                    "frozen_crate_feature": "#c:is_snowy",
                    "small_stone_feature": "#decisland:surface_land",
                    "stone_heap_feature": "#decisland:surface_land",
                }
                assert modifier["biomes"] == expected_biomes[name], name
                if name.endswith("crate_feature"):
                    assert any(p["type"] == "decisland:grid_cell" for p in placed["placement"]), name
                    assert any(p["type"] == "minecraft:in_square" for p in placed["placement"]), name
                    assert placed["placement"][0]["count"] == 1, name
                    continue
                assert not any(p["type"] == "minecraft:in_square" for p in placed["placement"]), name
                count = placed["placement"][0]["count"]
                distribution = count["distribution"] if isinstance(count, dict) else [{"data": count, "weight": 1}]
                assert {entry["data"] for entry in distribution} <= {0, 1}, name
                observed = sum(entry["weight"] for entry in distribution if entry["data"] == 1) / sum(entry["weight"] for entry in distribution)
                expected = 1 - math.pow(1 - rule["scatter_chance"] / 100, rule["iterations"])
                assert abs(observed - expected) < 0.00001, (name, observed, expected)
            if category == "ore":
                assert configured["config"]["size"] == rule["size"]
                actual = {t["state"]["Name"] for t in configured["config"]["targets"]}
                expected = {"decisland:" + t["block"].split(":", 1)[1] for t in rule["targets"]}
                assert actual == expected, name
            else:
                registered = set((ROOT / "list/blocks.txt").read_text(encoding="utf-8").splitlines())
                bedrock = rule["block"].split(":", 1)[1]
                java = bedrock if bedrock in registered else bedrock.removesuffix("_crop")
                assert java in registered and configured["config"]["to_place"]["state"]["Name"] == f"decisland:{java}", name
    assert len(list((DATA / "worldgen/configured_feature").glob("*.json"))) >= 59
    assert len(list((DATA / "worldgen/placed_feature").glob("*.json"))) >= 59
    surface_land = json.loads((DATA / "tags/worldgen/biome/surface_land.json").read_text(encoding="utf-8"))["values"]
    assert "minecraft:plains" in surface_land and "minecraft:beach" not in surface_land and "minecraft:ocean" not in surface_land
    print("Natural features: 19 ore + 36 plants + 4 decorations = 59 non-structure rules; generated resources present")


if __name__ == "__main__":
    main()
