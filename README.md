# Arrows Shot Into Mobs Are Dropped When They Die

When a mob dies, every arrow stuck in it drops back as an item - no more vanishing arrows.

## What it does

- Tracks arrows that hit a mob and drops them as items on its death.
- Works for all living entities; dropping for players is configurable.
- Configurable cap on arrows dropped per mob.

## Configuration (`config/arrowdrop.json`)

```json
{
  "enabled": true,
  "max_arrows": 64,
  "drop_for_players": true
}
```

## Supported versions

One Gradle project per loader/version in this repo: Minecraft 1.12.2, 1.20.1, 1.21.1, 1.21.11
and 26.3 on Fabric, Forge and NeoForge.

| Version | Forge | Fabric | NeoForge |
|---|---|---|---|
| 1.12.2 | yes | - | - |
| 1.20.1 | yes | yes | - |
| 1.21.1 | yes | yes | yes |
| 1.21.11 | - | yes | yes |
| 26.3 | - | yes | yes |

## Building

Builds run only on GitHub Actions (`.github/workflows/build.yml`); every variant is built and
unit-tested there. Check status with `gh run list` in the repo.

## Download

CurseForge project 1883989 - "Arrows Shot Into Mobs Are Dropped When They Die".

## How it is implemented

- Shared core in every variant: `ArrowDropRules` (pure decision rules), `ArrowDropConfig`
  (`arrowdrop.json`), plus a JUnit test.
- 1.12.2 has no arrow-count API: `ArrowDropHandler` counts arrow hits (`LivingHurtEvent` +
  `EntityArrow` as the immediate damage source) and drops on `LivingDeathEvent`.
- Modern versions read `LivingEntity.getArrowCount()` on death instead.
