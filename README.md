# Disable Christmas Chests

Client-side Fabric, Forge, and NeoForge mod that lets you suppress Mojang's Christmas chest textures or display them outside the usual Dec 24–26 event.

## What it does

- Lets you keep chest variants on their regular texture during the seasonal event.
- Client-only; servers do not need the mod.
- Default keybind `G` lets you flip the festive textures on/off at runtime.

## Configuration

A config file is created on first launch at `config/disable_christmas_chests.properties`.

- `christmasEnabled=true`: saved master switch and initial state. Pressing `G` flips this value and saves it; `false` suppresses all festive chest textures.
- `christmasMode=DISABLE` (default): while enabled, festive textures follow the normal Dec 24–26 event. Press `G` to disable them during the event or to enable them again.
- `christmasMode=TOGGLE`: while enabled, festive textures appear year-round. Press `G` to disable or re-enable them.
- `showRegularChestPresents=true`: controls whether normal chests ever swap to presents when Christmas textures are currently enabled.
- `showTrappedChestPresents=true`: lets you hide the seasonal textures specifically for trapped chests while keeping other chests festive.
- `showCopperChestPresents=true`: same idea for copper chests (including its variants) so you can enable or disable their seasonal models independently; only present on Minecraft 1.21.9+ (The Copper Age update) where copper chests exist.

The master switch takes precedence over the mode and per-chest settings. When it is enabled, the mode decides when festive textures are active, then each per-chest setting can suppress them for that chest type. Edit the file while the game is stopped. You can rebind the hotkey in the controls menu if `G` conflicts with your setup.

Use `true` or `false` for Boolean settings; capitalization is ignored, and any other Boolean text is read as `false`. The only mode values are the case-sensitive `DISABLE` and `TOGGLE`. Missing settings return to the defaults above, and an invalid mode returns to `DISABLE`; delete a malformed entry and restart the game to regenerate its default.

## Missing a version?

Open an issue with the Minecraft version you need: [issue tracker](https://github.com/meza/Disable-Christmas-Chests/issues).

## Why a mod?

When Minecraft applies the Christmas textures, trapped chests look identical to normal chests. This mod keeps the original textures so you can still tell them apart (and so resource packs that remove the Christmas textures remain meaningful).

For contributing, please see [CONTRIBUTING.md](CONTRIBUTING.md).
