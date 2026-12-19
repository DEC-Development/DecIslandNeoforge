import json, re
from pathlib import Path

root = Path('E:/MCPEAddons/Dec/DecIslandB')
script = (root/'scripts/out/dec/server/data/Task.js').read_text(encoding='utf-8')
lang = {}
for line in Path('src/main/resources/bedrock_lang/zh_CN.lang').read_text(encoding='utf-8').splitlines():
    if '=' in line:
        k, v = line.split('=', 1)
        lang[k] = v

out = []
seen_ids = set()
for tid, xp, body in re.findall(r'new DecTask\("(\d+)",\s*(\d+),\s*\[(.*?)\]\s*\)', script, re.S):
    # taskUiChoose uses findIndex, so the first definition wins for duplicate IDs.
    if tid in seen_ids: continue
    seen_ids.add(tid)
    req = []
    for spec in re.findall(r'hasitem=\{([^}]*)\}', body):
        fields = dict(s.split('=', 1) for s in spec.split(','))
        item = fields['item']
        if ':' not in item: item = 'minecraft:' + {'yellow_flower': 'dandelion'}.get(item, item)
        if item.startswith('dec:'): item = 'decisland:' + item[4:]
        req.append({'item': item, 'count': int(fields.get('quantity', '1').split('..')[0]), 'slot': fields.get('location', '')})
    cost = []
    for item, count in re.findall(r'clear @s ([\w:]+) 0 (\d+)', body):
        if ':' not in item: item = 'minecraft:' + {'yellow_flower': 'dandelion'}.get(item, item)
        if item.startswith('dec:'): item = 'decisland:' + item[4:]
        cost.append({'item': item, 'count': int(count)})
    reward = []
    loot = root/f'loot_tables/tasks/{tid}.json'
    if loot.exists():
        def collect(data):
            for pool in data.get('pools', []):
                for entry in pool.get('entries', []):
                    if entry.get('type') == 'item':
                        item = entry['name']
                        if item.startswith('dec:'): item = 'decisland:' + item[4:]
                        reward.append({'item': item, 'count': next((int(f['count']) for f in entry.get('functions',[]) if f.get('function') == 'set_count' and isinstance(f.get('count'),int)),1)})
                    elif 'pools' in entry: collect(entry)
        collect(json.loads(loot.read_text(encoding='utf-8')))
    prefix = f'text.dec:task_{tid}_'
    out.append({'id': tid, 'xp': int(xp), 'title': lang.get(prefix+'title.name', tid), 'body': lang.get(prefix+'body.name',''), 'complete': lang.get(prefix+'complete.name','任务完成！'), 'requirements':req, 'cost':cost, 'reward':reward, 'minLevel':40 if '[lm=40]' in body else 0})
path = Path('src/main/resources/assets/decisland/scroll_tasks.json')
path.write_text(json.dumps(out, ensure_ascii=False, indent=2), encoding='utf-8')
print(f'Wrote {len(out)} tasks to {path}')
