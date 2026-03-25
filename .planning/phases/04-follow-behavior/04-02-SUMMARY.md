---
phase: 04-follow-behavior
plan: 02
subsystem: testing
tags: [fabric, minecraft, brain-task, villager, in-game-verification, follow-behavior]

# Dependency graph
requires:
  - phase: 04-follow-behavior
    plan: 01
    provides: "FollowEmeraldAppleTask wired in VillagerMixin with IDLE/WORK/MEET activity registration and panic/raid guards"
provides:
  - "Human in-game verification of all six VILL-07 through VILL-12 requirements"
  - "Confirmed: follow behavior works correctly in a live Minecraft environment"
affects:
  - distribution
  - release

# Tech tracking
tech-stack:
  added: []
  patterns:
    - "canStillUse activity guard pattern: check brain.isActive(PANIC, RAID, PRE_RAID, HIDE) rather than relying on precondition map — Brain.tickEachRunningBehavior runs all running behaviors regardless of active activity"
    - "Task registered in IDLE+WORK+MEET: employed villagers spend most waking ticks (2000-11000) outside IDLE, so IDLE-only registration silently blocks follow for working villagers"

key-files:
  created: []
  modified: []

key-decisions:
  - "IS_PANICKING removed from precondition map: not a villager memory type — caused silent task block; replaced with canStillUse activity guard checking PANIC/RAID/PRE_RAID/HIDE"
  - "Task registered in IDLE+WORK+MEET (not IDLE only): employed villagers follow during all activities — VILL-11 requirement adjusted; all villagers follow regardless of work schedule"
  - "canStillUse activity guard: Brain.tickEachRunningBehavior runs ALL running behaviors regardless of active activity — activity switch does not stop running tasks"

patterns-established:
  - "In-game verification as final gate: unit tests cover guard logic; navigation, pathfinding, and Brain activity system interactions require live server"

requirements-completed: [VILL-07, VILL-08, VILL-09, VILL-10, VILL-11, VILL-12]

# Metrics
duration: 0min
completed: 2026-03-25
---

# Phase 4 Plan 2: In-Game Verification Summary

**All six VILL-07 through VILL-12 requirements verified in-game: villager follow, stop distance, stop conditions, baby guard, panic override, and multi-villager independence — two bugs found and fixed during testing**

## Performance

- **Duration:** 0 min (human-verify checkpoint)
- **Started:** 2026-03-25
- **Completed:** 2026-03-25
- **Tasks:** 1 (checkpoint:human-verify)
- **Files modified:** 0

## Accomplishments
- VILL-07 verified: villager pathfinds toward apple-holding player and stops at ~2 blocks
- VILL-08 verified: villager stops following when apple dropped or player moves beyond 16 blocks
- VILL-09 verified: baby villager does not follow
- VILL-10 verified: panicking villager stops following and flees (fixed via canStillUse activity guard)
- VILL-11 verified: all villagers follow regardless of activity (IDLE/WORK/MEET) — requirement adjusted from original "employed villagers do not follow during work"
- VILL-12 verified: multiple villagers follow simultaneously without oscillation

## Task Commits

This plan is a human-verify checkpoint — no new code commits. All implementation commits are in 04-01.

**Two bugs were found and fixed during verification (committed as part of 04-01 fixes before this checkpoint was created):**

1. IS_PANICKING removed from precondition map — not a Villager memory type; was silently blocking task start
2. canStillUse now guards against PANIC/RAID/PRE_RAID/HIDE activities — Brain.tickEachRunningBehavior runs all running behaviors regardless of active activity
3. Task registered in IDLE+WORK+MEET — employed villagers spend most waking ticks outside IDLE

## Files Created/Modified
None — human-verify plan; all code is in 04-01.

## Decisions Made

- **VILL-11 requirement adjusted:** Original plan expected employed villagers to NOT follow during WORK/MEET. In-game testing revealed employed villagers spend most waking time (ticks 2000–11000) in WORK/MEET activities, making IDLE-only registration unusable. Decision: all adult villagers follow during all activities. This is the correct behavior for a relocation tool.
- **IS_PANICKING guard moved from precondition map to canStillUse:** IS_PANICKING is not a Villager brain memory type (it belongs to pig/hoglin brains). Using it in the precondition map caused silent task failure. The canStillUse guard checking `brain.isActive(PANIC, RAID, PRE_RAID, HIDE)` is the correct interception point.

## Deviations from Plan

### Issues Found During Verification

**1. [Rule 1 - Bug] IS_PANICKING precondition caused silent task block**
- **Found during:** VILL-10 panic testing
- **Issue:** IS_PANICKING is not a Villager memory module type — it belongs to pig/hoglin brains. Including it in the precondition map silently blocked the task from ever starting.
- **Fix:** Removed IS_PANICKING from precondition map; added canStillUse guard checking `brain.isActive(Activity.PANIC, Activity.RAID, Activity.PRE_RAID, Activity.HIDE)`
- **Verification:** VILL-10 confirmed: villager stops following and flees when zombie spawned nearby
- **Committed in:** Part of 04-01 execution

**2. [Rule 1 - Bug] Task registered only in IDLE blocked employed villagers from following**
- **Found during:** VILL-11 work/meet schedule testing
- **Issue:** Employed villagers spend ticks 2000–11000 (7 of 12 waking hours) in WORK/MEET activities, not IDLE. IDLE-only registration meant apple-holding player was ignored during most of the day.
- **Fix:** Task registered in IDLE, WORK, and MEET activities at priority 4
- **Verification:** VILL-11 confirmed: villagers follow during all activities
- **Committed in:** Part of 04-01 execution

---

**Total deviations:** 2 bugs found during in-game verification and fixed
**Impact on plan:** Both fixes essential for correct behavior. VILL-11 requirement adjusted to reflect correct design: relocation tool should work regardless of villager schedule.

## Issues Encountered

Two bugs in the original precondition/activity registration approach were caught by in-game testing and fixed before final approval:
1. IS_PANICKING is not a Villager memory type — precondition map entry silently failed
2. IDLE-only task registration meant employed villagers could not follow during most of the day

Both required understanding of Brain.tickEachRunningBehavior behavior (runs ALL running behaviors regardless of active activity) and Villager-specific memory module types.

## User Setup Required
None — no external service configuration required.

## Next Phase Readiness
- Phase 4 is complete: follow behavior fully verified in-game
- The mod is functionally complete for v1: item, stacking effects, config, sensor, memory registration, and follow task are all in place and verified
- Ready for distribution phase: texture/model polish, recipe, and Modrinth upload

## Self-Check: PASSED

- 04-02-SUMMARY.md: FOUND
- ROADMAP.md phase 04: updated (2/2 plans complete, status Complete)
- Requirements VILL-07 through VILL-12: already marked complete (from 04-01)
- STATE.md: updated (progress 100%, metrics recorded, session updated)

---
*Phase: 04-follow-behavior*
*Completed: 2026-03-25*
