# Emerald Apple

## What This Is

A Fabric mod for Minecraft Java Edition 1.21.11 that adds a single new food item — the **Emerald Apple**. The mod serves two purposes: letting players relocate villagers by holding the apple (villagers follow the holder), and granting a stacking Hero of the Village effect when eaten (Level I–V, with each apple upgrading the level and resetting the 2-minute timer).

## Core Value

Players can effortlessly relocate villagers and earn stackable trade discounts using a single craftable item that fits naturally into vanilla Minecraft mechanics.

## Requirements

### Validated

- [x] Eating the apple applies Hero of the Village I (amplifier 0) for a configurable duration (default 2 minutes) — Validated in Phase 02: eat-effect-and-config
- [x] Eating while Hero of the Village is active upgrades the effect level by 1 (up to Level V, amplifier 4) and resets the timer — Validated in Phase 02: eat-effect-and-config
- [x] Effect stacking is server-side only to prevent desync — Validated in Phase 02: eat-effect-and-config
- [x] Config file (`config/emerald_apple.json`) with `hero_effect_duration_seconds`, `villager_follow_range`, `max_hero_level`; defaults written on first launch — Validated in Phase 02: eat-effect-and-config

### Active

- [ ] Emerald Apple item registered with ID `emerald_apple:emerald_apple`, nutrition 4, canAlwaysEat, Uncommon rarity, stack 64
- [ ] Crafting recipe: shaped, 8 emeralds surrounding 1 apple (golden apple pattern)
- [ ] Item appears in the Food & Drinks creative tab
- [ ] Holding the apple in main hand or offhand causes nearby villagers to follow the player (Brain Task + Sensor injection)
- [ ] Villagers use a custom MemoryModuleType and SensorType registered during mod init
- [ ] Follow behavior respects priority: lower than panic/flee, higher than idle wandering
- [ ] Follow stops when player is >16 blocks away or no longer holding the apple
- [ ] Villagers do not follow while panicking or sleeping
- [ ] Baby villager follow behavior is a no-op (task self-checks)
- [ ] Multiple villagers can follow simultaneously; each follows the nearest apple-holding player
- [ ] Custom 16x16 emerald-tinted apple texture, item model, and en_us lang entry

### Out of Scope

- Villager breeding via Emerald Apple — this is a relocation tool, not a breeding mechanic
- Porting to versions other than 1.21.11 — noted as future concern, not in v1
- GUI or in-game config screen — flat JSON file is sufficient for 3 values
- Server-side-only mode (no client mod) — standard Fabric mod distribution
- Integration with other mods (e.g., Farmer's Delight, Villager Trade Rebalance datapack) — vanilla only

## Context

- **Platform:** Minecraft Java Edition 1.21.11, Fabric Loader, Fabric API, Fabric Loom 1.9+, Java 21
- **Mod ID:** `emerald_apple` | **Package:** `com.yourname.emeraldapple`
- **Mappings:** Mojang (recommended for forward-compat with 26.1 unobfuscated era)
- **Critical architecture note:** Villagers use the Brain system (tasks/sensors/memories), NOT the Goal/AI system. `TemptGoal` will not work. Brain injection via Mixin into `VillagerEntity.initBrain()` is the only correct approach.
- **Brain injection pattern:** Custom `SensorType` + `MemoryModuleType` registered in `onInitialize()`, injected via `VillagerEntityMixin` + `VillagerEntityAccessor` (to modify static MEMORY_MODULES/SENSORS lists).
- **Effect note:** Hero of the Village amplifier is 0-indexed — Level I = amplifier 0, Level V = amplifier 4.
- **Future porting note (26.1):** Switch to `net.fabric.fabric-loom`, Mojang-only mappings, Java 25, verify Brain/Task/Sensor class names against new unobfuscated source.

## Constraints

- **Tech Stack**: Fabric (not Forge/NeoForge) — mod uses Fabric-specific APIs (Mixins, Fabric Registry, Fabric API)
- **Minecraft Version**: 1.21.11 only for v1 — the last obfuscated release before 26.1
- **No external config libs**: Gson (bundled with Minecraft) is sufficient for 3 config values
- **Brain system only**: No Goal injection for villagers — Brain Tasks + Sensors + MemoryModules exclusively

## Key Decisions

| Decision | Rationale | Outcome |
|----------|-----------|---------|
| Brain Task injection (not TemptGoal) for villager follow | Villagers use Brain system exclusively; TemptGoal is ignored or causes erratic behavior | — Pending |
| `finishUsingItem()` override (not custom ConsumeEffect) for stacking | Simpler and sufficient for the stacking logic; custom ConsumeEffect adds complexity without benefit | Validated in Phase 02 — correct Mojang 1.21.11 mapping |
| IDLE activity for follow task, priority above wander | Villagers should be tempted when free, not when working/meeting/panicking | — Pending |
| Baby villager no-op inside task (not guarded at injection) | Villagers grow up and `initBrain()` is called again; task-level check handles both states cleanly | — Pending |
| Gson for config (no library dep) | Only 3 values; adding a config library (Cloth Config, etc.) is overkill | Validated in Phase 02 — no external dep added |

## Evolution

This document evolves at phase transitions and milestone boundaries.

**After each phase transition** (via `/gsd:transition`):
1. Requirements invalidated? → Move to Out of Scope with reason
2. Requirements validated? → Move to Validated with phase reference
3. New requirements emerged? → Add to Active
4. Decisions to log? → Add to Key Decisions
5. "What This Is" still accurate? → Update if drifted

**After each milestone** (via `/gsd:complete-milestone`):
1. Full review of all sections
2. Core Value check — still the right priority?
3. Audit Out of Scope — reasons still valid?
4. Update Context with current state

---
*Last updated: 2026-03-23 after initialization*
