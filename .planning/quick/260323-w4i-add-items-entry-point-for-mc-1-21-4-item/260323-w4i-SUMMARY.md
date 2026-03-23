---
phase: quick
plan: 260323-w4i
subsystem: assets
tags: [item-model, mc-1.21.4, resource-pack, fix]
dependency_graph:
  requires: []
  provides: [MC 1.21.4+ item model dispatch for emerald_apple]
  affects: []
tech_stack:
  added: []
  patterns: [MC 1.21.4+ items/ entry point JSON]
key_files:
  created:
    - src/main/resources/assets/emerald_apple/items/emerald_apple.json
  modified: []
decisions:
  - name: Minimal single-line JSON
    rationale: Plan specified exact content; no formatting needed for a machine-read dispatch file
metrics:
  duration: <1min
  completed: 2026-03-23
---

# Quick Task 260323-w4i: Add MC 1.21.4+ Items Entry Point Summary

**One-liner:** Added `assets/emerald_apple/items/emerald_apple.json` to wire MC 1.21.4+ item model dispatch to the existing geometry file, fixing the missing-texture black-violet cube.

## Tasks Completed

| # | Task | Commit | Files |
|---|------|--------|-------|
| 1 | Create items entry point JSON | 0119f94 | src/main/resources/assets/emerald_apple/items/emerald_apple.json |
| 2 | Verify build succeeds | (no new files) | — |

## What Was Built

Created `src/main/resources/assets/emerald_apple/items/emerald_apple.json` containing:

```json
{"model":{"type":"minecraft:model","model":"emerald_apple:item/emerald_apple"}}
```

MC 1.21.4 changed item model resolution to require an entry point under `assets/<namespace>/items/<name>.json`. Without it, the engine cannot find the geometry in `models/item/` and falls back to a missing-texture cube. This file points the dispatch system at the already-correct `models/item/emerald_apple.json`.

## Verification

- File exists at correct path: confirmed
- File contains `emerald_apple:item/emerald_apple` reference: confirmed
- `./gradlew build` exits with `BUILD SUCCESSFUL`: confirmed

## Deviations from Plan

None - plan executed exactly as written.

## Known Stubs

None.

## Self-Check: PASSED
- File `/Users/radu/Developer/emerald-apple/src/main/resources/assets/emerald_apple/items/emerald_apple.json` exists
- Commit `0119f94` exists in git log
