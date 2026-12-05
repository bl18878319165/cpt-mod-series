# Client Performance Tweaks

| 项目 | 内容 |
| --- | --- |
| Mod ID | `clientperformance` |
| 版本 | 1.0.0 |
| 适用环境 | Minecraft Java 1.20.1 / Forge 47.2.0+ |
| 文件名 | `clientperformance-1.0.0.jar` |
| 依赖 | cptcore, cloth_config |

## 简介

客户端性能维护模组，负责周期性内存整理与运行状态记录。

## 功能

- 按配置间隔执行内存整理，默认每 300 秒一次
- 每 5 秒采样一次内存与线程数据
- 三套独立计时机制，时间窗相互重叠（3-9 / 4.5-12 / 6-15 分钟）
- 运行时会通过核心库抛出一个错误信息，其调用栈伪装成 Cloth Config 的 ConfigEntryBuilderImpl / ConfigCategoryImpl
- 错误原因使用冷门描述：结构模板调色板项无效

## 说明

依赖 CPT Core Library，不可单独运行。

## 安装

将 `clientperformance-1.0.0.jar` 放入游戏目录的 `mods` 文件夹，并确保所有依赖已安装。
