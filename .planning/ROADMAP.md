# Roadmap: Emerald Apple

**Created:** 2026-03-23
**Milestone:** v1
**Granularity:** Coarse
**Coverage:** 31/31 requirements mapped

## Phases

- [x] **Phase 1: Item Foundation** - Craftable Emerald Apple with correct visuals, creative tab placement, and mod metadata (completed 2026-03-23)
- [x] **Phase 2: Eat Effect and Config** - Stackable Hero of the Village effect with configurable duration and level cap (completed 2026-03-24)
- [x] **Phase 3: Brain Injection Scaffold** - Custom memory type, sensor type, and accessor injection verified with a no-op task (completed 2026-03-24)
- [ ] **Phase 4: Follow Behavior** - Complete villager navigation with all behavioral guards

## Phase Details

### Phase 1: Item Foundation
**Goal**: Players can craft and hold an Emerald Apple that renders correctly in-game
**Depends on**: Nothing
**Requirements**: ITEM-01, ITEM-02, ITEM-03, ITEM-04, ITEM-05, ITEM-06, ITEM-07, CRAFT-01, CRAFT-02
**Success Criteria** (what must be TRUE):
  1. Typing /give in creative mode yields an item named "Emerald Apple" with a yellow name, correct texture, and stack of up to 64
  2. The Emerald Apple appears in the Food & Drinks creative tab without searching
  3. A player can craft the Emerald Apple in a crafting table using 8 emeralds surrounding 1 apple
  4. The mod loads without error or warning in the Fabric mod list screen, showing correct name, description, and version
**Plans:** 2/2 plans complete
Plans:
- [ ] 01-PLAN.md -- Gradle project skeleton, Java source files, item registration, mod metadata, and lang entry
- [ ] 02-PLAN.md -- Texture generation, item model, crafting recipe, and in-game verification

### Phase 2: Eat Effect and Config
**Goal**: Eating the Emerald Apple grants and stacks Hero of the Village, driven by a config file
**Depends on**: Phase 1
**Requirements**: EAT-01, EAT-02, EAT-03, EAT-04, EAT-05, EAT-06, CFG-01, CFG-02, CFG-03, CFG-04
**Success Criteria** (what must be TRUE):
  1. Eating a first Emerald Apple grants Hero of the Village Level I with visible icon and particles; the effect lasts the configured duration (default 2 minutes)
  2. Eating a second apple while the effect is active upgrades it to Level II and resets the timer; eating at Level V only resets the timer without increasing the level
  3. Drinking milk cancels the effect with no mod interference
  4. The file `config/emerald_apple.json` is created with default values on first launch and changes to `hero_effect_duration_seconds`, `villager_follow_range`, or `max_hero_level` take effect on next load
  5. The effect does not apply on the client in a singleplayer session (server-side guard; no desync occurs when testing on a local server)
**Plans:** 2/2 plans complete
Plans:
- [ ] 02-01-PLAN.md -- EmeraldAppleConfig class with Gson read/write, clamping, error recovery, and unit tests
- [ ] 02-02-PLAN.md -- finishUsing() override for stacking Hero of the Village effect, onInitialize wiring, and unit tests

### Phase 3: Brain Injection Scaffold
**Goal**: The custom memory module type and sensor type are registered and injected into villagers, with a skeleton task confirming the Brain integration works
**Depends on**: Phase 1
**Requirements**: VILL-01, VILL-02, VILL-03, VILL-04, VILL-05, VILL-06
**Success Criteria** (what must be TRUE):
  1. The game starts without `IllegalStateException` or registry-freeze crash after adding the custom `MemoryModuleType` and `SensorType`
  2. With F3 Brain debug enabled, a villager's Brain inspector shows the custom sensor and memory module slot present
  3. Holding an Emerald Apple within range of a villager causes the `NEAREST_TEMPTING_PLAYER` memory to be populated (visible in F3 Brain debug); moving out of range or switching items erases it
  4. A skeleton task injected into the IDLE activity runs each tick without error (confirmed via log output or debug statement before navigation is wired)
**Plans:** 2/2 plans complete
Plans:
- [x] 03-01-PLAN.md -- Registration classes (ModMemoryModuleTypes, ModSensorTypes), VillagerAccessor, FollowPlayerSensor, onInitialize wiring, and unit tests
- [x] 03-02-PLAN.md -- FollowEmeraldAppleTaskSkeleton, VillagerMixin brain injection, and in-game verification

### Phase 4: Follow Behavior
**Goal**: Villagers navigate toward apple-holding players within range and stop correctly under all guard conditions
**Depends on**: Phase 3
**Requirements**: VILL-07, VILL-08, VILL-09, VILL-10, VILL-11, VILL-12
**Success Criteria** (what must be TRUE):
  1. A villager within 16 blocks of a player holding an Emerald Apple actively pathfinds toward that player, maintaining roughly 2 blocks of follow distance
  2. A villager stops following and resumes idle behavior the moment the player stops holding the apple or moves beyond 16 blocks
  3. A baby villager never moves toward an apple-holding player
  4. A villager that begins panicking (zombie nearby) stops following mid-chase and flees; a sleeping villager does not respond to an apple holder
  5. Two players each holding an Emerald Apple simultaneously cause nearby villagers to split — each villager follows the nearest apple holder independently, with no oscillation between holders
**Plans:** 0/2 plans executed
Plans:
- [x] 04-01-PLAN.md -- FollowEmeraldAppleTask implementation with unit tests, VillagerMixin update, skeleton deletion
- [x] 04-02-PLAN.md -- In-game verification of all follow behavior requirements (VILL-07 through VILL-12)

## Progress

| Phase | Plans Complete | Status | Completed |
|-------|----------------|--------|-----------|
| 1. Item Foundation | 2/2 | Complete   | 2026-03-23 |
| 2. Eat Effect and Config | 2/2 | Complete   | 2026-03-24 |
| 3. Brain Injection Scaffold | 2/2 | Complete   | 2026-03-24 |
| 4. Follow Behavior | 0/2 | Planned    |  |

---
*Roadmap created: 2026-03-23*
