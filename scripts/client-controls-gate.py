"""Ostinato: adapt only command spelling and completion observation for the real client.

The supplied gate owns server setup, anticheat configuration, logging and cleanup.
Its source is read without modifying it or any other worktree. Usage: grim cc2 [steps].
"""
from pathlib import Path
import os

# Ostinato: never inherit another worker's baseline/headless worktree override.
repo = Path(__file__).resolve().parents[1]
assert str(repo).lower() == r"C:\Users\redfa\Documents\MinecraftDev\Ostinato-controls".lower()
os.environ["GATE_REPO"] = str(repo)

gate = Path(r"C:\Users\redfa\Documents\MinecraftDev\headless-bot-logs\phase3\gate\client-gate.py")
source = gate.read_text(encoding="utf-8")
assert source.count('"kill zombie"') == 1
source = source.replace('"kill zombie"', '"pve zombie"')
anchor = '    if only and name not in only: return\n'
assert source.count(anchor) == 1
source = source.replace(anchor, anchor + '''    # Ostinato: server-confirmed fixture state instead of a headless-only stdout regex.
    if CLIENT and name == "mine":
        def poll():
            # Ostinato: same bar as the headless step (one server-confirmed mined block); MineProcess then roams for more stone.
            for x in (-28, -27):
                for y in (-60, -59):
                    result = rcon(f"execute if block {x} {y} 3 minecraft:air")  # Ostinato: rcon replies "Test passed"; a say goes to chat, not the reply
                    if "passed" in result.lower(): return "server confirmed fixture block %d %d 3 is air" % (x, y)
            return None
''')
anchor = '    results.append(res); log("RESULT " + json.dumps(res))\n'
assert source.count(anchor) == 1
source = source.replace(anchor, anchor + '''    if CLIENT and name == "mine": append("stop")
    if CLIENT and name == "kill3": append("pve clear")
''')
exec(compile(source, str(gate), "exec"), {"__name__": "__main__", "__file__": str(gate)})
