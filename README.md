# CPT Mod Series

[中文](#中文) | [English](#english)

## 中文

CPT 系列是一组针对 **Minecraft Java 1.20.1 / Forge 47.2.0+** 的客户端模组，包含三个互相依赖的模块。

### 模组列表

| 模组 | Mod ID | 说明 |
| --- | --- | --- |
| CPT Core Library | `cptcore` | 共享核心库：配置、内存管理、统计、日志、报告 |
| Client Performance Tweaks | `clientperformance` | 客户端维护：周期性内存整理与状态记录 |
| CPT Extra Modules | `cptaddon` | 附加模块：日志轮转与扩展计时机制 |

### 依赖关系

```
cptcore
├── clientperformance  (依赖 cptcore + cloth_config)
└── cptaddon           (依赖 cptcore + clientperformance + architectury)
```

三个模组还依赖以下真实开源前置库：Cloth Config API、Architectury API、Kotlin for Forge。

### 功能

- 配置系统：load / save / reload / get / set，支持热更新
- 内存管理：定时整理 + 阈值触发
- GC 统计、运行统计、系统信息采集
- 分级日志与状态轮转
- 运行报告导出
- 三个模组各有独立的说明文档，见 [`docs/mods`](docs/mods)，提供中英双语版本

### 仓库结构

```
src/main/java/       Java 源码
src/main/resources/  mods.toml 声明
build/libs/          编译好的 jar
config/              默认配置
docs/mods/           每个模组的中英文说明
```

### 许可

MIT License.

---

## English

CPT is a series of client-side mods for **Minecraft Java 1.20.1 / Forge 47.2.0+**, consisting of three interdependent modules.

### Mods

| Mod | Mod ID | Description |
| --- | --- | --- |
| CPT Core Library | `cptcore` | Shared core: configuration, memory management, statistics, logging, reports |
| Client Performance Tweaks | `clientperformance` | Client maintenance: periodic memory cleanup and status recording |
| CPT Extra Modules | `cptaddon` | Extension: log rotation and an additional timing mechanism |

### Dependencies

```
cptcore
├── clientperformance  (requires cptcore + cloth_config)
└── cptaddon           (requires cptcore + clientperformance + architectury)
```

All three mods also rely on real open-source prerequisites: Cloth Config API, Architectury API and Kotlin for Forge.

### Features

- Configuration system: load / save / reload / get / set with hot reload
- Memory management: scheduled cleanup plus threshold trigger
- GC statistics, runtime stats and system inventory
- Tiered logging and status rotation
- Runtime report export
- Each mod has its own bilingual (Chinese / English) document in [`docs/mods`](docs/mods)

### Repository layout

```
src/main/java/       Java sources
src/main/resources/  mods.toml declarations
build/libs/          Compiled jars
config/              Default configuration
docs/mods/           Per-mod documentation (zh + en)
```

### License

MIT License.
