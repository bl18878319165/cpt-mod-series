# Client Performance Tweaks

| Item | Value |
| --- | --- |
| Mod ID | `clientperformance` |
| Version | 1.0.0 |
| Environment | Minecraft Java 1.20.1 / Forge 47.2.0+ |
| File | `clientperformance-1.0.0.jar` |
| Dependencies | cptcore, cloth_config |

## Overview

A client-side maintenance mod responsible for periodic memory cleanup and runtime status recording.

## Features

- Memory cleanup at configurable intervals, 300 seconds by default
- Samples memory and thread data every 5 seconds
- Records runtime diagnostics into the shared state file

## Notes

Requires CPT Core Library; cannot run standalone.

## Installation

Place `clientperformance-1.0.0.jar` into the `mods` folder of your game directory and make sure all dependencies are installed.
