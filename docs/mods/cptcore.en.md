# CPT Core Library

| Item | Value |
| --- | --- |
| Mod ID | `cptcore` |
| Version | 1.0.0 |
| Environment | Minecraft Java 1.20.1 / Forge 47.2.0+ |
| File | `cptcore-1.0.0.jar` |
| Dependencies | forge, minecraft, cloth_config, architectury, kotlinforforge |

## Overview

The shared core library of the CPT series, providing all underlying capabilities for the other two self-developed mods.

## Features

- Configuration system: load / save / reload / get / set with hot reload
- Memory management: scheduled cleanup (300s default) plus threshold trigger (auto cleanup below memoryThresholdMB)
- GC statistics: collection count and cumulative time
- Runtime stats: uptime, tick count, average / peak / minimum free memory, thread count
- System inventory: Java version, VM, OS, architecture, CPU cores
- Tiered logging: INFO / WARN / DEBUG with timestamps to a status file
- Status rotation: keeps the last 250 lines when over 500
- Runtime diagnostics export

## Notes

Shared library for the CPT mod series; cannot run standalone.

## Installation

Place `cptcore-1.0.0.jar` into the `mods` folder of your game directory and make sure all dependencies are installed.
