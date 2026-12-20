"""Compare Bedrock block identifiers with the generated Java registry list."""

import argparse
import json
import re
from pathlib import Path

project = Path(__file__).resolve().parents[1]
parser = argparse.ArgumentParser()
parser.add_argument('--behavior-pack', type=Path, required=True)
args = parser.parse_args()
bedrock = {}
for path in (args.behavior_pack / 'ex_blocks').rglob('*.json'):
    try:
        source = path.read_text(encoding='utf-8')
        source = re.sub(r'(?m)//.*$', '', source)
        block = json.loads(source)['minecraft:block']
    except (ValueError, KeyError) as exc:
        print(f'Cannot parse {path}: {exc}')
        continue
    identifier = block['description']['identifier']
    bedrock[identifier.split(':', 1)[-1]] = (path, block)

registered = set((project / 'list/blocks.txt').read_text(encoding='utf-8').splitlines())
missing = sorted(set(bedrock) - registered)
aliases = {name: name.removesuffix('_crop') for name in missing if name.endswith('_crop') and name.removesuffix('_crop') in registered}
print(f'Bedrock definitions: {len(bedrock)}; Java registered: {len(registered)}; missing exact IDs: {len(missing)}; plant aliases: {len(aliases)}')
for name in missing:
    path, block = bedrock[name]
    components = block.get('components', {})
    states = block.get('description', {}).get('states', {})
    category = 'ALIAS ' + aliases[name] if name in aliases else 'MISSING'
    print(f'{category} {name} | {path.name} | states={list(states)} | components={list(components)}')

print('\nRegistered blocks with Bedrock states or custom components:')
for name in sorted(set(bedrock) & registered):
    path, block = bedrock[name]
    states = block.get('description', {}).get('states', {})
    components = block.get('components', {})
    custom = [key for key in components if key.startswith('dec:')]
    if states or custom:
        print(f'CHECK {name} | states={list(states)} | custom={custom}')

print('\nRegistered blocks requiring behavior review:')
for name in sorted(set(bedrock) & registered):
    _, block = bedrock[name]
    source = json.dumps(block, ensure_ascii=False)
    features = [feature for feature in ('minecraft:on_interact', 'minecraft:on_step_on', 'minecraft:ticking', 'minecraft:random_ticking', 'minecraft:on_player_destroyed') if feature in source]
    if features:
        print(f'BEHAVIOR {name} | {", ".join(features)}')
