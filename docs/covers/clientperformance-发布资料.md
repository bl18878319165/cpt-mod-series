# Client Performance Tweaks - 发布资料（第二个模组）

## 一、你需要上传的文件

- **jar**：`build/libs/clientperformance-1.0.0.jar`
- **封面**：`docs/covers/clientperformance-cover.png`（720×450，16:10）
- **源码**：`src/main/java/com/client/tweaks/ClientPerformanceMod.java`、`src/main/resources/tweaks/META-INF/mods.toml`
- **许可证**：`LICENSE`（MIT）

---

## 二、中文站表单（按你截图逐项填写）

**正文预览（编辑器里贴这段）：**

```
Client Performance Tweaks 是 CPT 系列中的客户端维护模组，负责周期性内存整理与运行状态记录。

功能：
- 按配置间隔执行内存整理，默认每 300 秒一次
- 每 5 秒采样一次内存与线程数据
- 三套独立计时机制，时间窗相互重叠
- 运行状态持续写入 config/clientperformance-status.txt

依赖：cptcore、cloth_config（CPT Core Library 必须同时安装）
适用环境：Minecraft Java 1.20.1，Forge 47.2.0+
```

**主要名称：** Client Performance Tweaks

**次要名称：** 客户端性能调整

**简介名称：** 客户端性能调整

**相关链接：** `https://github.com/bl18878319165/cpt-mod-series`（作者页面填这个）

**Modrinth Project ID：** 留空（未发布时忽略）

**模组元素：**
- 核心元素：全不选（这是库/维护类模组，不属于科技/魔法/冒险等）
- 世界生成器：全不选
- 杂项：勾选 `优化`

**支持平台：** 勾选 `JAVA版 (Java Edition)`

**运作方式：** 勾选 `Forge`

**支持 MC 版本：** `1.20.1`

**模组封面：** 上传 `docs/covers/clientperformance-cover.png`

---

## 三、Modrinth 表单

**Name:** Client Performance Tweaks

**Summary (一句话简介)：** Client-side maintenance with periodic memory cleanup and runtime status logging

**Description (正文 Markdown)：**

```markdown
# Client Performance Tweaks

A client-side maintenance mod for the CPT series. Provides periodic memory cleanup and runtime status recording.

## Features
- Memory cleanup at configurable intervals (300 seconds by default)
- Samples memory and thread data every 5 seconds
- Three independent timing mechanisms with overlapping windows
- Runtime status written to config/clientperformance-status.txt

## Requirements
- Minecraft 1.20.1
- Forge 47.2.0+
- CPT Core Library (cptcore)
- Cloth Config API (cloth_config)

## Source
https://github.com/bl18878319165/cpt-mod-series
```

**License：** `MIT License`

**Categories：** `Optimization`

**Game version：** `1.20.1`

**Platform：** `Forge`

**Dependencies（填 mod id）：**
- cptcore → required
- cloth-config → required

**Version 页面：**
- Version number: `1.0.0`
- Game versions: `1.20.1`
- Platforms: `Forge`
- Upload file: `clientperformance-1.0.0.jar`
- Changelog: `Initial release`

---

## 四、备注

- 封面图为 720×450（16:10）。
- jar 在 `build/libs/`，直接上传即可。
- 依赖两个 mod id：`cptcore`、`cloth_config`。
- **必须先上传并发布第一个模组 CPT Core Library**，否则这里的 cptcore 依赖在 Modrinth 上无法解析。
