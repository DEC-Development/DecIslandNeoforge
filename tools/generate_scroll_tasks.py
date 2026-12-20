import argparse
import json, re
from pathlib import Path

project = Path(__file__).resolve().parents[1]
parser = argparse.ArgumentParser(description='Generate blue scroll rules and localized task text')
parser.add_argument('--behavior-pack', type=Path, required=True, help='Bedrock behavior pack directory')
args = parser.parse_args()
root = args.behavior_pack.resolve()
script = (root/'scripts/out/dec/server/data/Task.js').read_text(encoding='utf-8')
def read_lang(locale):
    entries = {}
    for line in (project/f'src/main/resources/bedrock_lang/{locale}.lang').read_text(encoding='utf-8').splitlines():
        if '=' in line:
            k, v = line.split('=', 1)
            entries[k] = v
    return entries

languages = {'zh_cn': read_lang('zh_CN'), 'en_us': read_lang('en_US')}
texts = {locale: {} for locale in languages}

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
    for locale, lang in languages.items():
        key = f'task.decisland.{tid}'
        texts[locale][key+'.title'] = lang.get(prefix+'title.name', tid)
        texts[locale][key+'.body'] = lang.get(prefix+'body.name', '')
        texts[locale][key+'.complete'] = lang.get(prefix+'complete.name', '任务完成！' if locale == 'zh_cn' else 'Task complete!')
    out.append({'id': tid, 'xp': int(xp), 'requirements':req, 'cost':cost, 'reward':reward, 'minLevel':40 if '[lm=40]' in body else 0})
path = project/'src/main/resources/assets/decisland/scroll_tasks.json'
path.write_text(json.dumps(out, ensure_ascii=False, indent=2), encoding='utf-8')
for locale, entries in texts.items():
    text_path = project/f'src/main/resources/scroll_lang/{locale}.json'
    text_path.parent.mkdir(parents=True, exist_ok=True)
    text_path.write_text(json.dumps(entries, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
print(f'Wrote {len(out)} tasks to {path}')
