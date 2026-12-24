#!/usr/bin/env python3
"""Validate BlockTech blockstate, model-parent and custom texture references."""
import json
import pathlib
import sys

ROOT = pathlib.Path(__file__).resolve().parents[1] / "src/main/resources/assets"
MOD = ROOT / "blocktech"
errors = []

def read_json(path):
    try:
        return json.loads(path.read_text(encoding="utf-8"))
    except Exception as exc:
        errors.append(f"{path.relative_to(ROOT)}: invalid JSON ({exc})")
        return None

for path in sorted((MOD / "blockstates").glob("*.json")):
    data = read_json(path)
    if not data:
        continue
    for variant in data.get("variants", {}).values():
        model = variant.get("model")
        if model:
            namespace, name = model.split(":", 1) if ":" in model else ("blocktech", model)
            model_path = ROOT / namespace / "models" / f"{name}.json"
            if not model_path.is_file():
                errors.append(f"{path.name}: missing model {model_path.relative_to(ROOT)}")

for folder in ("block", "item"):
    for path in sorted((MOD / "models" / folder).glob("*.json")):
        data = read_json(path)
        if not data:
            continue
        parent = data.get("parent")
        if parent:
            namespace, name = parent.split(":", 1) if ":" in parent else ("blocktech", parent)
            if namespace != "minecraft":
                parent_path = ROOT / namespace / "models" / f"{name}.json"
                if not parent_path.is_file():
                    errors.append(f"{path.relative_to(ROOT)}: missing parent {parent}")
        for key, value in data.get("textures", {}).items():
            if not isinstance(value, str) or value.startswith("#"):
                continue
            namespace, name = value.split(":", 1) if ":" in value else ("blocktech", value)
            if namespace != "minecraft":
                texture_path = ROOT / namespace / "textures" / f"{name}.png"
                if not texture_path.is_file():
                    errors.append(f"{path.relative_to(ROOT)}: missing texture {value}")

if errors:
    print("\n".join(errors), file=sys.stderr)
    sys.exit(1)
print("BlockTech resource references are valid.")
