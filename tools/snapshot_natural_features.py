"""Snapshot Bedrock ore and decorative-plant generation rules for Java datagen.

Usage: python tools/snapshot_natural_features.py --behavior-pack E:/MCPEAddons/Dec/DecIslandB
"""
import argparse
import json
import re
from pathlib import Path


def read_json(path: Path):
    # Bedrock source contains whole-line comments (notably uranium ore).
    text = re.sub(r"(?m)^\s*//.*$", "", path.read_text(encoding="utf-8"))
    return json.loads(text)


def positive_tags(value):
    if isinstance(value, list):
        return sorted({tag for part in value for tag in positive_tags(part)})
    if not isinstance(value, dict):
        return []
    if value.get("test") == "has_biome_tag" and value.get("operator", "==") == "==":
        return [value["value"]]
    return sorted({tag for key in ("all_of", "any_of") for part in value.get(key, []) for tag in positive_tags(part)})


def negative_tags(value):
    if isinstance(value, list):
        return sorted({tag for part in value for tag in negative_tags(part)})
    if not isinstance(value, dict):
        return []
    if value.get("test") == "has_biome_tag" and value.get("operator") == "!=":
        return [value["value"]]
    return sorted({tag for key in ("all_of", "any_of") for part in value.get(key, []) for tag in negative_tags(part)})


def snapshot(pack: Path):
    result = {"ore": [], "plant": [], "decoration": []}
    structure_rules = []
    for path in sorted((pack / "feature_rules").glob("*.json")):
        rule = read_json(path)["minecraft:feature_rules"]
        feature_id = rule["description"]["places_feature"].split(":", 1)[1]
        feature = read_json(pack / "features" / f"{feature_id}.json")
        if "minecraft:structure_template_feature" in feature:
            structure_rules.append(feature_id)
            continue
        if "minecraft:weighted_random_feature" in feature:
            choices = feature["minecraft:weighted_random_feature"]["features"]
            if all(choice[0].endswith("_mcstructure") for choice in choices):
                structure_rules.append(feature_id)
                continue
            raise ValueError(f"Unexpected non-structure weighted feature: {feature_id}")
        distribution = rule["distribution"]
        entry = {
            "id": feature_id,
            "biome_tags": positive_tags(rule["conditions"]["minecraft:biome_filter"]),
            "excluded_biome_tags": negative_tags(rule["conditions"]["minecraft:biome_filter"]),
            "iterations": distribution["iterations"],
            "pass": rule["conditions"]["placement_pass"],
        }
        if "minecraft:scatter_feature" in feature:
            scatter = feature["minecraft:scatter_feature"]
            entry["inner_iterations"] = scatter["iterations"]
            entry["inner_scatter_chance"] = scatter.get("scatter_chance", 100)
            inner_id = scatter["places_feature"].split(":", 1)[1]
            feature = read_json(pack / "features" / f"{inner_id}.json")
        if "minecraft:ore_feature" in feature:
            ore = feature["minecraft:ore_feature"]
            entry.update(size=ore["count"], height=distribution["y"]["extent"], targets=[
                {"block": target["places_block"], "replace": target["may_replace"]}
                for target in ore["replace_rules"]
            ])
            result["ore"].append(entry)
        elif "minecraft:single_block_feature" in feature or "minecraft:multiface_feature" in feature:
            multi = "minecraft:multiface_feature" in feature
            plant = feature["minecraft:multiface_feature" if multi else "minecraft:single_block_feature"]
            entry.update(
                kind="multiface" if multi else "single",
                block=plant["places_block"],
                scatter_chance=distribution.get("scatter_chance", 100),
                replace=plant.get("may_replace", ["minecraft:air"]),
                attach=plant.get("can_place_on", []) if multi else plant.get("may_attach_to", {}).get("bottom", []),
                height=distribution["y"].get("extent", []) if isinstance(distribution["y"], dict) else [],
            )
            result["plant" if path.stem.endswith("_crop_feature_rule") else "decoration"].append(entry)
        else:
            raise ValueError(f"Unexpected feature type: {feature_id}")
    if (len(result["ore"]), len(result["plant"]), len(result["decoration"]), len(structure_rules)) != (19, 36, 4, 8):
        raise ValueError(f"Unexpected rule count: {len(result['ore'])} ore, {len(result['plant'])} plants, {len(result['decoration'])} decorations, {len(structure_rules)} structures")
    return result


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--behavior-pack", required=True, type=Path)
    args = parser.parse_args()
    root = Path(__file__).resolve().parents[1]
    target = root / "src/main/resources/assets/decisland/natural_feature_rules.json"
    target.write_text(json.dumps(snapshot(args.behavior_pack), ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    print(target)


if __name__ == "__main__":
    main()
