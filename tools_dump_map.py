#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Dump map tileObjects/entities/pickups summary to stdout (utf-8 safe)."""
import io
import json
import os
import sys

sys.stdout.reconfigure(encoding="utf-8")
ROOT = os.path.dirname(os.path.abspath(__file__))
name = sys.argv[1] if len(sys.argv) > 1 else "map0"
d = json.load(io.open(os.path.join(ROOT, "data", "maps", name + ".json"), encoding="utf-8"))
print("== tileObjects ==")
for t in d.get("tileObjects", []):
    print(t)
print("== entities ==")
for e in d.get("entities", []):
    print(e)
