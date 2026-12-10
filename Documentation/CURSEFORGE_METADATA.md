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

## Description (HTML / Rich Text for CurseForge)

```html
<h1>Customizable Mobs Health Indicator</h1>
<p><strong>A modern, customizable client-side Fabric mod that displays overhead health indicators for monsters, animals, and bosses with authentic heart textures, multiple visual presets, and zero player interference.</strong></p>

<hr/>

<h2>✨ Features</h2>
<ul>
  <li><strong>Mob-Exclusive Design:</strong> Dedicated solely to living mobs, monsters, and animals with zero player interference. Fully compatible alongside player health indicator mods!</li>
  <li><strong>Authentic 9x9 Heart Sprites:</strong> True pixel-art Minecraft heart sprites rendered natively in the font engine with billboard orientation and lighting.</li>
  <li><strong>RPG Tiered Hearts:</strong> Dynamic color-coded heart tiers for high-health mobs and bosses (Iron Golems, Withers, Wardens, Ravagers).</li>
  <li><strong>Multiple Presets:</strong> Classic Hearts (default), Compact (❤ 20/20), Health Bar, Minimal Numeric, and RPG / Hearts.</li>
  <li><strong>Smart Category Filters:</strong> Independent toggles for Hostile Mobs, Passive Mobs, and Bosses, plus Named-Only and Hide-at-100%-HP filters.</li>
  <li><strong>Positioning:</strong> Display Above Name Tag (default) or Below Name Tag.</li>
  <li><strong>In-Game Settings & Commands:</strong> Responsive two-column vanilla UI (ModMenu compatible) plus full client-side commands: <code>/mobhealth</code> (or <code>/cmhi</code>).</li>
  <li><strong>Keybindings:</strong> <code>F12</code> to toggle ON/OFF, <code>0</code> to open Settings.</li>
  <li><strong>High Performance:</strong> Zero allocations in the render submission loop, extraction-time distance culling, automatic memory leak prevention, and immediate death cleanup.</li>
</ul>
```
