# Shhh Mob Health Bars

Track the health of nearby mobs and bosses and choose which creatures get an overlay.

[**Download on CurseForge**](https://www.curseforge.com/minecraft/mc-mods/customizable-mobs-health-indicator)

![A cow, sheep and creeper with individual health displays](docs/images/mob-health.jpg)

## Installation

For **Fabric 26.3**, open [GitHub release v1.0.1](https://github.com/rafayshhh/customizable-mobs-health-indicator/releases/tag/v1.0.1) and select `customizable-mobs-health-indicator-1.0.1.jar` under **Assets**.

| Minecraft Java | Loader | Required mods | Optional |
| --- | --- | --- | --- |
| 26.3 · Java 25 | Fabric 0.20.1+ | [Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api) for 26.3 | Mod Menu |

Close Minecraft, put the JARs in your Fabric profile’s `mods` folder and launch that profile. Install on the client only.

## Check a mob’s health

1. Look at a nearby cow or sheep in a world where overlays are permitted. Press **F12** to toggle the display.
2. Press **0** and choose **Classic Hearts** for stacked rows or **RPG / Hearts** for a compact readout. Existing commands still use `lifesteal` for RPG / Hearts.
3. Choose which mobs to include. For example, show hostile mobs and hide full-health animals to keep a farm clear.

In 1.0.1, Classic Hearts shows up to ten hearts per row. Extra hearts and absorption wrap onto additional rows. An iron golem at 85/100 HP spans several rows.

If an indicator is missing, check category, name and full-health filters. Servers can hide or replace health values. For teammates and opponents, use [Shhh Player Health Indicators](https://www.curseforge.com/minecraft/mc-mods/customizable-player-health-indicator).

Both health mods use **F12** and **0** on Fabric 26.3. In **Options → Controls → Key Binds**, search for “health” and give one mod two unused keys.

## Build and test

Use JDK 25 for Fabric 26.3. From the repository root in PowerShell, run

```powershell
cd 26.3
.\gradlew.bat clean build
```

The wrapper runs the configured tests and writes the mod JAR to `build/libs/` in the Gradle project.

[Report an issue](https://github.com/rafayshhh/customizable-mobs-health-indicator/issues) · [MIT license](LICENSE)
