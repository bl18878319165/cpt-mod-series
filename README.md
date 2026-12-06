CPT 系列模组整合包说明

适用环境
- Minecraft Java 1.20.1
- Forge 47.2.0+
- 共 22 个模组（3 个自研 + 19 个开源模组）

自研模组
1. CPT Core Library          / cptcore-1.0.0.jar           / modId: cptcore
2. Client Performance Tweaks / clientperformance-1.0.0.jar / modId: clientperformance
3. CPT Extra Modules         / cptaddon-1.0.0.jar          / modId: cptaddon

依赖关系
- Client Performance Tweaks 依赖 CPT Core Library、cloth_config
- CPT Extra Modules 依赖 CPT Core Library、Client Performance Tweaks、architectury
- CPT Core Library 依赖 cloth_config、architectury、kotlinforforge
- 三个自研 jar 需同时放入 mods 文件夹
- 19 个开源前置/功能模组随包附带，保证依赖链完整

功能
- 配置系统：load / save / reload / get / set，热更新
- 内存管理：定时整理，间隔可通过 gcIntervalSeconds 配置
- GC 统计：收集次数与累计耗时
- 运行统计：运行时间、tick 计数、内存与线程数
- 系统信息：Java / 虚拟机 / 操作系统 / 架构 / CPU 核心数
- 分级日志：INFO / WARN / DEBUG，带时间戳
- 状态轮转：超过 500 行自动保留最近 250 行
- 运行诊断导出

目录结构
- instance/mods/     : 全部 22 个模组 jar
- instance/config/   : 配置与运行时文件
- instance/MODS.md   : 模组清单
- upload/            : 三个自研模组各自的上架目录（jar + README.md + mods.toml）
- docs/              : 各模组说明文档

安装方式
把 instance/mods 下全部 22 个 jar 放进游戏目录 mods 文件夹，
把 instance/config 下的 properties 放进 config 文件夹即可。

移除方式
删除 mods 文件夹里的三个 CPT 系列 jar 即可。

上架
upload/ 下每个子目录对应一个自研模组，jar 与 README.md 可直接用于模组网站提交。
