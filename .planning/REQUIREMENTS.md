# Requirements: Emerald Apple

**Defined:** 2026-03-23
**Core Value:** Players can effortlessly relocate villagers and earn stackable trade discounts using a single craftable item that fits naturally into vanilla Minecraft mechanics.

## v1 Requirements

### Item

- [x] **ITEM-01**: Item `emerald_apple:emerald_apple` is registered with nutrition 4, moderate saturation (0.3f), canAlwaysEat=true
- [x] **ITEM-02**: Item has Uncommon rarity (yellow name), stack size 64
- [x] **ITEM-03**: Item appears in the Food & Drinks creative tab
- [x] **ITEM-04**: Item has a 16x16 emerald-tinted apple texture
- [x] **ITEM-05**: Item has a standard `item/generated` model
- [x] **ITEM-06**: Item has an English lang entry: "Emerald Apple"
- [x] **ITEM-07**: `fabric.mod.json` includes complete metadata (name, description, authors, license, contact, depends)

### Crafting

- [x] **CRAFT-01**: Emerald Apple is craftable with 8 emeralds surrounding 1 apple (shaped, golden apple pattern)
- [x] **CRAFT-02**: Recipe yields 1 Emerald Apple

### Eat Effect

- [x] **EAT-01**: Eating the Emerald Apple applies Hero of the Village Level I (amplifier 0) for a configurable duration (default 2 minutes / 2400 ticks)
- [x] **EAT-02**: Eating while Hero of the Village is already active upgrades the amplifier by 1 and resets the timer to the configured duration
- [x] **EAT-03**: The amplifier is capped at 4 (Level V) — eating more at Level V only resets the timer
- [x] **EAT-04**: All effect logic runs server-side only (`!world.isClient` guard)
- [x] **EAT-05**: The effect includes visible particles and icon (ambient=false, visible=true, showIcon=true)
- [x] **EAT-06**: Milk cancels the effect (vanilla behavior — do not interfere)

### Villager Follow

- [x] **VILL-01**: A custom `MemoryModuleType<Player>` (`emerald_apple:nearest_tempting_player`) is registered in `onInitialize()`
- [x] **VILL-02**: A custom `SensorType` (`emerald_apple:nearest_emerald_apple_player`) is registered in `onInitialize()`
- [x] **VILL-03**: The custom sensor and memory type are injected into `VillagerEntity`'s static `MEMORY_MODULES` and `SENSORS` lists via a `VillagerEntityAccessor` (rebuilding the `ImmutableList` via builder)
- [x] **VILL-04**: The sensor detects the nearest player within configured range (default 16 blocks) holding the Emerald Apple in either main hand or offhand
- [x] **VILL-05**: The sensor writes the detected player to `NEAREST_TEMPTING_PLAYER` memory, or erases it if no qualifying player is found
- [x] **VILL-06**: A custom Brain Task is injected into the villager's `IDLE` activity via Mixin into `VillagerEntity.initBrain()` (at RETURN, after vanilla tasks are added)
- [ ] **VILL-07**: The follow task causes the villager to pathfind toward the tempting player at ~0.6 speed, maintaining ~2 block follow distance
- [ ] **VILL-08**: The follow task stops when the player is >16 blocks away or no longer holding the apple
- [ ] **VILL-09**: The follow task is a no-op for baby villagers (task self-checks `villager.isBaby()`)
- [ ] **VILL-10**: The follow task does not run when the villager is panicking (lower priority than panic/flee)
- [ ] **VILL-11**: The follow task does not override villager work or meeting schedules (lower priority than WORK/MEET activities)
- [ ] **VILL-12**: Multiple villagers can follow simultaneously; each follows the nearest apple-holding player independently

### Configuration

- [x] **CFG-01**: Config file `config/emerald_apple.json` is created with defaults on first launch if missing
- [x] **CFG-02**: Config exposes `hero_effect_duration_seconds` (default: 120), `villager_follow_range` (default: 16), `max_hero_level` (default: 5)
- [x] **CFG-03**: Config is loaded during `onInitialize()` using Gson (bundled with Minecraft — no external library)
- [x] **CFG-04**: Config values are applied to effect logic and sensor range at runtime

## v2 Requirements

### Distribution

- **DIST-01**: Publish to Modrinth with proper metadata and changelog
- **DIST-02**: Provide a CurseForge mirror listing

### Compatibility

- **COMPAT-01**: Port to Minecraft 26.1 (unobfuscated era, Mojang mappings, Java 25)
- **COMPAT-02**: Verify compatibility with Villager Trade Rebalance datapack

### Enhancements

- **ENH-01**: Configurable follow speed
- **ENH-02**: Sound effect when villager begins following (distinct from standard ambient)
- **ENH-03**: Particle effect trail on villager while following

## Out of Scope

| Feature | Reason |
|---------|--------|
| Villager breeding via Emerald Apple | Relocation tool only — breeding is vanilla wheat mechanic territory |
| Cloth Config / GUI config screen | Only 3 config values; library dependency is overkill |
| ClientModInitializer | No client-side code paths needed; all visual assets are JSON |
| Forge / NeoForge port | Fabric-only; different mod loader architecture |
| Offhand rendering differences | Standard item model handles both hands |
| Preventing milk from cancelling effect | Vanilla counter — players expect it |
| Integration with other mods | Vanilla-only scope for v1 |

## Traceability

| Requirement | Phase | Status |
|-------------|-------|--------|
| ITEM-01 | Phase 1 | Complete |
| ITEM-02 | Phase 1 | Complete |
| ITEM-03 | Phase 1 | Complete |
| ITEM-04 | Phase 1 | Complete |
| ITEM-05 | Phase 1 | Complete |
| ITEM-06 | Phase 1 | Complete |
| ITEM-07 | Phase 1 | Complete |
| CRAFT-01 | Phase 1 | Complete |
| CRAFT-02 | Phase 1 | Complete |
| EAT-01 | Phase 2 | Complete |
| EAT-02 | Phase 2 | Complete |
| EAT-03 | Phase 2 | Complete |
| EAT-04 | Phase 2 | Complete |
| EAT-05 | Phase 2 | Complete |
| EAT-06 | Phase 2 | Complete |
| CFG-01 | Phase 2 | Complete |
| CFG-02 | Phase 2 | Complete |
| CFG-03 | Phase 2 | Complete |
| CFG-04 | Phase 2 | Complete |
| VILL-01 | Phase 3 | Complete |
| VILL-02 | Phase 3 | Complete |
| VILL-03 | Phase 3 | Complete |
| VILL-04 | Phase 3 | Complete |
| VILL-05 | Phase 3 | Complete |
| VILL-06 | Phase 3 | Complete |
| VILL-07 | Phase 4 | Pending |
| VILL-08 | Phase 4 | Pending |
| VILL-09 | Phase 4 | Pending |
| VILL-10 | Phase 4 | Pending |
| VILL-11 | Phase 4 | Pending |
| VILL-12 | Phase 4 | Pending |

**Coverage:**
- v1 requirements: 31 total
- Mapped to phases: 31
- Unmapped: 0 ✓

---
*Requirements defined: 2026-03-23*
*Last updated: 2026-03-23 — traceability updated to reflect 4-phase roadmap (VILL-07 through VILL-12 moved from Phase 3 to Phase 4)*
