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
- 运行诊断与状态记录，写入共享状态文件

## 说明

依赖 CPT Core Library，不可单独运行。

## 安装

将 `clientperformance-1.0.0.jar` 放入游戏目录的 `mods` 文件夹，并确保所有依赖已安装。
