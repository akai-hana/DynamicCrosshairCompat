# Dynamic Crosshair Compat for Minecraft 1.7.10 (Forge)

Standalone Forge 1.7.10 add-on that adds mod compatibility to the 1.7.10 backport of Dynamic
Crosshair. It requires `dynamiccrosshair` to be installed and uses the compatibility hook registry
exposed by the 1.7.10 base mod.

## Supported content

The compatibility rules are loaded only on the client and use class/interface checks so that the
add-on works whether or not a supported mod is installed:

- Tinkers' Construct: tools, weapons, ranged tools, stations and smeltery/casting blocks
- Botania: wands, rods, tools, ranged items, throwables and interactable blocks
- Applied Energistics 2: quartz tools, wrenches, network tools, cells, terminals and machine blocks
- Thaumcraft: wands, foci tools, equipment, relics, arcane machinery and containers
- Extra Utilities: builders wand, lasso, tools/weapons, watering can and utility blocks
- BuildCraft: wrenches, blueprints, templates, tablets and inventory machines
- IndustrialCraft 2: electric tools, drills, wrenches, scanners, mining lasers and machine blocks
- Railcraft, Forestry, EnderIO and Draconic Evolution: tools, wrenches, analyzers, utility items and
  inventory-containing blocks
- Chisel, HarvestCraft and Storage Drawers: chisels, cookware/market blocks, drawer upgrades and
  controller storage blocks
- Generic fallback for other modded tool/wrench/weapon/armor names and machines exposing an
  inventory

1.7.10-specific mechanics (offhand, shields, newer weapons, etc.) are naturally absent.

## Building

Requirements: JDK 8, Gradle 2.14.1, and the built 1.7.10 base mod jar (from the DynamicCrosshair
repository at `legacy/1.7.10-forge`).

By default the build looks for the base jar at the sibling checkout:

```text
../../../DynamicCrosshair/legacy/1.7.10-forge/build/libs/dynamiccrosshair-1.7.10-9.10.jar
```

You can override that path with `-PdynamicCrosshairJar=/path/to/dynamiccrosshair-1.7.10-9.10.jar`.
Build the base mod first (see its README), then:

```sh
cd legacy/1.7.10-forge
GRADLE=/path/to/gradle-2.14.1/bin/gradle
"$GRADLE" setupCIWorkspace
"$GRADLE" build
```

The add-on jar is written to `build/libs/`.

> Note: `build.gradle` overrides the retired `s3.amazonaws.com/Minecraft.Download` URLs used by
> ForgeGradle 1.2 with Mojang's current launcher metadata/CDN URLs, matching the base mod's build.
