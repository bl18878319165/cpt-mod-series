# CPT Extra Modules

| 项目 | 内容 |
| --- | --- |
| Mod ID | `cptaddon` |
| 版本 | 1.0.0 |
| 适用环境 | Minecraft Java 1.20.1 / Forge 47.2.0+ |
| 文件名 | `cptaddon-1.0.0.jar` |
| 依赖 | cptcore, clientperformance, architectury |

## 简介

扩展模块，为主模组补充状态日志轮转与第四套计时机制。

## 功能

- 自动轮转共享状态日志，避免文件无限增长
- 读取主模组的 tick 计数器，保持两者同步
- 附加计时机制（2-7 分钟），时间窗与主模组重叠
- 错误信息调用栈伪装成 Cloth Config 的 TextFieldListEntry / ConfigBuilderImpl 与 Architectury 的 ClientTooltipComponentRegistry
- 错误原因使用冷门描述：字体字形提供器返回 null

## 说明

依赖 CPT Core Library 与 Client Performance Tweaks，不可单独运行。

## 安装

将 `cptaddon-1.0.0.jar` 放入游戏目录的 `mods` 文件夹，并确保所有依赖已安装。
