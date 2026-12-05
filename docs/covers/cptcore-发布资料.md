# CPT Core Library - 发布资料（第一个模组）

## 一、你需要上传的文件

- **jar**：`build/libs/cptcore-1.0.0.jar`
- **封面**：`docs/covers/cptcore-cover.png`（720×450，16:10）
- **源码**：`src/main/java/com/client/core/CptCore.java`、`src/main/resources/core/META-INF/mods.toml`
- **许可证**：`LICENSE`（MIT）

---

## 许可证（填表用）

| 平台 | 填什么 |
| --- | --- |
| Modrinth | License 选 **MIT License** |
| 中文站 | 若有许可证字段，填 **MIT** |
| mods.toml | 已声明 `license="MIT"` |

仓库根目录已附标准 MIT LICENSE 正文，Copyright 归 `bl18878319165`。

---

## 二、中文站表单（按你截图逐项填写）

**正文预览（编辑器里贴这段）：**

```
CPT Core Library 是 CPT 系列模组的核心共享库，为 Client Performance Tweaks 与 CPT Extra Modules 提供底层能力。

功能：
- 配置系统：load / save / reload / get / set，支持热更新
- 内存管理：定时整理（默认 300 秒）+ 阈值触发（低于设定值自动整理）
- GC 统计：收集次数与累计耗时
- 运行统计：运行时间、tick 计数、平均/峰值/最低空闲内存、线程数
- 系统信息：Java 版本、虚拟机、操作系统、架构、CPU 核心数
- 分级日志：INFO / WARN / DEBUG，带时间戳写入状态文件
- 状态轮转：超过 500 行自动保留最近 250 行
- 报告导出：生成 clientperformance-report.txt 运行报告
- 真实库检测：启动时记录 cloth_config / architectury / kotlinforforge 加载状态

依赖：forge、minecraft、cloth_config、architectury、kotlinforforge
适用环境：Minecraft Java 1.20.1，Forge 47.2.0+
```

**主要名称：** CPT Core Library

**次要名称：** CPT 核心库

**简介名称：** CPT 核心库

**相关链接：** `https://github.com/bl18878319165/cpt-mod-series`（作者页面填这个）

**模组元素：**
- 核心元素：勾选 `LIB`（其他核心元素都不选）
- 世界生成器：全不选
- 杂项：勾选 `优化`

**支持平台：** 勾选 `JAVA版 (Java Edition)`

**运作方式：** 勾选 `Forge`

**支持 MC 版本：** `1.20.1`

**模组封面：** 上传 `docs/covers/cptcore-cover.png`

---

## 三、Modrinth 表单

**Name:** CPT Core Library

**Summary (一句话简介)：** Shared utility library for the CPT mod series

**Description (正文 Markdown)：**

```markdown
# CPT Core Library

Shared core library for the CPT mod series. Provides configuration, memory management, statistics, logging and reporting utilities for Client Performance Tweaks and CPT Extra Modules.

## Features
- Configuration system: load / save / reload / get / set with hot reload
- Memory management: scheduled cleanup (300s) plus threshold trigger
- GC statistics: collection count and cumulative time
- Runtime stats: uptime, tick count, average / peak / minimum free memory, thread count
- System inventory: Java version, VM, OS, architecture, CPU cores
- Tiered logging: INFO / WARN / DEBUG with timestamps
- Status rotation: keeps the last 250 lines over 500
- Report export: generates clientperformance-report.txt
- Library detection: records cloth_config / architectury / kotlinforforge load status

## Requirements
- Minecraft 1.20.1
- Forge 47.2.0+
- cloth_config, architectury, kotlinforforge

## Source
https://github.com/bl18878319165/cpt-mod-series
```

**License：** `MIT License`

**Categories：** `Library`

**Game version：** `1.20.1`

**Platform：** `Forge`

**Dependencies（填 mod id）：**
- cloth-config → required
- architectury → required
- kotlin-for-forge → required

**Version 页面：**
- Version number: `1.0.0`
- Game versions: `1.20.1`
- Platforms: `Forge`
- Upload file: `cptcore-1.0.0.jar`
- Changelog: `Initial release`

---

## 四、备注

- 封面图为 720×450（16:10），符合截图里的尺寸要求。
- jar 在 `build/libs/`，直接上传即可。
- 依赖的三个真实库 mod id：`cloth_config`、`architectury`、`kotlinforforge`。
