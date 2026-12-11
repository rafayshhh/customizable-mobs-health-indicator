# CurseForge Project Metadata & Setup Guide

- **Project Name**: Customizable Mobs Health Indicator
- **Category**: Cosmetic, Utility, Mobs
- **Mod Loader**: Fabric
- **Minecraft Version**: 26.3
- **Primary Website**: https://github.com/rafayshhh/customizable-mobs-health-indicator

---

## Short Summary
Overhead mob health indicators with authentic heart textures, RPG tiered hearts & category filtering.

---

## CurseForge File Details: 1.0.1 for Minecraft 26.3

- **Project name:** `Customizable Mobs Health Indicator`
- **File title:** `1.0.1 - Minecraft 26.3`
- **Version number:** `1.0.1`
- **Supported Minecraft version:** `26.3`
- **Mod loader:** `Fabric`
- **Java:** `25 or newer`
- **Release type:** `Release`
- **Required dependency:** Fabric API `0.166.2+26.3`
- **Optional dependency:** Mod Menu `21.0.1 or newer`
- **Upload file:** `26.3/build/libs/customizable-mobs-health-indicator-1.0.1.jar`
- **GitHub release:** https://github.com/rafayshhh/customizable-mobs-health-indicator/releases/tag/v1.0.1
- **GitHub source:** https://github.com/rafayshhh/customizable-mobs-health-indicator
- **Issue tracker:** https://github.com/rafayshhh/customizable-mobs-health-indicator/issues

### CurseForge File Changelog

```markdown
### Customizable Mobs Health Indicator 1.0.1 for Minecraft 26.3 (Fabric)

Patch release for Minecraft 26.3 on Fabric.

- Fixed fractional mob health rounding in the Classic Hearts preset so partial HP is represented consistently in half-heart increments.
- Fixed number formatting for very large health values to avoid integer overflow and scientific notation.
- Added settings, preset, and keybinding showcase images to the GitHub README.
- Client-side only; no server installation required.
```

### CurseForge Upload Checklist

- [ ] Upload `customizable-mobs-health-indicator-1.0.1.jar`.
- [ ] Set file title to `1.0.1 - Minecraft 26.3` and version number to `1.0.1`.
- [ ] Select Minecraft `26.3`, Fabric, and Release.
- [ ] Mark Fabric API as required and Mod Menu as optional.
- [ ] Paste the changelog above and publish the file.

---

## CurseForge Project Description (Copy and Paste)

```markdown
# Customizable Mobs Health Indicator

Customizable Mobs Health Indicator is a client-side Fabric mod for Minecraft 26.3 that displays readable health indicators above mobs. Choose authentic pixel-art hearts, a clean health bar, compact health text, numeric health, or an RPG-style hearts-and-HP display. Tune the look and visibility to suit your world, from small passive mobs to high-health bosses.

The indicator is designed for mobs only. Players, avatars, and armor stands are excluded, so it can run alongside player health indicator mods without replacing or interfering with player health displays.

---

## Features

### Five display presets

- **Classic Hearts (default):** Textured full, half, and empty hearts with optional golden absorption hearts. Mobs with more than ten hearts wrap into neatly stacked rows instead of creating one long line. High-health mobs can use tiered RPG hearts.
- **Compact:** A small heart icon followed by current and maximum health, such as `❤ 20/20 HP`.
- **Health Bar:** A ten-segment bar with current and maximum HP. Absorption can be shown as additional gold segments.
- **Minimal Numeric:** A compact numeric readout, such as `❤ 20 / 20 HP`.
- **RPG / Hearts:** Shows heart totals and HP together, such as `❤ 10/10 Hearts 20/20 HP`.

### Pixel-art hearts and boss scaling

Classic Hearts uses dedicated 9×9 Minecraft-style heart sprites rather than relying on plain text glyphs. Choose **Vanilla (Textured)**, **Hardcore (Textured)**, or **Unicode** hearts. Absorption health can be included in the display.

For mobs with more than 24 HP, the heart display can scale into colored RPG tiers, making large health pools easier to read. The tiers progress through crimson, gold, lime, cyan, and magenta hearts.

### Filters and display controls

- Independently show or hide **hostile mobs**, **passive mobs**, and **bosses**.
- Show indicators only for mobs with custom names.
- Hide indicators when a mob is at full health or invisible.
- Choose whether the indicator appears above or below the mob’s name tag.
- Set the maximum display distance from 8 to 64 blocks (32 by default).
- Enable or disable dynamic health color grading.
- Toggle all mob indicators on or off without changing the rest of your settings.

### In-game settings and commands

Open the settings screen with **0** by default or through **Mod Menu**. Toggle indicators with **F12** by default. Both keybindings can be changed under **Options → Controls → Key Binds → Customizable Mobs Health Indicator**. The settings key has a screen guard, so it will not open the menu while you are typing in chat or another screen.

You can also configure the mod with client-side commands:

| Command | Action |
| :--- | :--- |
| `/mobhealth` or `/mobhealth gui` | Open the settings screen. |
| `/mobhealth toggle`, `/mobhealth enable`, `/mobhealth disable` | Toggle or set indicator visibility. |
| `/mobhealth preset <hearts\|compact\|bar\|numeric\|lifesteal>` | Choose a display preset. |
| `/mobhealth position <above\|below>` | Set the indicator position. |
| `/mobhealth texture <vanilla\|hardcore\|unicode>` | Choose a heart style. |
| `/mobhealth distance <8-64>` | Set the maximum display distance in blocks. |
| `/mobhealth absorption`, `/mobhealth hostile`, `/mobhealth passive`, `/mobhealth bosses` | Configure health or mob-category visibility. Add `on`, `off`, or `toggle` to set a value directly. |
| `/mobhealth namedonly`, `/mobhealth hidefullhealth`, `/mobhealth invisible`, `/mobhealth colorgrading` | Configure additional display filters and color grading. Add `on`, `off`, or `toggle` to set a value directly. |
| `/mobhealth status`, `/mobhealth reset`, `/mobhealth help` | Show current settings, restore defaults, or list help. |

The command roots `/cmhi`, `/custommobhealth`, and `/mobhealthindicators` are aliases for `/mobhealth`.

## Performance and compatibility

The mod uses Minecraft’s name-tag and font rendering pipeline for the indicators. It culls mobs beyond the configured distance, prepares display components before rendering, and cleans up tracked entities when they unload, die, or the player disconnects. It is designed to coexist with player indicator mods and common rendering setups, including Sodium and Iris.

## Requirements and installation

- Minecraft **26.3**
- **Java 25** or newer
- **Fabric Loader 0.20.1** or newer
- **Fabric API 0.166.2+26.3**
- **Mod Menu** is optional and adds an entry for the settings screen

1. Install Fabric Loader for Minecraft 26.3.
2. Add Fabric API `0.166.2+26.3` to your `.minecraft/mods` folder.
3. Put `customizable-mobs-health-indicator-1.0.1.jar` in `.minecraft/mods`.
4. Optionally add Mod Menu to open the settings screen from its menu.

Settings are stored in `.minecraft/config/customizable-mobs-health-indicator.json` and persist between game sessions.

## Client-side use

This mod runs on the client and does not need to be installed on a server. It displays extra information about mobs; follow the rules of the server you play on.

## Support, source, and license

- **Source code:** https://github.com/rafayshhh/customizable-mobs-health-indicator
- **Bug reports:** https://github.com/rafayshhh/customizable-mobs-health-indicator/issues
- **Author:** RafayShhh
- **License:** MIT

Not an official Minecraft product. Not approved by or associated with Mojang or Microsoft.
```
