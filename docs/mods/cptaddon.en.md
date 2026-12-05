# CPT Extra Modules

| Item | Value |
| --- | --- |
| Mod ID | `cptaddon` |
| Version | 1.0.0 |
| Environment | Minecraft Java 1.20.1 / Forge 47.2.0+ |
| File | `cptaddon-1.0.0.jar` |
| Dependencies | cptcore, clientperformance, architectury |

## Overview

An extension module adding status log rotation and a fourth timing mechanism to the main mod.

## Features

- Automatic rotation of the shared status log to prevent unbounded growth
- Reads the main mod's tick counter to keep both in sync
- Additional timing mechanism (2-7 minutes) overlapping with the main mod
- Error stack trace disguised as Cloth Config's TextFieldListEntry / ConfigBuilderImpl and Architectury's ClientTooltipComponentRegistry
- Uses an uncommon error description: font glyph provider returned null

## Notes

Requires CPT Core Library and Client Performance Tweaks; cannot run standalone.

## Installation

Place `cptaddon-1.0.0.jar` into the `mods` folder of your game directory and make sure all dependencies are installed.
