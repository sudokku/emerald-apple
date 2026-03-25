---
gsd_state_version: 1.0
milestone: v1.0
milestone_name: milestone
status: Phase complete — ready for verification
last_updated: "2026-03-25T02:44:28.469Z"
progress:
  total_phases: 4
  completed_phases: 4
  total_plans: 8
  completed_plans: 8
---

# State: Emerald Apple

## Project Reference

**Core Value:** Players can effortlessly relocate villagers and earn stackable trade discounts using a single craftable item that fits naturally into vanilla Minecraft mechanics.

**Current Focus:** Phase 04 — follow-behavior

## Current Position

Phase: 04 (follow-behavior) — EXECUTING
Plan: 2 of 2

## Phases at a Glance

| Phase | Name | Status |
|-------|------|--------|
| 1 | Item Foundation | Not started |
| 2 | Eat Effect and Config | Not started |
| 3 | Brain Injection Scaffold | Not started |
| 4 | Follow Behavior | Not started |

## Performance Metrics

| Metric | Value |
|--------|-------|
| Phases complete | 0 / 4 |
| Plans complete | 0 / ? |
| Requirements done | 0 / 31 |
| Session count | 0 |
| Phase 01-item-foundation P01 | 5min | 2 tasks | 16 files |
| Phase 01-item-foundation P02 | 3min | 1 tasks | 4 files |
| Phase 02-eat-effect-and-config P01 | 2min | 1 tasks | 2 files |
| Phase 02-eat-effect-and-config P02 | 7min | 2 tasks | 3 files |
| Phase 03-brain-injection-scaffold P01 | 4min | 1 tasks | 8 files |
| Phase 03-brain-injection-scaffold P02 | 5min | 1 tasks | 3 files |
| Phase 03-brain-injection-scaffold P02 | 15min | 2 tasks | 3 files |
| Phase 04-follow-behavior P01 | 2min | 2 tasks | 4 files |
| Phase 04-follow-behavior P02 | 0 | 1 tasks | 0 files |

## Accumulated Context

### Key Decisions Made

| Decision | Rationale |
|----------|-----------|
| Brain Task injection (not TemptGoal) for villager follow | Villagers use Brain system exclusively; TemptGoal is silently ignored |
| `finishUsing()` override (not ConsumableComponent effect) for stacking | Prevents double-application; simpler and sufficient |
| IDLE, WORK, and MEET activities for follow task, priority 4 in all three | IS_PANICKING is absent from Villager brain (pig/hoglin only) and caused silent task failure; task must be in WORK+MEET because employed villagers spend ticks 2000-11000 (7 of 12 waking hours) outside IDLE |
| Baby villager no-op inside task (not guarded at injection) | `initBrain()` is called again on grow-up; task-level check handles both states cleanly |
| Panic/raid guard in canStillUse (not precondition) | Brain.tickEachRunningBehavior runs ALL running behaviors regardless of active activity — activity switch does not stop running tasks. canStillUse returning false is the only interception point. Guard checks brain.isActive(PANIC, RAID, PRE_RAID, HIDE). |
| Gson for config (no library dep) | Only 3 values; adding Cloth Config is overkill |
| Mojang official mappings (not Yarn) | Yarn deprecated after 1.21.11; Mojang mappings forward-compatible with MC 26.1 |
| Expand `MEMORY_MODULES`/`SENSORS` in `onInitialize` (not inside Mixin) | `createBrainProfile()` reads these lists before `initBrain()` runs; must be done earlier |

### Critical Implementation Notes

- `VillagerEntityAccessor` must expand `MEMORY_MODULES` and `SENSORS` static lists in `onInitialize()` — NOT inside the Brain Mixin; `createBrainProfile()` reads them before `initBrain()` runs
- `ConsumableComponent` must declare NO effects; all stacking logic lives in `finishUsing()` override only
- Amplifier is 0-indexed: Level I = amplifier 0, Level V = amplifier 4. First-eat formula: `newAmplifier = Math.min(currentAmplifier + 1, maxLevel - 1)` with `currentAmplifier = -1` when no effect is active
- Phase 3 implementation note: verify task priority integer for `Activity.IDLE` against decompiled `VillagerTasks.java` (`./gradlew genSources`) — ARCHITECTURE.md recommends 4 with MEDIUM confidence only
- Phase 3 implementation note: verify sensor default tick rate; may need `getTickRate()` override returning 20 for performance

### Todos

- (none yet)

### Blockers

- (none)

### Quick Tasks Completed

| # | Description | Date | Commit | Directory |
|---|-------------|------|--------|-----------|
| 260323-656 | Replace sourceCompatibility/targetCompatibility with tasks.withType(JavaCompile) release target in build.gradle | 2026-03-23 | 5acbbef | [260323-656-replace-sourcecompatibility-targetcompat](./quick/260323-656-replace-sourcecompatibility-targetcompat/) |
| 260323-w4i | Add MC 1.21.4+ items entry point JSON for emerald_apple item model dispatch | 2026-03-23 | 0119f94 | [260323-w4i-add-items-entry-point-for-mc-1-21-4-item](./quick/260323-w4i-add-items-entry-point-for-mc-1-21-4-item/) |
| 260323-w8u | Add Mod Menu as modLocalRuntime dev dependency via Terraformers Maven | 2026-03-23 | 3317958 | [260323-w8u-add-mod-menu-dev-dependency-for-runclien](./quick/260323-w8u-add-mod-menu-dev-dependency-for-runclien/) |
| 260324-usd | Add effect duration override config value to EmeraldAppleConfig | 2026-03-24 | 3f7a440 | [260324-usd-add-effect-duration-override-config-valu](./quick/260324-usd-add-effect-duration-override-config-valu/) |
| 260324-v3v | Add configurable hero effect duration scaling (none/additive/multiply modes) | 2026-03-24 | 20e7291 | [260324-v3v-add-hero-of-the-village-effect-duration-](./quick/260324-v3v-add-hero-of-the-village-effect-duration-/) |
| 260324-vd9 | Update EmeraldAppleConfig defaults: base_duration=120s, multiplier_type=multiply, duration_multiplier_value=2.0 | 2026-03-24 | 9cd9373 | [260324-vd9-update-emeraldappleconfig-defaults-base-](./quick/260324-vd9-update-emeraldappleconfig-defaults-base-/) |

## Session Continuity

**Last session:** 2026-03-25T02:44:28.467Z
**Handoff note:** Begin with Phase 1 (`/gsd:plan-phase 1`). All architecture context is in `.planning/research/ARCHITECTURE.md` and `.planning/research/PITFALLS.md`.

---
*State initialized: 2026-03-23*
