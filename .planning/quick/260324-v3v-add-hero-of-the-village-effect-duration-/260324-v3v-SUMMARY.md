---
phase: quick
plan: 260324-v3v
subsystem: config, item
tags: [hero-of-the-village, duration-scaling, config, tdd, fabric, minecraft]

requires: []
provides:
  - "EmeraldAppleConfig.duration_multiplier_type field (default 'none')"
  - "EmeraldAppleConfig.duration_multiplier_value field (default 1.0)"
  - "EmeraldAppleItem.computeDurationTicks(base, amplifier, type, value) static method"
  - "finishUsingItem() now applies amplifier-aware duration scaling"
affects: [phase-03-brain-injection, phase-04-follow-behavior]

tech-stack:
  added: []
  patterns:
    - "Duration scaling via none/additive/multiply multiplier modes on config enum string"
    - "Multiplier formula: none=flat, additive=base+(amp*val), multiply=base*(val^amp); all converted to ticks as double*20 then truncated"

key-files:
  created: []
  modified:
    - src/main/java/com/sudokku/emeraldapple/config/EmeraldAppleConfig.java
    - src/main/java/com/sudokku/emeraldapple/item/EmeraldAppleItem.java
    - src/test/java/com/sudokku/emeraldapple/config/EmeraldAppleConfigTest.java
    - src/test/java/com/sudokku/emeraldapple/item/EmeraldAppleItemTest.java

key-decisions:
  - "Multiply mode converts to ticks as double (base * pow * 20) then truncates to int to avoid integer truncation before fractional multiplication"
  - "clamp() normalizes unrecognized multiplier_type to 'none'; negative multiplier_value is floored to 0.0"
  - "finishUsingItem() reads newAmplifier before computing duration so duration scales to the post-eat amplifier level"

requirements-completed: []

duration: 10min
completed: 2026-03-24
---

# Quick Task 260324-v3v: Add Hero of the Village Effect Duration Scaling Summary

**Configurable hero effect duration scaling with none/additive/multiply modes, backed by two new EmeraldAppleConfig fields and a static computeDurationTicks() method on EmeraldAppleItem**

## Performance

- **Duration:** ~10 min
- **Started:** 2026-03-24T20:18:00Z
- **Completed:** 2026-03-24T20:28:12Z
- **Tasks:** 1 (TDD: RED + GREEN)
- **Files modified:** 4

## Accomplishments

- Added `duration_multiplier_type` (default `"none"`) and `duration_multiplier_value` (default `1.0`) to `EmeraldAppleConfig`
- Added `clamp()` enforcement: type normalized to `"none"` if unrecognized; value clamped to `>= 0.0`
- Implemented `computeDurationTicks(base, amplifier, type, value)` with three modes: flat, linear, geometric
- Updated `finishUsingItem()` to use amplifier-aware duration calculation
- All 37 tests pass including 10 new duration calculation tests

## Task Commits

1. **Task 1: Add MultiplierType enum and config fields, with duration calculation** - `20e7291` (feat)

## Files Created/Modified

- `src/main/java/com/sudokku/emeraldapple/config/EmeraldAppleConfig.java` - Added two new fields and clamp() logic for both
- `src/main/java/com/sudokku/emeraldapple/item/EmeraldAppleItem.java` - Added computeDurationTicks(), updated finishUsingItem()
- `src/test/java/com/sudokku/emeraldapple/config/EmeraldAppleConfigTest.java` - 6 new tests for defaults, clamping, and JSON round-trip
- `src/test/java/com/sudokku/emeraldapple/item/EmeraldAppleItemTest.java` - 10 new tests for all multiplier modes and edge cases

## Decisions Made

- Tick conversion for multiply mode: compute `(double)(base * pow(value, amp) * 20)` then truncate to int. Using integer truncation on seconds first would lose fractional second precision (e.g. 22.5 sec -> 22 -> 440 ticks instead of 450). Confirmed by the failing test for base=10, amp=2, mult=1.5.
- `finishUsingItem()` computes `newAmplifier` first, then passes it to `computeDurationTicks()` so the duration reflects the amplifier level the player will actually receive.

## Deviations from Plan

### Auto-fixed Issues

**1. [Rule 1 - Bug] Corrected tick conversion formula for multiply mode**
- **Found during:** Task 1 GREEN phase (test `computeMultiplyFractional`)
- **Issue:** Initial implementation cast seconds to int before multiplying by 20: `(int)(base * pow) * 20`. For base=10, amp=2, mult=1.5 this gave 440 ticks instead of 450 because 22.5 was truncated to 22 before the x20.
- **Fix:** Changed to `(int)(base * pow(value, amp) * 20)` — multiplication by 20 happens at double precision, then result is truncated once.
- **Files modified:** `src/main/java/com/sudokku/emeraldapple/item/EmeraldAppleItem.java`
- **Verification:** `computeMultiplyFractional` test passes; all 37 tests green.
- **Committed in:** `20e7291` (Task 1 commit)

---

**Total deviations:** 1 auto-fixed (Rule 1 - formula bug)
**Impact on plan:** Fix required for correct fractional-second handling in multiply mode. No scope creep.

## Issues Encountered

None beyond the formula bug documented above.

## User Setup Required

None - no external service configuration required.

## Known Stubs

None.

---
## Self-Check: PASSED

- EmeraldAppleConfig.java: FOUND
- EmeraldAppleItem.java: FOUND
- Commit 20e7291: FOUND

*Quick task: 260324-v3v*
*Completed: 2026-03-24*
