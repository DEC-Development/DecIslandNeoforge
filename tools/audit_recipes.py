import json
import argparse
from collections import Counter
from pathlib import Path

root = Path(__file__).resolve().parents[1]
parser = argparse.ArgumentParser()
parser.add_argument('--behavior-pack', type=Path, required=True)
args = parser.parse_args()
bedrock = args.behavior_pack / 'recipes'
java = list((root/'src/main/resources/data/decisland/recipe').rglob('*.json')) + list((root/'src/generated/resources/data/decisland/recipe').rglob('*.json'))
all_ids = {p.stem for p in java}
old = {p.stem:p for p in java if 'bedrock' not in p.parts}
brewing_ids = {'brew_shell', 'brew_snailfish', 'brew_spiral_shell', 'brew_steel_ingot'}
types = Counter()
missing = []
for p in bedrock.rglob('*.json'):
    try: data = json.loads(p.read_text(encoding='utf-8'))
    except Exception as e: print('PARSE', p.name, e); continue
    typ = next((k for k in data if k.startswith('minecraft:recipe_')), 'unknown')
    types[typ] += 1
    rid = data[typ].get('description',{}).get('identifier',p.stem).split(':')[-1] if typ != 'unknown' else p.stem
    if rid not in all_ids and rid.lower() not in all_ids and rid not in brewing_ids: missing.append((p.name,typ,rid))
    if rid in old:
        current = json.loads(old[rid].read_text(encoding='utf-8'))
        bedrock_result = data[typ].get('result', data[typ].get('output'))
        if isinstance(bedrock_result, list): bedrock_result = bedrock_result[0]
        if isinstance(bedrock_result, dict): bedrock_result = bedrock_result.get('item')
        if bedrock_result and bedrock_result.startswith('dec:'): bedrock_result = 'decisland:' + bedrock_result[4:]
        java_result = current.get('result', {})
        if isinstance(java_result, dict): java_result = java_result.get('id') or java_result.get('item')
        if bedrock_result != java_result: print('RESULT_DIFF',rid,bedrock_result,java_result)
        if typ == 'minecraft:recipe_shaped':
            if current.get('type') != 'minecraft:crafting_shaped' or current.get('pattern') != data[typ].get('pattern'):
                print('PATTERN_DIFF', rid, current.get('pattern'), data[typ].get('pattern'))
        if typ == 'minecraft:recipe_furnace' and current.get('type') not in ('minecraft:smelting','minecraft:blasting','minecraft:smoking','minecraft:campfire_cooking'):
            print('TYPE_DIFF', rid, current.get('type'))
print('bedrock',sum(types.values()),'java recipe files',len(java),'unported',len(missing),'types',types)
for x in missing: print(*x,sep=' | ')
