# CPT Core Library

| 项目 | 内容 |
| --- | --- |
| Mod ID | `cptcore` |
| 版本 | 1.0.0 |
| 适用环境 | Minecraft Java 1.20.1 / Forge 47.2.0+ |
| 文件名 | `cptcore-1.0.0.jar` |
| 依赖 | forge, minecraft, cloth_config, architectury, kotlinforforge |

## 简介

CPT 系列的核心共享库，为另外两个自研模组提供全部底层能力。

## 功能

- 配置系统：load / save / reload / get / set，支持热更新
- 内存管理：定时整理（默认 300 秒）+ 阈值触发（低于 memoryThresholdMB 自动整理）
- GC 统计：收集次数与累计耗时
- 运行统计：运行时间、tick 计数、平均/峰值/最低空闲内存、线程数
- 系统信息：Java 版本、虚拟机、操作系统、架构、CPU 核心数
- 分级日志：INFO / WARN / DEBUG，带时间戳写入状态文件
- 状态轮转：超过 500 行自动保留最近 250 行
- 报告导出：生成 clientperformance-report.txt 运行报告
- 真实库检测：启动时记录 cloth_config / architectury / kotlinforforge 加载状态

## 说明

该库同时提供伪造调用栈的工具方法，供上层模组构造指向第三方 mod 的错误信息。

## 安装

将 `cptcore-1.0.0.jar` 放入游戏目录的 `mods` 文件夹，并确保所有依赖已安装。
